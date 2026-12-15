package simulations.Scripts.ScenarioBuilder.R1B;

import simulations.Scripts.Scenario.ConvertToCompany.ConvertToCompanyAccountScenario;
import simulations.Scripts.Scenario.ConvertToCompany.ConvertToDefendantAccountScenario;
import simulations.Scripts.Scenario.Login.LoginScenario;
import simulations.Scripts.Utilities.Feeders;
import io.gatling.javaapi.core.*;

import static io.gatling.javaapi.core.CoreDsl.*;

public class ConvertAccountsScenarioBuild {

    public static ScenarioBuilder build(String scenarioName) {
        return scenario(scenarioName)
            .group("Convert Accounts")
            .on(
                exec(
                    feed(Feeders.convertDefendantAccounts())
                )
                .exec(LoginScenario.LoginRequest())
                
                .forever().on(
                    repeat(5, "accountIteration").on(
                        exec(session -> {
                            // Gatling's repeat counter is 0-based; the columns are 1 through 5.
                            int iteration = session.getInt("accountIteration") + 1;

                            String forenameColumn;
                            String surnameColumn;
                            String companyNameColumn;

                            switch (iteration) {
                                case 1 -> {
                                    forenameColumn = "forename1";
                                    surnameColumn = "surname1";
                                    companyNameColumn = "CompanyName1";
                                }
                                case 2 -> {
                                    forenameColumn = "forename2";
                                    surnameColumn = "surname2";
                                    companyNameColumn = "CompanyName2";
                                }
                                case 3 -> {
                                    forenameColumn = "forename3";
                                    surnameColumn = "surname3";
                                    companyNameColumn = "CompanyName3";
                                }
                                case 4 -> {
                                    forenameColumn = "forename4";
                                    surnameColumn = "surname4";
                                    companyNameColumn = "CompanyName4";
                                }
                                case 5 -> {
                                    forenameColumn = "forename5";
                                    surnameColumn = "surname5";
                                    companyNameColumn = "CompanyName5";
                                }
                                default -> throw new IllegalStateException(
                                        "Unexpected repeat iteration: " + iteration
                                );
                            }

                            String forenames = session.getString(forenameColumn);
                            String surname = session.getString(surnameColumn);
                            String companyName = session.getString(companyNameColumn);

                            System.out.println(
                                    "======================================\n" +
                                    "Account Search - Iteration: " + iteration + "\n" +
                                    "Forename: [" + forenames + "]\n" +
                                    "Surname: [" + surname + "]\n" +
                                    "CompanyName: [" + companyName + "]\n" +
                                    "======================================"
                            );

                            return session
                                    .set("forename", forenames)
                                    .set("surname", surname)
                                    .set("companyName", companyName);
                        })
                        .exec(
                            randomSwitch().on(
                                percent(50.0).then(
                                    ConvertToCompanyAccountScenario.ConvertToCompanyAccountRequest()
                                ),
                                percent(50.0).then(
                                    ConvertToDefendantAccountScenario.ConvertToDefendantAccountRequest()
                                )
                            )
                        )
                    )
                )
            );
    }    
}
