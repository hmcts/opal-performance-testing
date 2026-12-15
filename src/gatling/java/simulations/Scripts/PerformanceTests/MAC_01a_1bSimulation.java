package simulations.Scripts.PerformanceTests;

import simulations.Scripts.Utilities.AccountCounters;
import simulations.Scripts.Utilities.AppConfig;
import simulations.Scripts.Utilities.AssertionsConfig;
import simulations.Scripts.Utilities.HttpProtocolConfig;
import simulations.Scripts.Utilities.PerformanceRunInfo;
import simulations.Scripts.Utilities.SimulationNames;
import simulations.Scripts.PerformanceTests.PlayTest.ConvertAccountsSimulation;
import simulations.Scripts.Scenario.SearchAccounts.R1bConsolidatedAccountScenario;
import simulations.Scripts.ScenarioBuilder.R1A.CheckerUsersScenarioBuild;
import simulations.Scripts.ScenarioBuilder.R1A.InputterUsersScenarioBuild;
import simulations.Scripts.ScenarioBuilder.R1B.ConvertAccountsScenarioBuild;
import simulations.Scripts.ScenarioBuilder.R1B.ParentGuardianAccountSearchScenarioBuild;
import simulations.Scripts.ScenarioBuilder.R1B.R1BAmendingEnforcementsToAccountsBuild;
import simulations.Scripts.ScenarioBuilder.R1B.R1bMajorCreditorSearchBuild;
import simulations.Scripts.ScenarioBuilder.R1B.R1bMinorCreditorSearchBuild;
import simulations.Scripts.ScenarioBuilder.R1B.R1bSearchAccountAliasesScenarioBuild;
import simulations.Scripts.ScenarioBuilder.R1B.R1bSearchAccountNumberScenarioBuild;
import simulations.Scripts.ScenarioBuilder.R1B.R1bSearchProsecutorCaseReferenceAccountScenarioBuild;
import simulations.Scripts.ScenarioBuilder.R1B.R1bSearchandViewConsolidateAccountScenarioBuild;
import simulations.Scripts.ScenarioBuilder.R1B.R1bSearchandViewDefendantScenarioBuild;
import io.gatling.javaapi.core.*;

import java.util.concurrent.atomic.AtomicInteger;

import static io.gatling.javaapi.core.CoreDsl.*;

public class MAC_01a_1bSimulation extends Simulation {


    public static AtomicInteger global400ErrorCounter = new AtomicInteger(0);

    @Override
    public void before() {
        System.out.println("Simulation starting...");
        PerformanceRunInfo.logRunConfig();
    }
   
    @Override
    public void after() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("ACCOUNT CREATION SUMMARY");
        System.out.println("========================================");

        System.out.println("Total Accounts Created: "
            + AccountCounters.TOTAL_CREATED.get());

        System.out.println();

        System.out.println("Fixed Accounts Created: "
            + AccountCounters.FIXED_CREATED.get());

        System.out.println();

        System.out.println("Fine Accounts Created: "
            + AccountCounters.FINE_CREATED.get());

        System.out.println();

        System.out.println("Conditional Accounts Created: "
            + AccountCounters.CONDITIONAL_CREATED.get());

        System.out.println();

        System.out.println("Approved Accounts: "
            + AccountCounters.APPROVED.get());

        System.out.println();

        System.out.println("Rejected Accounts: "
            + AccountCounters.REJECTED.get());

        System.out.println();
        System.out.println("========================================");
        System.out.println("PARENT & GUARDIAN ACCOUNT SUMMARY");
        System.out.println("========================================");

        System.out.println("Added:   "
            + AccountCounters.PG_ADDED.get());

        System.out.println("Removed: "
            + AccountCounters.PG_REMOVED.get());

        System.out.println("Changed: "
            + AccountCounters.PG_CHANGED.get());

        System.out.println("----------------------------------------");

        System.out.println("Total:   "
            + (
                AccountCounters.PG_ADDED.get()
                + AccountCounters.PG_REMOVED.get()
                + AccountCounters.PG_CHANGED.get()
            ));

        System.out.println("========================================");

        System.out.println();

        System.out.println("========================================");
        System.out.println("ENFORCEMENT ACTION SUMMARY");
        System.out.println("========================================");

        int enforcementAdded =
            AccountCounters.ENFORCEMENT_ADDED.get();

        int enforcementRemoved =
            AccountCounters.ENFORCEMENT_REMOVED.get();

        int enforcementChanged =
            AccountCounters.ENFORCEMENT_CHANGED.get();
        
        int paymentChanged =
            AccountCounters.PAYMENT_CHANGE_ADDED.get();
        
