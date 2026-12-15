package simulations.Scripts.Utilities;

import io.gatling.javaapi.core.ChainBuilder;
import io.gatling.javaapi.core.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static io.gatling.javaapi.core.CoreDsl.exec;

public class UserInfoLogger {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(UserInfoLogger.class);

    private static boolean isGateway(Integer code) {
        return code != null && (code == 502 || code == 504);
    }

    public static ChainBuilder logSessionStatus(String stepName) {
        return exec(session -> {
            LOGGER.info(
                    "Scenario='{}' | GatlingUser={} | STEP='{}' | session.isFailed()={}",
                    session.scenario(),
                    session.userId(),
                    stepName,
                    session.isFailed()
            );

            return session;
        });
    }

    /**
     * Call after Header-summary. If the HTTP request returned 200 but its
     * response did not provide a nonblank party ID, log the relevant context
     * and mark the session failed.
     */
    public static ChainBuilder logAndFailIfPartyIdMissing() {
        return exec(session -> {
            Integer statusCode = session.contains("httpStatus")
                    ? session.getInt("httpStatus")
                    : null;

            // Only inspect the extracted ID when Header-summary returned 200.
            if (statusCode == null || statusCode != 200) {
                return session;
            }

            String partyId = session.contains("defendant_account_party_id")
                    ? session.getString("defendant_account_party_id")
                    : null;

            if (partyId == null || partyId.isBlank()) {
                String userName = session.contains("Username")
                        ? session.getString("Username")
                        : "N/A";
                String accountId = session.contains("defendant_account_id")
                        ? session.getString("defendant_account_id")
                        : "N/A";
                String accountType = session.contains("account_type")
                        ? session.getString("account_type")
                        : "N/A";
                String businessUnitId = session.contains("getBusinessUnitId")
                        ? session.getString("getBusinessUnitId")
                        : "N/A";

                LOGGER.error(
                        "Scenario='{}' | GatlingUser={} | User='{}' "
                                + "| Header-summary returned no party ID "
                                + "| defendant_account_id='{}' "
                                + "| account_type='{}' | business_unit_id='{}' "
                                + "| party_id={}",
                        session.scenario(),
                        session.userId(),
                        userName,
                        accountId,
                        accountType,
                        businessUnitId,
                        partyId == null ? "MISSING" : "BLANK"
                );

                return session.markAsFailed();
            }

            return session;
        });
    }

    public static ChainBuilder logDetailedErrorMessage(String requestName) {
        return exec(session -> {
            String scenario = session.scenario();
            long gatlingUserId = session.userId();

            Integer statusCode = session.contains("httpStatus")
                    ? session.getInt("httpStatus")
                    : null;

            String responseBody = session.contains("responseBody")
                    ? session.getString("responseBody")
                    : "N/A";

            String errorType = session.contains("errorType")
                    ? session.getString("errorType")
                    : "N/A";

            String errorTitle = session.contains("errorTitle")
                    ? session.getString("errorTitle")
                    : "N/A";

            String errorStatus = session.contains("errorStatus")
                    ? session.getString("errorStatus")
                    : "N/A";

            String detail = session.contains("getDetail")
                    ? session.getString("getDetail")
                    : "N/A";

            String userName = session.contains("Username")
                    ? session.getString("Username")
                    : "N/A";

            boolean sessionFailed = session.isFailed();
            boolean gatewayError = isGateway(statusCode);

            // Keep these accepted statuses aligned with the endpoint's checks.
            boolean requestSucceeded =
                    !sessionFailed
                            && statusCode != null
                            && (statusCode == 200 || statusCode == 201);

            if (AppConfig.LoggingConfig.ENABLE_DIAGNOSTIC_LOGGING) {
                LOGGER.info(
                        """
                        Scenario: '{}'
                        Gatling User: {}
                        Request: '{}'
                        Session Failed: {}
                        Request Successful by HTTP status: {}
                        Gateway Error: {}
                        Status Code: {}
                        """,
                        scenario,
                        gatlingUserId,
                        requestName,
                        sessionFailed,
                        requestSucceeded,
                        gatewayError,
                        statusCode
                );
            }

            if (requestSucceeded) {
                LOGGER.info(
                        "Scenario='{}' | GatlingUser={} | Request='{}' "
                                + "SUCCEEDED | Status Code: {} | User: {}",
                        scenario,
                        gatlingUserId,
                        requestName,
                        statusCode,
                        userName
                );

                return session;
            }

            int totalErrorCount = AccountCounters.ERROR_COUNT.incrementAndGet();
            int statusCodeCount =
                    AccountCounters.incrementErrorCountForCode(statusCode);

            String statusCodeLabel = statusCode == null
                    ? "NO_HTTP_STATUS"
                    : statusCode.toString();

            if (gatewayError) {
                LOGGER.error(
                        """
                        Scenario: '{}'
                        Gatling User: {}
                        Total Error Count: {}
                        Count for HTTP status {}: {}
                        Request '{}' FAILED (Gateway Error)
                        Status Code: {}
                        User: {}
                        Response Body:
                        {}
                        """,
                        scenario,
                        gatlingUserId,
                        totalErrorCount,
                        statusCodeLabel,
                        statusCodeCount,
                        requestName,
                        statusCodeLabel,
                        userName,
                        responseBody
                );

                return session;
            }

            LOGGER.error(
                    """
                    Scenario: '{}'
                    Gatling User: {}
                    Total Error Count: {}
                    Count for HTTP status {}: {}
                    Request '{}' FAILED
                    Status Code: {}
                    Error Type: {}
                    Error Title: {}
                    Error Status: {}
                    User: {}
                    Detail: {}
                    Response Body:
                    {}
                    """,
                    scenario,
                    gatlingUserId,
                    totalErrorCount,
                    statusCodeLabel,
                    statusCodeCount,
                    requestName,
                    statusCodeLabel,
                    errorType,
                    errorTitle,
                    errorStatus,
                    userName,
                    detail,
                    responseBody
            );

            return session;
        });
    }
}