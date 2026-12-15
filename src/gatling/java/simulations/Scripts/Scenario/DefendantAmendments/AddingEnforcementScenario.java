package simulations.Scripts.Scenario.DefendantAmendments;

import simulations.Scripts.Headers.Headers;
import simulations.Scripts.Utilities.AppConfig;
import simulations.Scripts.Utilities.ContentDigestGenerator;
import simulations.Scripts.Utilities.Feeders;
import simulations.Scripts.Utilities.UserInfoLogger;
import io.gatling.javaapi.core.*;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.*;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import simulations.Scripts.RequestBodyBuilder.RequestBodyBuilderR1b;

public final class AddingEnforcementScenario {

    private AddingEnforcementScenario() {}

    public static ChainBuilder AddingEnforcementRequest() {

        return group("Adding Enforcements")
        .on( 
            group("Adding Enforcement to Account")
            .on(     
                group("Navigate to Select Enforcement [S]")
                .on(       
                //Selecting Add Enforcement to add:
                pause(10,20)
                .exec(
                    http("OPAL - Opal-fines-service - Defendant-accounts - Header-summary")
                        .get(AppConfig.UrlConfig.BASE_URL + "/opal-fines-service/defendant-accounts/#{defendant_account_id}/header-summary")
                        .headers(Headers.getHeaders(12))
                        .check(status().saveAs("httpStatus"))
                        .check(status().is(200))
                    )                 
                    //Selecting Enforcement option to add
                    .pause(10,20)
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
                        http("OPAL - Opal-fines-service - Results - Enforcement")
                            .get(
                                AppConfig.UrlConfig.BASE_URL +
                                "/opal-fines-service/results?enforcement=true&enforcement_override=false"
                            )
                            .headers(Headers.getHeaders(12))
                            .check(status().saveAs("httpStatus"))
                            .check(status().is(200))
                            .check(
                                jsonPath("$.refData[?(@.result_id == 'COLLO' || @.result_id == 'NOENF')].result_id").findRandom().saveAs("EnforcementId")
                            )
                    )               
                    
                    .exec(
                        http("OPAL - Opal-fines-service - Defendant-accounts - Results")
                            .get(AppConfig.UrlConfig.BASE_URL + "/opal-fines-service/results/#{EnforcementId}")
                            .headers(Headers.getHeaders(12))
                            .check(status().saveAs("httpStatus"))
                            .check(status().is(200))
                    )
                )
                .group("Select Enforcement Action [S]")
                .on(
                    // Adding Enforcement option details and selecting Add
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
                        http("OPAL - Opal-fines-service - Defendant-accounts - Header-summary")
                            .get(AppConfig.UrlConfig.BASE_URL + "/opal-fines-service/defendant-accounts/#{defendant_account_id}/header-summary")
                            .headers(Headers.getHeaders(12))
                            .check(status().saveAs("httpStatus"))
                            .check(status().is(200))
                    )               
                    .exec(
                        http("OPAL - Opal-fines-service - Results")
                        //     .get(AppConfig.UrlConfig.BASE_URL + "/opal-fines-service/results/NOENF")
                            .get(AppConfig.UrlConfig.BASE_URL + "/opal-fines-service/results/#{EnforcementId}")
                            .headers(Headers.getHeaders(12))
                            .check(status().saveAs("httpStatus"))
                            .check(status().is(200))
                    ) 
                    .exec(
                        http("OPAL - Opal-fines-service - Enforcers")
                        .get(AppConfig.UrlConfig.BASE_URL + "/opal-fines-service/enforcers")
                        .check(status().saveAs("httpStatus"))
                        .check(status().is(200))
                    )
                )
                .group("Add Enforcement Action [C]")
                .on(
                    exec(session -> {
                        try {
                            String enforcementRequestPayload =
                                RequestBodyBuilderR1b.DefendantAccountSearch.buildEnforcementRequestBody(session);
        
                            // System.out.println("Enforcement: " + enforcementRequestPayload);
                                
                                // Create SHA-512 digest
                                String contentDigest =
                                    ContentDigestGenerator.generateSha512ContentDigest(
                                        enforcementRequestPayload
                                    );

                                ObjectMapper mapper = new ObjectMapper();

                                // Convert directly into JsonNode WITHOUT readTree
                                JsonNode json = mapper.readValue(enforcementRequestPayload, JsonNode.class);

                                return session
                                    .set("enforcementRequestPayload", enforcementRequestPayload)
                                    .set("contentDigest", contentDigest);

                            } catch (Exception e) {
                                System.err.println("Payload parsing failed: " + e.getMessage());
                                return session.markAsFailed();
                            }
                        }
                    )
                    .exec(
                        http("OPAL - Opal-fines-service - Defendant-accounts - Enforcements")
                            .post(AppConfig.UrlConfig.BASE_URL + "/opal-fines-service/defendant-accounts/#{defendant_account_id}/enforcements")
                            .headers(Headers.getHeaders(19))
                            .body(StringBody(session -> session.get("enforcementRequestPayload"))).asJson()
                            .check(status().is(200))
                            .check(Feeders.saveErrorDetails())
                    )
                    .exec(UserInfoLogger.logDetailedErrorMessage("OPAL - Opal-fines-service - Defendant-accounts - Enforcements"))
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
                    )
                    .exec(
                        http("OPAL - Opal-fines-service - Defendant-accounts - Enforcement-status")
                            .get(AppConfig.UrlConfig.BASE_URL + "/opal-fines-service/defendant-accounts/#{defendant_account_id}/enforcement-status")
                            .headers(Headers.getHeaders(12))
                            .check(status().saveAs("httpStatus"))
                            .check(status().is(200))
                            .check(header("ETag").saveAs("etag"))
                    )
                )
            )                        
        );            
    }
}