        int overrideChanged =
            AccountCounters.OVERRIDE_CHANGE.get();
        
        int overrideAdded =
            AccountCounters.OVERRIDE_ADDED.get();
        
        int overrideRemoved =
            AccountCounters.OVERRIDE_REMOVED.get();

        System.out.println(
            "Added:   " + enforcementAdded
        );

        System.out.println(
            "Removed: " + enforcementRemoved
        );

        System.out.println(
            "Changed: " + enforcementChanged
        );

        System.out.println(
            "Payment Changed: " + paymentChanged
        );
        
        System.out.println(
            "Override Changed: " + overrideChanged
        );
        
        System.out.println(
            "Override Added: " + overrideAdded
        );
        
        System.out.println(
            "Override Removed: " + overrideRemoved
        );

        System.out.println("----------------------------------------");

        System.out.println(
            "Total:   "
            + (
                enforcementAdded
                + enforcementRemoved
                + enforcementChanged
                + paymentChanged
                + overrideChanged
                + overrideAdded
                + overrideRemoved
            )
        );

        System.out.println("========================================");

        System.out.println();

        System.out.println("========================================");
        System.out.println("MINOR CREDITOR ACTION SUMMARY");
        System.out.println("========================================");

        int minorCreditorUpdated =
            AccountCounters.MINOR_CREDITOR_UPDATED.get();

        int minorCreditorChanged =
            AccountCounters.MINOR_CREDITOR_CHANGED.get();

        System.out.println(
            "Updated: " + minorCreditorUpdated
        );

        System.out.println(
            "Changed: " + minorCreditorChanged
        );

        System.out.println("----------------------------------------");

        System.out.println(
            "Total:   "
            + (
                minorCreditorUpdated
                + minorCreditorChanged
            )
        );

        System.out.println("========================================");
        
        System.out.println();
        System.out.println("========================================");
        System.out.println("SEARCH DEFENDANT ACCOUNT SUMMARY");
        System.out.println("========================================");

        int searchAccount = AccountCounters.SEARCH_ACCOUNT.get();
        int searchFixedAccount = AccountCounters.FIXED_ACCOUNT.get();
        int searchAccountNumber = AccountCounters.SEARCH_ACCOUNT_NUMBER.get();
        int searchAliasesAccount = AccountCounters.SEARCH_ALIASES.get();
        int searchCaseRefAccount = AccountCounters.SEARCH_PROSECUTOR_CASE_REFERENCE.get();
        int searchConsolidatedAccount = AccountCounters.SEARCH_CONSOLIDATED.get();

        System.out.println("Searched Defendants: " + searchAccount);
        
        System.out.println("Searched Fixed: " + searchFixedAccount );
        
        System.out.println("Searched Account Number: " + searchAccountNumber);

        System.out.println("Searched Aliases: " + searchAliasesAccount );

        System.out.println("Searched Prosecutor Case Reference: " + searchCaseRefAccount );
        System.out.println("----------------------------------------");

        
        System.out.println("Searched Consolidated Account: " + searchConsolidatedAccount );
        System.out.println("----------------------------------------");

        System.out.println("Total Searched:   "
            + (
                searchAccount
                + searchFixedAccount
                + searchAccountNumber
                + searchAliasesAccount
                + searchCaseRefAccount  
                + searchConsolidatedAccount             
            )
        );
         
        System.out.println();
        System.out.println("========================================");
        System.out.println("CONVERT ACCOUNT SUMMARY");
        System.out.println("========================================");

        System.out.println("Company Converted Account: "
            + AccountCounters.COMPANY_CONVERTED.get());
        
        System.out.println("Defendant Converted Account: "
            + AccountCounters.DEFENDANT_CONVERTED.get());       
      
        System.out.println("----------------------------------------");
        System.out.println();
        System.out.println("========================================");
        System.out.println("ERROR SUMMARY");
        System.out.println("========================================");

        System.out.println(
                "Total errors: " + AccountCounters.ERROR_COUNT.get()
        );

        AccountCounters.getErrorCountsByCode().forEach((code, count) ->
                System.out.println("HTTP status " + code + ": " + count)
        );

