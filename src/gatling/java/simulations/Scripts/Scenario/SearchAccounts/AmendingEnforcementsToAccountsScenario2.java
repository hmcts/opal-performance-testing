package simulations.Scripts.Scenario.SearchAccounts;

import simulations.Scripts.Headers.Headers;
import simulations.Scripts.RequestBodyBuilder.RequestBodyBuilderR1b;
import simulations.Scripts.Scenario.DefendantAmendments.AddingEnforcementScenario;
import simulations.Scripts.Scenario.DefendantAmendments.AmendCollectionOrderEnforcementScenario;
import simulations.Scripts.Scenario.DefendantAmendments.AmendPaymentTermsScenario;
import simulations.Scripts.Scenario.DefendantAmendments.RemovingEnforcementScenario;
import simulations.Scripts.Utilities.AccountCounters;
import simulations.Scripts.Utilities.AccountSearch;
import simulations.Scripts.Utilities.AppConfig;
import simulations.Scripts.Utilities.ContentDigestGenerator;
import simulations.Scripts.Utilities.Feeders;
import simulations.Scripts.Utilities.SearchType;
import simulations.Scripts.Utilities.UserInfoLogger;
import io.gatling.javaapi.core.*;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.*;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public final class AmendingEnforcementsToAccountsScenario2 {

    private AmendingEnforcementsToAccountsScenario2() {}

    public static ChainBuilder AmendingEnforcementsToAccountsRequest2() {

        return group("OPAL Add Enforcements To Accounts")
        .on( 
            group("Searching Accounts [S]")
            .on(
                //Search for accounts query parameters 
                pause(10,20)
                .exec(
                    AccountSearch.search(
                        SearchType.ENFORCEMENT,
                    jsonPath(
                            "$.defendant_accounts[?(@.defendant_account_id == '#{defendantAccountId}')].defendant_account_id")
                    //.find()
                    .saveAs("defendant_account_id"))
                )                    
            )
            .group("Selecting Account [S]").on(
                pause(10,20)
                .exec(
                    http("OPAL - API - Users-state")
                        .get(AppConfig.UrlConfig.BASE_URL + "/api/user-state")
                        .headers(Headers.getHeaders(12))
                        .check(status().saveAs("httpStatus"))
                        .check(status().is(200))
                )
                .exec(
                    http("OPAL - Sso - Authenticated")
                        .get(AppConfig.UrlConfig.BASE_URL + "/sso/authenticated")
                        .headers(Headers.getHeaders(11))
                        .check(status().is(200))
                        .check(Feeders.saveErrorDetails())
                )
                .exec(UserInfoLogger.logDetailedErrorMessage("OPAL - Sso - Authenticated"))
                .exitHereIfFailed()                     
                .exec(
                    http("OPAL - Sso - Authenticated")
                        .get(AppConfig.UrlConfig.BASE_URL + "/sso/authenticated")
                        .headers(Headers.getHeaders(11))
                        .check(status().is(200))
                        .check(Feeders.saveErrorDetails())
                )
                .exec(UserInfoLogger.logDetailedErrorMessage("OPAL - Sso - Authenticated"))
                .exitHereIfFailed()         
                .exec(
                    http("OPAL - Opal-fines-service - Defendant-accounts - Header-summary")
                        .get(AppConfig.UrlConfig.BASE_URL + "/opal-fines-service/defendant-accounts/#{defendant_account_id}/header-summary")
                        .headers(Headers.getHeaders(12))
                        .check(status().saveAs("httpStatus"))
                        .check(status().is(200))
                        .check(jsonPath(
                            "$.business_unit_summary.business_unit_id")
                            .find()
                            .saveAs("getBusinessUnitId")
                        )
                )  
                .exec(
                    http("OPAL - Opal-fines-service - Defendant-accounts - At-a-glance")
                        .get(AppConfig.UrlConfig.BASE_URL + "/opal-fines-service/defendant-accounts/#{defendant_account_id}/at-a-glance")
                        .headers(Headers.getHeaders(12))
                        .check(status().saveAs("httpStatus"))
                        .check(status().is(200))
                        .check(header("ETag").saveAs("etag"))              
                )
            )
            .group("Selecting Enforcement tab").on(
                pause(10,20)
                //Set enforcementActionResultId as empty string
                .exec(session -> session.set("enforcementActionResultId", ""))

                .exec(
                    http("OPAL - Opal-fines-service - Defendant-accounts - Enforcement-status")
                        .get(AppConfig.UrlConfig.BASE_URL + "/opal-fines-service/defendant-accounts/#{defendant_account_id}/enforcement-status")
                        .headers(Headers.getHeaders(12))
                        .check(status().saveAs("httpStatus"))
                        .check(status().is(200))
                        .check(
                            jsonPath("$.last_enforcement_action.enforcement_action.result_id")
                                .optional()
                                .saveAs("enforcementActionResultId")
                        )
                )
                .exec(
                    http("OPAL - Sso - Authenticated")
                        .get(AppConfig.UrlConfig.BASE_URL + "/sso/authenticated")
                        .headers(Headers.getHeaders(11))
                        .check(status().is(200))
                        .check(Feeders.saveErrorDetails())
                )
                .exec(UserInfoLogger.logDetailedErrorMessage("OPAL - Sso - Authenticated"))
                .exitHereIfFailed()                     
                .exec(
                    http("OPAL - Sso - Authenticated")
                        .get(AppConfig.UrlConfig.BASE_URL + "/sso/authenticated")
                        .headers(Headers.getHeaders(11))
                        .check(status().is(200))
                        .check(Feeders.saveErrorDetails())
                )
                .exec(UserInfoLogger.logDetailedErrorMessage("OPAL - Sso - Authenticated"))
                .exitHereIfFailed() 
            )
            .exec(session -> {
                Object value = session.get("enforcementActionResultId");
                String resultId = value == null ? null : value.toString();

                System.out.println(
                        "Existing Enforcement Result: [" + resultId + "]"
                );

                return session;
            })

            // Remove enforcement when the result is NOENF.
            .doIf(session -> {
                Object value = session.get("enforcementActionResultId");
                String resultId = value == null ? null : value.toString();

                return "NOENF".equalsIgnoreCase(resultId);
            }).then(
                exec(RemovingEnforcementScenario.RemovingEnforcementRequest())
                .exec(session -> {
                    AccountCounters.ENFORCEMENT_REMOVED.incrementAndGet();
                    System.out.println("ENFORCEMENT ACTION: REMOVED");
                    return session;
                })
            )

            // Add enforcement when there is no result ID or the result is SC.
            .doIf(session -> {
                Object value = session.get("enforcementActionResultId");
                String resultId = value == null ? null : value.toString();

                return resultId == null
                        || resultId.isBlank()
                        || "COLLO".equalsIgnoreCase(resultId);
            }).then(
                exec(AddingEnforcementScenario.AddingEnforcementRequest())
                .exec(session -> {
                    AccountCounters.ENFORCEMENT_ADDED.incrementAndGet();
                    System.out.println("ENFORCEMENT ACTION: ADDED");
                    return session;
                })
            )

            .exec(session -> {
                System.out.println("Reached the follow-up action switch");
                return session;
            })

            // Run one follow-up action after the add/remove check.
            .exec(
                randomSwitch()
                    .on(
                        percent(33.33).then(
                            exec(AmendCollectionOrderEnforcementScenario
                                    .AmendCollectionOrderEnforcementRequest())
                            .exec(session -> {
                                AccountCounters.ENFORCEMENT_CHANGED.incrementAndGet();
                                System.out.println("ENFORCEMENT ACTION: CHANGED");
                                return session;
                            })
                        ),
                        percent(33.33).then(
                            exec(AmendPaymentTermsScenario
                                    .AmendPaymentTermsRequest())
                            .exec(session -> {
                                AccountCounters.PAYMENT_CHANGE_ADDED.incrementAndGet();
                                System.out.println("PAYMENT CHANGE ACTION: ADDED");
                                return session;
                            })
                        ),
                        percent(33.33).then(
                            exec(EnforcementOverrideToAccountsScenario
                                    .EnforcementOverrideToAccountsScenarioRequest())
                            .exec(session -> {
                                AccountCounters.OVERRIDE_CHANGE.incrementAndGet();
                                System.out.println("OVERRIDE CHANGE ACTION: ADDED/REMOVED");
                                return session;
                            })
                        )
                    )
            ) 
            .group("Add Defendant Account Note [S]").on(
                pause(10,20)
                .exec(
                    http("OPAL - Sso - Authenticated")
                        .get(AppConfig.UrlConfig.BASE_URL + "/sso/authenticated")
                        .headers(Headers.getHeaders(11))
                        .check(status().is(200))
                        .check(Feeders.saveErrorDetails())
                )
                .exec(UserInfoLogger.logDetailedErrorMessage("OPAL - Sso - Authenticated"))
                .exitHereIfFailed()   
                .exec(
                    http("OPAL - Sso - Authenticated")
                        .get(AppConfig.UrlConfig.BASE_URL + "/sso/authenticated")
                        .headers(Headers.getHeaders(11))
                        .check(status().is(200))
                        .check(Feeders.saveErrorDetails())
                )
                .exec(UserInfoLogger.logDetailedErrorMessage("OPAL - Sso - Authenticated"))
                .exitHereIfFailed()   
                .exec(
                    http("OPAL - Sso - Authenticated")
                        .get(AppConfig.UrlConfig.BASE_URL + "/sso/authenticated")
                        .headers(Headers.getHeaders(11))
                        .check(status().is(200))
                        .check(Feeders.saveErrorDetails())
                )
                .exec(UserInfoLogger.logDetailedErrorMessage("OPAL - Sso - Authenticated"))
                .exitHereIfFailed()  
                
                .exec(session -> {
                    try {
                        String addNoteRequestPayload =
                        RequestBodyBuilderR1b.DefendantAccountSearch.buildAddNoteForDefendantRequestBody(session);

                        // System.out.println("Enforcement: " + addNoteRequestPayload);
                        
                        // Create SHA-512 digest
                        String contentDigest =
                            ContentDigestGenerator.generateSha512ContentDigest(
                                addNoteRequestPayload
                            );

                        ObjectMapper mapper = new ObjectMapper();

                        // Convert directly into JsonNode WITHOUT readTree
                        JsonNode json = mapper.readValue(addNoteRequestPayload, JsonNode.class);

                        return session
                            .set("addNoteRequestPayload", addNoteRequestPayload)
                            .set("contentDigest", contentDigest);

                        } catch (Exception e) {
                            System.err.println("Payload parsing failed: " + e.getMessage());
                            return session.markAsFailed();
                        }
                    }
                )            
                .exec(
                    http("OPAL - Opal-fines-service - Notes - Add")
                    .post(AppConfig.UrlConfig.BASE_URL + "/opal-fines-service/notes")
                    .headers(Headers.getHeaders(21))
                    .body(StringBody(session -> session.get("addNoteRequestPayload"))).asJson()
                    .check(status().in(200, 201)) 
                )
                .exec(
                    http("OPAL - Sso - Authenticated")
                        .get(AppConfig.UrlConfig.BASE_URL + "/sso/authenticated")
                        .headers(Headers.getHeaders(11))
                        .check(status().is(200))
                        .check(Feeders.saveErrorDetails())
                )
                .exec(UserInfoLogger.logDetailedErrorMessage("OPAL - Sso - Authenticated"))
                .exitHereIfFailed() 
                .exec(
                    http("OPAL - Opal-fines-service - Defendant-accounts - Header-summary")
                        .get(AppConfig.UrlConfig.BASE_URL + "/opal-fines-service/defendant-accounts/#{defendant_account_id}/header-summary")
                        .headers(Headers.getHeaders(12))
                        .check(status().saveAs("httpStatus"))
                        .check(status().is(200))
                )  
                .exec(
                    http("OPAL - Opal-fines-service - Defendant-accounts - At-a-glance")
                        .get(AppConfig.UrlConfig.BASE_URL + "/opal-fines-service/defendant-accounts/#{defendant_account_id}/at-a-glance")
                        .headers(Headers.getHeaders(12))
                        .check(status().saveAs("httpStatus"))
                        .check(status().is(200))
                        .check(header("ETag").saveAs("etag"))              
                )
            )  
                        
        );            
    }
}
                     


   