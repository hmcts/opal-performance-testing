package simulations.Scripts.Scenario.SearchAccounts;

import simulations.Scripts.Headers.Headers;
import simulations.Scripts.Scenario.DefendantAmendments.AddingEnforcementScenario;
import simulations.Scripts.Scenario.DefendantAmendments.AddingOverrideEnforcementScenario;
import simulations.Scripts.Scenario.DefendantAmendments.DELETEAddingOverrideEnforcementScenario2;
import simulations.Scripts.Scenario.DefendantAmendments.AmendCollectionOrderEnforcementScenario;
import simulations.Scripts.Scenario.DefendantAmendments.RemovingEnforcementScenario;
import simulations.Scripts.Utilities.AccountCounters;
import simulations.Scripts.Utilities.AccountSearch;
import simulations.Scripts.Utilities.AppConfig;
import simulations.Scripts.Utilities.Feeders;
import simulations.Scripts.Utilities.SearchType;
import simulations.Scripts.Utilities.UserInfoLogger;
import io.gatling.javaapi.core.*;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.*;

public final class EnforcementOverrideToAccountsScenario {

    private EnforcementOverrideToAccountsScenario() {}

    public static ChainBuilder EnforcementOverrideToAccountsScenarioRequest() {

        return group("OPAL Override Enforcements To Accounts")
        .on( 
            // group("Searching Accounts")
            // .on(
            //     Search for accounts query parameters 
            //     pause(10,20)
            //     .exec(
            //         AccountSearch.search(
            //             SearchType.ENFORCEMENT,
            //         jsonPath(
            //                 "$.defendant_accounts[?(@.defendant_account_id == '#{defendantAccountId}')].defendant_account_id")
            //         .find()
            //         .saveAs("defendant_account_id"))
            //     )                    
            // )
            exec(session -> {

                String defendant_account_id = session.get("defendant_account_id");

                System.out.println(
                    "Override Enforcement: [" + defendant_account_id + "]"
                );

                return session;
            })
            .group("Selecting Account").on(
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
                .exec(
                    http("OPAL - Opal-fines-service - Defendant-accounts - Enforcement-status")
                        .get(AppConfig.UrlConfig.BASE_URL +
                            "/opal-fines-service/defendant-accounts/#{defendant_account_id}/enforcement-status")
                        .headers(Headers.getHeaders(12))
                        .check(status().saveAs("httpStatus"))
                        .check(status().is(200))
                        .check(
                            jsonPath("$.enforcement_override.enforcement_override_result.enforcement_override_result_id")
                                .optional()
                                .saveAs("enforcementOverrideActionResultId")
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
                Object overrideResultId =
                        session.get("enforcementOverrideActionResultId");

                System.out.println(
                        "Existing Override Enforcement Result: [" + overrideResultId + "]"
                );

                return session;
            })
            .doIfOrElse(session -> {
                Object value = session.get("enforcementOverrideActionResultId");

                return value == null || value.toString().trim().isEmpty();
            })
            .then(
                exec(AddingOverrideEnforcementScenario
                        .AddingOverrideEnforcementRequest())
                        .exec(session -> {
                                AccountCounters.OVERRIDE_ADDED.incrementAndGet();
                                System.out.println("OVERRIDE CHANGE ACTION: ADDED");
                                return session;
                            })
            )
            .orElse(
                exec(RemovingEnforcementScenario
                        .RemovingEnforcementRequest())
                        .exec(session -> {
                                AccountCounters.OVERRIDE_REMOVED.incrementAndGet();
                                System.out.println("OVERRIDE CHANGE ACTION: REMOVED");
                                return session;
                            })
            )
        );            
    }
}
                     


   