        System.out.println("----------------------------------------");
    }


       

    public MAC_01a_1bSimulation() {

        // Configure the simulation setup with multiple user scenarios
        setUp(

            // ===================== Inputter Users Scenario =====================
            // Builds the Inputter scenario and applies an open workload model
            // Users ramp up from 0 to INPUTTER_USERS over the configured ramp duration
            InputterUsersScenarioBuild.build(SimulationNames.MAC_01A_TEST + " - Created fixed, fine and conditonal accounts")
                .injectOpen(
                    rampUsers(AppConfig.PerformanceConfig.INPUTTER_USERS)
                        .during(AppConfig.PerformanceConfig.getRampDuration())
                ),

            // ===================== Checker Users Scenario =====================
            //Builds the Checker scenario and ramps up checker users
            CheckerUsersScenarioBuild.build(SimulationNames.MAC_01A_TEST + " - Approve and reject accounts")
                .injectOpen(
                    rampUsers(AppConfig.PerformanceConfig.CHECKER_USERS)
                        .during(AppConfig.PerformanceConfig.getRampDuration())

                ),
 
            R1bSearchandViewDefendantScenarioBuild.build(SimulationNames.MAC_01B_TEST + " - Search and View accounts")
                .injectOpen(
                    rampUsers(AppConfig.PerformanceConfig.SEARCH_VIEW_USERS)
                        .during(AppConfig.PerformanceConfig.getRampDuration())
                ),
            
            R1bSearchandViewConsolidateAccountScenarioBuild.build(SimulationNames.MAC_01B_TEST + " - Consolidated Search and View accounts")
                .injectOpen(
                    rampUsers(AppConfig.PerformanceConfig.CONSOLIDATED_SEARCH_VIEW_USERS)
                        .during(AppConfig.PerformanceConfig.getRampDuration())
                ),
                
            R1bSearchAccountAliasesScenarioBuild.build(SimulationNames.MAC_01B_TEST + " - Search Alias and View accounts")
                .injectOpen(
                    rampUsers(AppConfig.PerformanceConfig.SEARCH_ALIASES_ACCOUNT_USERS)
                        .during(AppConfig.PerformanceConfig.getRampDuration())
                ),
            
            R1bSearchAccountNumberScenarioBuild.build(SimulationNames.MAC_01B_TEST + " - Search Account Numbers and View accounts")
                .injectOpen(
                    rampUsers(AppConfig.PerformanceConfig.SEARCH_ACCOUNT_NUMBER_USERS)
                        .during(AppConfig.PerformanceConfig.getRampDuration())
                ),

            R1bSearchProsecutorCaseReferenceAccountScenarioBuild.build(SimulationNames.MAC_01B_TEST + " - Search Prosecutor Case Reference and View accounts")
                .injectOpen(
                    rampUsers(AppConfig.PerformanceConfig.SEARCH_PROSECUTOR_REFERENCE_ACCOUNT_USERS)
                        .during(AppConfig.PerformanceConfig.getRampDuration())
                ),

            ParentGuardianAccountSearchScenarioBuild.build(SimulationNames.MAC_01B_TEST + " - Search for Youth accounts")
                .injectOpen(
                    rampUsers(AppConfig.PerformanceConfig.PG_USERS_CSV)
                        .during(AppConfig.PerformanceConfig.getRampDuration())
                ),

            R1BAmendingEnforcementsToAccountsBuild.build(SimulationNames.MAC_01B_TEST + " - Add, remove and amend accounts with enforcements")
                .injectOpen(
                    rampUsers(AppConfig.PerformanceConfig.ENFORCEMENT_USERS)
                        .during(AppConfig.PerformanceConfig.getRampDuration())
                ),
            
            R1bMinorCreditorSearchBuild.build(SimulationNames.MAC_01B_TEST + " - Search for minor creditor accounts")
                .injectOpen(
                    rampUsers(AppConfig.PerformanceConfig.MINOR_CREDITOR_USERS)
                        .during(AppConfig.PerformanceConfig.getRampDuration())
                ),
            
            R1bMajorCreditorSearchBuild.build(SimulationNames.MAC_01B_TEST + " - Search for major creditor accounts")
                .injectOpen(
                    rampUsers(AppConfig.PerformanceConfig.MAJOR_CREDITOR_USERS)
                        .during(AppConfig.PerformanceConfig.getRampDuration())
                ),

            ConvertAccountsScenarioBuild.build(SimulationNames.MAC_01B_TEST + " - Convert Company and Defendant accounts")
                .injectOpen(
                    rampUsers(AppConfig.PerformanceConfig.CONVERT_ACCOUNT_USERS)
                        .during(AppConfig.PerformanceConfig.getRampDuration())
                )
        )
        // ===================== Duration Configuration =====================
        // Applies simulation max duration in seconds.
        .maxDuration(AppConfig.PerformanceConfig.getSimulationDuration())

        // ===================== HTTP Protocol Configuration =====================
        // Applies shared HTTP protocol settings (base URL, headers, etc.)
        .protocols(HttpProtocolConfig.build());

        // ===================== Assertions =====================
        // Adds performance assertions specific to MAC_01A (e.g. response time, error rate)
    //    .assertions(AssertionsConfig.getMac01Assertions());        
    }
}
