package simulations.Scripts.Scenario.SearchAccounts;

import simulations.Scripts.Headers.Headers;
import simulations.Scripts.Utilities.AppConfig;
import simulations.Scripts.Utilities.Feeders;
import simulations.Scripts.Utilities.UserInfoLogger;
import io.gatling.javaapi.core.*;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.*;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
public final class R1bConsolidatedAccountScenario {

public static ChainBuilder ViewConsolidatedAccount() {

    //must pass in ${defendant_account_id} from the Search Account
    return group("View Consolidated Account").on(

        group("Select Consolidated Account [S]")
        .on(
        //authentication is what you need
            exec(
                http("OPAL - Sso - Authenticated")
                    .get(AppConfig.UrlConfig.BASE_URL + "/sso/authenticated")
                    .headers(Headers.getHeaders(11))
                    .check(status().is(200))
                    .check(Feeders.saveErrorDetails())
                )
                .exec(UserInfoLogger.logDetailedErrorMessage("OPAL - Sso - Authenticated"))
                .exitHereIfFailed()   
           
            .pause(15,30)
            //Load header summary
            .exec(
                http("OPAL - Defendant-accounts - Consolidated-accounts")
                    .get(AppConfig.UrlConfig.BASE_URL + "/opal-fines-service/defendant-accounts/#{defendant_account_id}/consolidated-accounts")
                    .headers(Headers.getHeaders(17))
                    .check(status().is(200))
                    .check(jsonPath("$[*].account_id").optional().saveAs("consolidated_Account_id"))
            )           
            .exec(UserInfoLogger.logDetailedErrorMessage("OPAL - Defendant-accounts - Consolidated-accounts"))
            .exitHereIfFailed() 

            .exec(
                http("OPAL - Fines - Account - Defendant - Details")
                    .get(AppConfig.UrlConfig.BASE_URL + "/fines/account/defendant/#{consolidated_Account_id}/details")
                    .check(status().is(200))
            )
            .exec(session -> {
                    String username = session.getString("Username");
                    UserInfoLogger.logDetailedErrorMessage("OPAL - Fines - Account - Defendant - Details"
                    // + session.get("Username")
                    );  
                    return session; 
                }
            )        
            .exec(
                http("OPAL - Defendant-accounts - Header-summary")
                    .get(AppConfig.UrlConfig.BASE_URL + "/opal-fines-service/defendant-accounts/#{consolidated_Account_id}/header-summary")
                    .headers(Headers.getHeaders(17))
                    .check(status().is(200))
            )           
            .exec(UserInfoLogger.logDetailedErrorMessage("OPAL - Defendant-accounts - Header-summary"))
            .exitHereIfFailed() 
            .exec(
                http("OPAL - Defendant-accounts - At-a-glance")
                    .get(AppConfig.UrlConfig.BASE_URL + "/opal-fines-service/defendant-accounts/#{consolidated_Account_id}/at-a-glance")
                    //don't know if we need the headers on the get?
                    .headers(Headers.getHeaders(17))
                    .check(status().is(200))
                    .check(header("ETag").saveAs("etag") 
                )
            ) 
            .exec(UserInfoLogger.logDetailedErrorMessage("OPAL - Defendant-accounts - At-a-glance"))
            .exitHereIfFailed() 
        )       
        .pause(15,30)
       );
    }
}