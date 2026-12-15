package simulations.Scripts.Utilities;
											  
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class AppConfig {
    private static final Logger logger = Logger.getLogger(AppConfig.class.getName());
    private static final Properties config = new Properties();
    private static final String CONFIG_FILE = "config/application.properties";
    private static volatile AppConfig instance;

    private AppConfig() {
        loadConfiguration();
    }

    public static AppConfig getInstance() {
        if (instance == null) {
            synchronized (AppConfig.class) {
                if (instance == null) {
                    instance = new AppConfig();
                }
            }
        }
        return instance;
    }

    // ------------------------- Utility Methods -----------------------------

    private void loadConfiguration() {
        try (FileInputStream input = new FileInputStream(CONFIG_FILE)) {
            config.load(input);
            logger.info("Configuration loaded successfully");
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error loading configuration file", e);
            throw new RuntimeException("Failed to load configuration", e);
        }
    }

    private static String getConfigProperty(String key, String defaultValue) {
        return Optional.ofNullable(System.getProperty(key))
            .or(() -> Optional.ofNullable(config.getProperty(key)))
            .or(() -> Optional.ofNullable(System.getenv(key)))
            .orElse(defaultValue);
    }

    private static int getConfigPropertyAsInt(String key, int defaultValue) {
        try {
            return Integer.parseInt(getConfigProperty(key, String.valueOf(defaultValue)));
        } catch (NumberFormatException e) {
            logger.warning("Invalid int for " + key + ", using default " + defaultValue);
            return defaultValue;
        }
    }

    private static long getConfigPropertyAsLong(String key, long defaultValue) {
        try {
            return Long.parseLong(getConfigProperty(key, String.valueOf(defaultValue)));
        } catch (NumberFormatException e) {
            logger.warning("Invalid long for " + key + ", using default " + defaultValue);
            return defaultValue;
        }
    }

    private static boolean getConfigPropertyAsBoolean(String key, boolean defaultValue) {
        return Boolean.parseBoolean(getConfigProperty(key, String.valueOf(defaultValue)));
    }

    // ------------------------- Enums -----------------------------

    public enum TestType {
        SMOKE("smoke"), NORMAL("normal"), PEAK("peak");

        private final String value;

        TestType(String value) {
            this.value = value;
        }

        public String getValue() {
            return value;
        }

        public static TestType fromString(String text) {
            for (TestType type : values()) {
                if (type.value.equalsIgnoreCase(text)) return type;
            }
            return NORMAL;
        }
    }
// ------------------------- URL Configuration -----------------------------
   public static class UrlConfig {
       public static final String BASE_URL = getConfigProperty("url.opal.base", "test");
       public static final String AUTH_URL = getConfigProperty("url.auth.base", "test");
   }
   // ------------------------- Tenant Configuration -----------------------------
   public static class TenantConfig {
       public static final String CLIENT_ID = getConfigProperty("tenant.client.id", "test");
       public static final String CLIENT_REQUEST_ID = getConfigProperty("tenant.client.request.id", "test");
       public static final String SCOPE = getConfigProperty("tenant.scope", "test");
       public static final String REDIRECT_URL = getConfigProperty("tenant.redirect.url", "test");
       public static final String AAD_TENANT_ID = getConfigProperty("tenant.aad.tenant.id", "test");
    }

    // ------------------------- Test Configuration -----------------------------

    public static class TestConfig {
        private static final TestType currentTestType =
            TestType.fromString(getConfigProperty("test.type", "normal"));

        public static TestType getCurrentTestType() {
            return currentTestType;
        }

        public static final long TEST_DURATION_MINUTES =
            getConfigPropertyAsLong("test.duration.minutes", 30);
        public static final long TEST_DURATION_SECONDS =
            getConfigPropertyAsLong("test.duration.seconds", 600);
        public static final long RAMP_UP_TIME_SECONDS =
            getConfigPropertyAsLong("test.rank.up.time.seconds", 120);
        public static final long RAMP_DOWN_TIME_SECONDS =
            getConfigPropertyAsLong("test.rank.down.time.seconds", 120);
    }

    // ------------------------- Database Configuration -----------------------------

    public static class DatabaseConfig {
        public static final String URL = getConfigProperty("db.url", "jdbc:postgresql://localhost:5432/test");
        public static final String USERNAME = getConfigProperty("db.username", "pgadmin");
        public static final String PASSWORD = getConfigProperty("db.password", "test");

        public static final boolean IS_FIXED = getConfigPropertyAsBoolean("data.fixed", false);
        public static final boolean DYNAMIC_CASES = getConfigPropertyAsBoolean("cases.dynamic", false);
    }

    // ------------------------- File Configuration -----------------------------

    public static class FileConfig {
        public static final String BASE_DIR = System.getProperty("user.dir");
        private static final String CSV_BASE_PATH = Paths.get(BASE_DIR, "src/gatling/resources").toString();

        public static String getCsvPath(String filename) {
            return Paths.get(CSV_BASE_PATH, filename).toString();
        }        
		

        public static class CsvFiles {
            public static final String USERS_CSV = "Users.csv";
            public static final String CHECKER_USERS_CSV = "CheckersUsers.csv";
            public static final String INPUTTER_USERS_CSV = "InputterUsers.csv";
            //MH Adding some R1b stuff here
            public static final String SEARCHVIEW_USERS_CSV = "R1bAllUsers.csv"; //MH will want to change this once we break down the user file
        //    public static final String PG_ACCOUNTS_CSV = "PGAccounts.csv"; 
            public static final String PG_USERS_CSV = "AmendingYouthAccountsUsers.csv"; 
            public static final String MAJOR_CREDITOR_USERS_CSV = "MajorCreditorUsers.csv"; 
            public static final String DRAFT_ACCOUNTS_CSV = "DraftAccounts.csv";
            public static final String MINOR_CREDITOR_USERS_CSV = "MinorCreditorUsers.csv";
            public static final String AMEND_ENFORCEMENT_USERS_CSV = "AmendingEnforcementsToAccountUsers.csv";
            public static final String DEFENDANT_SEARCH_ACCOUNTS_CSV = "DefendantSearchAccounts.csv";
            public static final String DEFENDANT_SEARCH_USERS_CSV = "DefendantSearchUsers.csv";
            public static final String CONSOLIDATED_SEARCH_USERS_CSV = "ConsolidatedAccounts.csv";
            public static final String DEFENDANT_ALIAS_SEARCH_USERS_CSV = "DefendantSearchAliasUsers.csv";
            public static final String DEFENDANT_SEARCH_ALIAS_ACCOUNTS_CSV = "DefendantSearchAliasAccounts.csv";
            public static final String DEFENDANT_SEARCH_ACCOUNTS_NUMBER_USERS_CSV = "DefendantSearchAccountNumberUsers.csv";            
            public static final String DEFENDANT_SEARCH_ACCOUNTS_NUMBER_CSV = "DefendantSearchAccountNumbers.csv";
            public static final String DEFENDANT_SEARCH_ACCOUNTS_PROSECUTOR_CASE_REFERENCE_USERS_CSV = "DefendantSearchAccountProsecutorCaseReferenceUsers.csv";            
            public static final String DEFENDANT_SEARCH_ACCOUNTS_PROSECUTOR_CASE_REFERENCE_CSV = "DefendantSearchAccountProsecutorCaseReference.csv";
            public static final String COMPANYACCOUNT_USERS_CSV = "CompanyAccounts.csv";
            public static final String CONVERTDEFENDANTACCOUNT_CSV = "GetDefendantAccountsToConvert.csv";

            public static final String USERS_FILE_PATH = Paths.get(USERS_CSV).toString();  
            public static final String CHECKER_USERS_FILE_PATH = Paths.get(CHECKER_USERS_CSV).toString();    
            public static final String INPUTTER_USERS_FILE_PATH = Paths.get(INPUTTER_USERS_CSV).toString();  
            //MH and here
            public static final String SEARCHVIEW_USERS_FILE_PATH = Paths.get(SEARCHVIEW_USERS_CSV).toString();  
            public static final String DRAFT_ACCOUNTS_FILE_PATH = Paths.get(DRAFT_ACCOUNTS_CSV).toString();  
            public static final String MAJOR_CREDITOR_USERS_FILE_PATH = Paths.get(MAJOR_CREDITOR_USERS_CSV).toString();  
            public static final String MINOR_CREDITOR_USERS_FILE_PATH = Paths.get(MINOR_CREDITOR_USERS_CSV).toString();  
            public static final String AMEND_ENFORCEMENT_USERS_FILE_PATH = Paths.get(AMEND_ENFORCEMENT_USERS_CSV).toString();  
            public static final String DEFENDANT_SEARCH_ACCOUNTS_FILE_PATH = Paths.get(DEFENDANT_SEARCH_ACCOUNTS_CSV).toString();  
            public static final String DEFENDANT_SEARCH_USERS_FILE_PATH = Paths.get(DEFENDANT_SEARCH_USERS_CSV).toString();
            public static final String CONSOLIDATED_SEARCH_USERS_FILE_PATH = Paths.get(CONSOLIDATED_SEARCH_USERS_CSV).toString();
            public static final String DEFENDANT_ALIAS_SEARCH_USERS_FILE_PATH = Paths.get(DEFENDANT_ALIAS_SEARCH_USERS_CSV).toString();  
            public static final String DEFENDANT_ALIAS_SEARCH_ALIAS_ACCOUNTS_FILE_PATH = Paths.get(DEFENDANT_SEARCH_ALIAS_ACCOUNTS_CSV).toString();  
            public static final String DEFENDANT_SEARCH_ACCOUNTS_NUMBER_USERS_FILE_PATH = Paths.get(DEFENDANT_SEARCH_ACCOUNTS_NUMBER_USERS_CSV).toString();  
            public static final String DEFENDANT_SEARCH_ACCOUNTS_NUMBER_FILE_PATH = Paths.get(DEFENDANT_SEARCH_ACCOUNTS_NUMBER_CSV).toString();  
            public static final String DEFENDANT_SEARCH_ACCOUNTS_PROSECUTOR_CASE_REFERENCE_USERS_FILE_PATH = Paths.get(DEFENDANT_SEARCH_ACCOUNTS_PROSECUTOR_CASE_REFERENCE_USERS_CSV).toString();  
            public static final String DEFENDANT_SEARCH_ACCOUNTS_PROSECUTOR_CASE_REFERENCE_FILE_PATH = Paths.get(DEFENDANT_SEARCH_ACCOUNTS_PROSECUTOR_CASE_REFERENCE_CSV).toString();  

            public static final String COMPANYACCOUNT_USERS_FILE_PATH = Paths.get(COMPANYACCOUNT_USERS_CSV).toString();  
            public static final String CONVERTDEFENDANTACCOUN_FILE_PATH = Paths.get(CONVERTDEFENDANTACCOUNT_CSV).toString();  

            
        }

        public static class DocumentFiles {
            private static final String[] AVAILABLE_DOCUMENTS = {"SampleDoc2.docx"};

            public static String getRandomDocument() {
                return AVAILABLE_DOCUMENTS[new Random().nextInt(AVAILABLE_DOCUMENTS.length)];
            }
        }

        public static Path getFullPath(String filename) {
            return Paths.get(CSV_BASE_PATH, filename);
        }
    }
 // ------------------------- Performance Configuration -----------------------------
        public static class PerformanceConfig {

																	 
        public static final int INPUTTER_USERS = Integer.parseInt(
            System.getProperty("performance.inputters", "1")
        );

        public static final int CHECKER_USERS = Integer.parseInt(
            System.getProperty("performance.checkers", "1")
        );

        public static final int EXISTING_USERS = Integer.parseInt(
            System.getProperty("performance.existing", "1")
        );

        public static final int SEARCH_VIEW_USERS = Integer.parseInt(
            System.getProperty("performance.searchViewUsers", "1")
        );  
        public static final int CONSOLIDATED_SEARCH_VIEW_USERS = Integer.parseInt(
            System.getProperty("performance.consolidatedSearchViewUsers", "1")
        );      
                
        public static final int SEARCH_ACCOUNT_NUMBER_USERS = Integer.parseInt(
            System.getProperty("performance.searchAccountNumberUsers", "1")
        );  
        
        public static final int SEARCH_ALIASES_ACCOUNT_USERS = Integer.parseInt(
            System.getProperty("performance.searchAliasesAccountUsers", "1")
        );

        public static final int SEARCH_PROSECUTOR_REFERENCE_ACCOUNT_USERS = Integer.parseInt(
            System.getProperty("performance.searchProsecutorCaseReferenceAccountUsers", "1")
        );
        
        public static final int PG_USERS_CSV = Integer.parseInt(
            System.getProperty("performance.pGUsers", "1")
        );  
        public static final int MAJOR_CREDITOR_USERS = Integer.parseInt(
            System.getProperty("performance.majorCreditorUsers", "1")
        );
        public static final int MINOR_CREDITOR_USERS = Integer.parseInt(
            System.getProperty("performance.minorCreditorUsers", "1")
        );
                public static final int ENFORCEMENT_USERS = Integer.parseInt(
            System.getProperty("performance.enforcementUsers", "1")
        );      
        
        public static final int CONVERT_ACCOUNT_USERS = Integer.parseInt(
            System.getProperty("performance.convertUsers", "1")
        );

        public static final int AMEND_USERS = Integer.parseInt(
            System.getProperty("performance.amend", "1")
        );

        public static final int RAMP_DURATION_MINUTES = Integer.parseInt(
            System.getProperty("performance.rampup.minutes", "10")
        );
        //changed from max 60 to 7 to see if I can end a test anytime
        public static final int SIMULATION_DURATION_MINUTES = Integer.parseInt(
            System.getProperty("performance.duration.minutes", "70")
        );
        
        public static final String USER_PASSWORD =
            System.getProperty("performance.UsersPassword", "OpalTester01");  

        public static Duration getRampDuration() {
            return Duration.ofMinutes(RAMP_DURATION_MINUTES);
        }

        public static Duration getSimulationDuration() {
            return Duration.ofMinutes(SIMULATION_DURATION_MINUTES);
        }
    }


    // ------------------------- Proxy Configuration -----------------------------

    public static class ProxyConfig {
        public static final String HOST = getConfigProperty("proxy.host", "127.0.0.1");
        public static final int PORT = getConfigPropertyAsInt("proxy.port", 8888);
        public static final boolean ENABLED = getConfigPropertyAsBoolean("proxy.enabled", false);
    }//changed proxy to false/true for fiddler values

    public static final class TestingConfig {

        // Account type distribution (must sum to TOTAL_ACCOUNTS)
        // For 1,000 accounts: 500 FIXED, 400 FINE, 100 CONDITIONAL
        public static final int FIXED_ACCOUNTS = Integer.parseInt(
            System.getProperty("performance.createFixedAccounts", "500")
        );

								   
        public static final int FINE_ACCOUNTS = Integer.parseInt(
            System.getProperty("performance.createFineAccounts", "400")
        );

						
        public static final int CONDITIONAL_ACCOUNTS = Integer.parseInt(
            System.getProperty("performance.createConditionalAccounts", "100")
        );

        // Total (derived from above)
        public static final int TOTAL_ACCOUNTS = 
            FIXED_ACCOUNTS + FINE_ACCOUNTS + CONDITIONAL_ACCOUNTS;

    }
    
    public static class LoggingConfig {

           // Enable/disable diagnostic request logging
        public static final boolean ENABLE_DIAGNOSTIC_LOGGING =
                Boolean.parseBoolean(
                        System.getProperty("enableDiagnosticLogging", "false"));
    }
}
