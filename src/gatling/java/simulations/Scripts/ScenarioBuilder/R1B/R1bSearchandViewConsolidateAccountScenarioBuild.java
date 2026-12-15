package simulations.Scripts.ScenarioBuilder.R1B;

import simulations.Scripts.Scenario.Login.LoginScenario;
import simulations.Scripts.Scenario.SearchAccounts.R1bConsolidatedAccountScenario;
import simulations.Scripts.Scenario.SearchAccounts.R1bDefendantViewScenario;
import simulations.Scripts.Scenario.SearchAccounts.SearchAccountScenario;
import simulations.Scripts.Utilities.AccountCounters;
import simulations.Scripts.Utilities.Feeders;
import io.gatling.javaapi.core.*;

import static io.gatling.javaapi.core.CoreDsl.*;

public class R1bSearchandViewConsolidateAccountScenarioBuild {

    public static ScenarioBuilder build(String scenarioName) {

        return scenario(scenarioName)
            .group("Consolidated Account Search and View")
            .on(
                exec(
                    feed(Feeders.consolidatedSearchUsers())
                )
                .exec(LoginScenario.LoginRequest())
                
                .forever().on(   
                    exec(session -> session.set("loopCounter", 0))
                    
                    .repeat(5).on(
                    exec(session -> {

                        int iteration =
                            session.getInt("loopCounter") + 1;

                        String forenameColumn = "";
                        String surnameColumn = "";

                        switch (iteration) {

                            case 1:
                                surnameColumn = "surname1";
                                break;

                            case 2:
                                surnameColumn = "surname2";
                                break;

                            case 3:
                                surnameColumn = "surname3";
                                break;

                            case 4:
                                surnameColumn = "surname4";
                                break;

                            case 5:
                                surnameColumn = "surname5";
                                break;

                            default:
                                throw new RuntimeException(
                                    "Unexpected iteration: " + iteration
                                );
                        }

                        String surname =
                            session.getString(surnameColumn);

                        return session
                            .set("surname", surname)
                            .set("loopCounter", iteration);
                    })
                    

                    .group("Defendant Search")
                    .on(
                        exec(
                            SearchAccountScenario.SearchAccountRequest()
                        )
                        .exec(session -> {
                            AccountCounters.SEARCH_CONSOLIDATED.incrementAndGet();
                            return session;
                        })
                    )

                    .group("Defendant View")
                    .on(
                        exec(R1bDefendantViewScenario.ViewDefendant()
                        )
                    )

                    .group("Consolidate View")
                    .on(
                        exec(R1bConsolidatedAccountScenario.ViewConsolidatedAccount()
                        )
                    )

                    .pause(40, 120)
                ))
            );
    }
}