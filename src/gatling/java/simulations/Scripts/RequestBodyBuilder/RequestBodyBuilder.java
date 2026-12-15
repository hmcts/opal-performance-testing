package simulations.Scripts.RequestBodyBuilder;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import io.gatling.javaapi.core.Session;
import simulations.Scripts.Utilities.DataGenerator;
/**
 * Factory class for building various request bodies used in the application.
 * This class delegates to specialised builders for each type of request.
 */
public class RequestBodyBuilder {

        public static String buildLoginRequestBody(Session session) {

        String userName = session.get("Username") != null ? session.get("Username").toString() : "";
        String getSFT = session.get("getSFT") != null ? "" + session.get("getSFT").toString() + "" : "null";
        String getSCtx = session.get("getSCtx") != null ? "" + session.get("getSCtx").toString() + "" : "null";


        return String.format("{\"checkPhones\": false," 
        + "\"country\":\"GB\","
        + "\"federationFlags\": 0,"
        + "\"flowToken\":\"%s\","
        + "\"forceotclogin\": false,"
        + "\"isAccessPassSupported\": true,"
        + "\"isCookieBannerShown\": false,"
        + "\"isExternalFederationDisallowed\": false,"
        + "\"isFidoSupported\": true,"
        + "\"isOtherIdpSupported\": false,"
        + "\"isQrCodePinSupported\": true,"
        + "\"isRemoteConnectSupported\": false,"
        + "\"isRemoteNGCSupported\": true,"
        + "\"isSignup\": false,"
        + "\"originalRequest\":\"%s\","
        +"\"username\":\"%s\"}",        
        getSFT, getSCtx, userName );
    }    

    public static String BuildDraftAccountRequestBody(Session session) {

        String userName = session.get("getUserName") != null ? session.get("getUserName").toString() : "";
        String businessUnitId = session.get("selectedBusinessUnitId") != null ? session.get("selectedBusinessUnitId").toString() : "";
        String businessUnitUserIds = session.get("selectedbusinessUnitUserIds") != null ? session.get("selectedbusinessUnitUserIds").toString() : ""; 
        String courtId = session.get("getCourtId") != null ? session.get("getCourtId").toString() : ""; 
        String prosecutorId = session.get("selectedProsecutorId") != null ? session.get("selectedProsecutorId").toString() : ""; 
        String prosecutorName = session.get("selectedProsecutorName") != null ? session.get("selectedProsecutorName").toString() : ""; 
        String todaydate = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE);
       
        
        // Generate random values using DataGenerator
        String forename = DataGenerator.generateRandomFirstName();
        String surname = DataGenerator.generateRandomLastName();
        String employeeRef = DataGenerator.generateRandomEmployeeReference();
        String vehicleReg = DataGenerator.generateRandomVehicleRegistration();
        String nin = DataGenerator.generateRandomNationalInsuranceNumber();
        String fpRegNumber = DataGenerator.generateRandomFPRegistrationNumber();
        String noticeNumber = DataGenerator.generateRandomNoticeNumber();
        String addressLine1 = session.get("generatedAddressLine1") != null ? session.get("generatedAddressLine1").toString() : DataGenerator.generateRandomAddress();
        String addressLine2 = session.get("generatedAddressLine2") != null ? session.get("generatedAddressLine2").toString() : DataGenerator.generateRandomCity();
        String prosecutorCaseRef = session.get("generatedProsecutorCaseRef") != null ? session.get("generatedProsecutorCaseRef").toString() : ("CASE" + DataGenerator.generateRandomNumber(100000, 999999));
        String accountNoteText = "Account review for " + forename + " " + surname;
        String adultDob = DataGenerator.generateRandomAdultDateOfBirth();
        String aliasesForename = session.get("generatedAliases") != null ? session.get("generatedAliases").toString() : DataGenerator.generateRandomAliasesFirstName();
        String aliasessurname = session.get("generatedAliases") != null ? session.get("generatedAliases").toString() : DataGenerator.generateRandomAliasesLastName();

        // Store generated data in session for reuse in other methods
        session.set("generatedForename", forename);
        session.set("generatedSurname", surname);
        session.set("generatedNin", nin);
        session.set("generatedVehicleReg", vehicleReg);
        session.set("generatedEmployeeRef", employeeRef);
        session.set("generatedAddressLine1", DataGenerator.generateRandomAddress());
        session.set("generatedAddressLine2", DataGenerator.generateRandomCity());
        session.set("generatedVehicleMake", DataGenerator.generateRandomVehicleMake());
        session.set("generatedEmployerCompanyName", DataGenerator.generateRandomEmployerName());
        session.set("generatedProsecutorCaseRef", "CASE" + DataGenerator.generateRandomNumber(100000, 999999));
        session.set("generatedEmployerAddressLine1", DataGenerator.generateRandomAddress());
        session.set("generatedEmployerAddressLine2", DataGenerator.generateRandomCity());

        return String.format(
        "{\n" +
        "    \"account\": {\n" +
        "        \"account_notes\": [\n" +
        "            {\n" +
        "                \"account_note_serial\": 3,\n" +
        "                \"account_note_text\": \"%s\",\n" +
        "                \"note_type\": \"AC\"\n" +
        "            },\n" +
        "            {\n" +
        "                \"account_note_serial\": 2,\n" +
        "                \"account_note_text\": \"%s\",\n" +
        "                \"note_type\": \"AA\"\n" +
        "            }\n" +
        "        ],\n" +
        "        \"account_sentence_date\": \"2026-01-07\",\n" +
        "        \"account_type\": \"Fixed Penalty\",\n" +
        "        \"collection_order_date\": null,\n" +
        "        \"collection_order_made\": null,\n" +
        "        \"collection_order_made_today\": null,\n" +
        "        \"defendant\": {\n" +
        "            \"address_line_1\": \"%s\",\n" +
        "            \"address_line_2\": \"%s\",\n" +
        "            \"address_line_3\": \"United Kingdom\",\n" +
        "            \"address_line_4\": null,\n" +
        "            \"address_line_5\": null,\n" +
        "            \"company_flag\": false,\n" +
        "            \"company_name\": null,\n" +
        "            \"cro_number\": null,\n" +
        "            \"custody_status\": null,\n" +
        "            \"debtor_detail\": {\n" +
        "                \"aliases\": [\n" +
        "                   {\n" +
        "                       \"alias_company_name\": null,\n" +
        "                       \"alias_forenames\": \"%s\",\n" +
        "                       \"alias_surname\": \"%s\"\n" +
        "                   }\n" +
        "                ],\n" +
        "                \"document_language\": null,\n" +
        "                \"employee_reference\": null,\n" +
        "                \"employer_address_line_1\": null,\n" +
        "                \"employer_address_line_2\": null,\n" +
        "                \"employer_address_line_3\": null,\n" +
        "                \"employer_address_line_4\": null,\n" +
        "                \"employer_address_line_5\": null,\n" +
        "                \"employer_company_name\": null,\n" +
        "                \"employer_email_address\": null,\n" +
        "                \"employer_post_code\": null,\n" +
        "                \"employer_telephone_number\": null,\n" +
        "                \"hearing_language\": null,\n" +
        "                \"vehicle_make\": null,\n" +
        "                \"vehicle_registration_mark\": null\n" +
        "            },\n" +
        "            \"dob\": \"%s\",\n" +
        "            \"driving_licence_number\": null,\n" +
        "            \"email_address_1\": null,\n" +
        "            \"email_address_2\": null,\n" +
        "            \"ethnicity_observed\": null,\n" +
        "            \"ethnicity_self_defined\": null,\n" +
        "            \"forenames\": \"%s\",\n" +
        "            \"gender\": null,\n" +
        "            \"interpreter_lang\": null,\n" +
        "            \"national_insurance_number\": null,\n" +
        "            \"nationality_1\": null,\n" +
        "            \"nationality_2\": null,\n" +
        "            \"occupation\": null,\n" +
        "            \"parent_guardian\": null,\n" +
        "            \"pnc_id\": null,\n" +
        "            \"post_code\": \"SW1A 1AA\",\n" +
        "            \"prison_number\": null,\n" +
        "            \"surname\": \"%s\",\n" +
        "            \"telephone_number_business\": null,\n" +
        "            \"telephone_number_home\": null,\n" +
        "            \"telephone_number_mobile\": null,\n" +
        "            \"title\": \"Mr\"\n" +
        "        },\n" +
        "        \"defendant_type\": \"adultOrYouthOnly\",\n" +
        "        \"enforcement_court_id\": %s,\n" +
        "        \"fp_ticket_detail\": {\n" +
        "            \"date_of_issue\": \"2026-01-07\",\n" +
        "            \"fp_driving_licence_number\": \"ABCDE123456AA1B1\",\n" +
        "            \"fp_registration_number\": \"%s\",\n" +
        "            \"notice_number\": \"%s\",\n" +
        "            \"notice_to_owner_hirer\": \"ASFAS3523\",\n" +
        "            \"place_of_offence\": \"London High Street\",\n" +
        "            \"time_of_issue\": \"14:00\"\n" +
        "        },\n" +
        "        \"offences\": [\n" +
        "            {\n" +
        "                \"date_of_sentence\": \"2026-01-07\",\n" +
        "                \"imposing_court_id\": null,\n" +
        "                \"impositions\": [\n" +
        "                    {\n" +
        "                        \"amount_imposed\": 800,\n" +
        "                        \"amount_paid\": 0,\n" +
        "                        \"major_creditor_id\": null,\n" +
        "                        \"minor_creditor\": null,\n" +
        "                        \"result_id\": \"FO\"\n" +
        "                    }\n" +
        "                ],\n" +
        "                \"offence_id\": 294885\n" +
        "            }\n" +
        "        ],\n" +
        "        \"originator_id\": %s,\n" +
        "        \"originator_name\": \"%s\",\n" +
        "        \"originator_type\": \"FP\",\n" +
        "        \"payment_card_request\": null,\n" +
        "        \"payment_terms\": {\n" +
        "            \"default_days_in_jail\": null,\n" +
        "            \"effective_date\": null,\n" +
        "            \"enforcements\": null,\n" +
        "            \"instalment_amount\": null,\n" +
        "            \"instalment_period\": null,\n" +
        "            \"lump_sum_amount\": null,\n" +
        "            \"payment_terms_type_code\": \"B\"\n" +
        "        },\n" +
        "        \"prosecutor_case_reference\": \"%s\",\n" +
        "        \"suspended_committal_date\": null\n" +
        "    },\n" +
        "    \"account_snapshot\": null,\n" +
        "    \"account_status\": \"Submitted\",\n" +
        "    \"account_status_date\": null,\n" +
        "    \"account_status_message\": null,\n" +
        "    \"account_type\": \"Fixed Penalty\",\n" +
        "    \"business_unit_id\": %s,\n" +
        "    \"created_at\": null,\n" +
        "    \"draft_account_id\": null,\n" +
        "    \"submitted_by\": \"%s\",\n" +
        "    \"submitted_by_name\": \"%s\",\n" +
        "    \"version\": \"0\"\n" +
        "}",
        accountNoteText, accountNoteText, addressLine1, addressLine2,         
        aliasesForename, aliasessurname, adultDob, forename, surname, courtId, fpRegNumber, noticeNumber,
        prosecutorId, prosecutorName, prosecutorCaseRef, businessUnitId, businessUnitUserIds, userName, todaydate, userName);
    }

    public static String BuildDraftAccountFineRequestBody(Session session) {

        String userName = session.get("getUserName") != null ? session.get("getUserName").toString() : "";
        String businessUnitId = session.get("selectedBusinessUnitId") != null ? session.get("selectedBusinessUnitId").toString() : "";
        String businessUnitUserIds = session.get("selectedBusinessUnitUserId") != null ? session.get("selectedBusinessUnitUserId").toString() : ""; 
        String courtId = session.get("getCourtId") != null ? session.get("getCourtId").toString() : ""; 
     //   String prosecutorId = session.get("selectedProsecutorId") != null ? session.get("selectedProsecutorId").toString() : ""; 
      //  String prosecutorName = session.get("selectedProsecutorName") != null ? session.get("selectedProsecutorName").toString() : ""; 
        String majorCreditorId = session.get("selectedMajorCreditorId") != null ? session.get("selectedMajorCreditorId").toString() : ""; 
        String LocalJusticeAreaName = session.get("selectedLocalJusticeAreaName") != null ? session.get("selectedLocalJusticeAreaName").toString() : ""; 
        String LocalJusticeAreaId = session.get("selectedLocalJusticeAreaId") != null ? session.get("selectedLocalJusticeAreaId").toString() : ""; 



        // Retrieve reused data from session (generated in BuildDraftAccountRequestBody)
        String forename = session.get("generatedForename") != null ? session.get("generatedForename").toString() : DataGenerator.generateRandomFirstName();
        String surname = session.get("generatedSurname") != null ? session.get("generatedSurname").toString() : DataGenerator.generateRandomLastName();
        String vehicleReg = session.get("generatedVehicleReg") != null ? session.get("generatedVehicleReg").toString() : DataGenerator.generateRandomVehicleRegistration();
        String email1 = session.get("generatedEmail1") != null ? session.get("generatedEmail1").toString() : (forename.toLowerCase() + "." + surname.toLowerCase() + "@example.com");
        String employerCompanyName = session.get("generatedEmployerCompanyName") != null ? session.get("generatedEmployerCompanyName").toString() : DataGenerator.generateRandomEmployerName();
        String employeeRef = session.get("generatedEmployeeRef") != null ? session.get("generatedEmployeeRef").toString() : DataGenerator.generateRandomEmployeeReference();
        String addressLine1 = session.get("generatedAddressLine1") != null ? session.get("generatedAddressLine1").toString() : DataGenerator.generateRandomAddress();
        String addressLine2 = session.get("generatedAddressLine2") != null ? session.get("generatedAddressLine2").toString() : DataGenerator.generateRandomCity();
        String vehicleMake = session.get("generatedVehicleMake") != null ? session.get("generatedVehicleMake").toString() : DataGenerator.generateRandomVehicleMake();
        String prosecutorCaseRef = session.get("generatedProsecutorCaseRef") != null ? session.get("generatedProsecutorCaseRef").toString() : ("CASE" + DataGenerator.generateRandomNumber(100000, 999999));
        String employerAddressLine1 = session.get("generatedEmployerAddressLine1") != null ? session.get("generatedEmployerAddressLine1").toString() : DataGenerator.generateRandomAddress();
        String employerAddressLine2 = session.get("generatedEmployerAddressLine2") != null ? session.get("generatedEmployerAddressLine2").toString() : DataGenerator.generateRandomCity();
        String accountNoteText = "Account review for " + forename + " " + surname;
        String adultDob = DataGenerator.generateRandomAdultDateOfBirth();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String responseDate = LocalDate.now().plusWeeks(3).format(formatter);
        String aliasesForename = session.get("generatedAliases") != null ? session.get("generatedAliases").toString() : DataGenerator.generateRandomAliasesFirstName();
        String aliasessurname = session.get("generatedAliases") != null ? session.get("generatedAliases").toString() : DataGenerator.generateRandomAliasesLastName();

        System.out.println("courtId = " + courtId);
        System.out.println("LocalJusticeAreaId = " + LocalJusticeAreaId);
        System.out.println("LocalJusticeAreaName = " + LocalJusticeAreaName);
        System.out.println("businessUnitId = " + businessUnitId);

        return String.format(
        "{\n" +
        "    \"account\": {\n" +
        "            \"account_notes\": [\n" +
        "             {\n" +
        "                \"account_note_serial\": 3,\n" +
        "                \"account_note_text\": \"%s\",\n" +
        "                \"note_type\": \"AC\"\n" +
        "              },\n" +
        "              {\n" +
        "                \"account_note_serial\": 2,\n" +
        "                \"account_note_text\": \"%s\",\n" +
        "                \"note_type\": \"AA\"\n" +
        "              }\n" +
        "            ],\n" +
        "        \"account_sentence_date\": \"2026-01-14\",\n" + 
        "        \"account_type\": \"Fine\",\n" +
        "        \"collection_order_date\": null,\n" +
        "        \"collection_order_made\": null,\n" +
        "        \"collection_order_made_today\": null,\n" +
        "        \"defendant\": {\n" +
        "            \"address_line_1\": \"%s\",\n" +
        "            \"address_line_2\": \"%s\",\n" +
        "            \"address_line_3\": null,\n" +
        "            \"address_line_4\": null,\n" +
        "            \"address_line_5\": null,\n" +
        "            \"company_flag\": false,\n" +
        "            \"company_name\": null,\n" +
        "            \"cro_number\": null,\n" +
        "            \"custody_status\": null,\n" +
        "            \"debtor_detail\": {\n" +
        "                \"aliases\": [\n" +
        "                   {\n" +
        "                       \"alias_company_name\": null,\n" +
        "                       \"alias_forenames\": \"%s\",\n" +
        "                       \"alias_surname\": \"%s\"\n" +
        "                   }\n" +
        "                ],\n" +        
        "                \"document_language\": null,\n" +
        "                \"employee_reference\": \"%s\",\n" +
        "                \"employer_address_line_1\": \"%s\",\n" +
        "                \"employer_address_line_2\": \"%s\",\n" +
        "                \"employer_address_line_3\": null,\n" +
        "                \"employer_address_line_4\": null,\n" +
        "                \"employer_address_line_5\": null,\n" +
        "                \"employer_company_name\": \"%s\",\n" +
        "                \"employer_email_address\": null,\n" +
        "                \"employer_post_code\": null,\n" +
        "                \"employer_telephone_number\": null,\n" +
        "                \"hearing_language\": null,\n" +
        "                \"vehicle_make\": \"%s\",\n" +
        "                \"vehicle_registration_mark\": \"%s\"\n" +
        "            },\n" +
        "            \"dob\": \"%s\",\n" +
        "            \"driving_licence_number\": null,\n" +
        "            \"email_address_1\": \"%s\",\n" +
        "            \"email_address_2\": null,\n" +  
        "            \"ethnicity_observed\": null,\n" +
        "            \"ethnicity_self_defined\": null,\n" +
        "            \"forenames\": \"%s\",\n" +
        "            \"gender\": null,\n" +
        "            \"interpreter_lang\": null,\n" +
        "            \"national_insurance_number\": null,\n" +
        "            \"nationality_1\": null,\n" +
        "            \"nationality_2\": null,\n" + 
        "            \"occupation\": null,\n" +
        "            \"parent_guardian\": null,\n" +
        "            \"pnc_id\": null,\n" +
        "            \"post_code\": null,\n" +
        "            \"prison_number\": null,\n" +
        "            \"surname\": \"%s\",\n" +
        "            \"telephone_number_business\": null,\n" +
        "            \"telephone_number_home\": null,\n" +
        "            \"telephone_number_mobile\": null,\n" +
        "            \"title\": \"Mr\"\n" +
        "        },\n" +
        "        \"defendant_type\": \"adultOrYouthOnly\",\n" +
        "        \"enforcement_court_id\": %s,\n" +
        "        \"fp_ticket_detail\": null,\n" +
        "        \"offences\": [\n" +
        "            {\n" +
        "                \"date_of_sentence\": \"2026-01-14\",\n" +
        "                \"imposing_court_id\": null,\n" +
        "                \"impositions\": [\n" +
        "                    {\n" +
        "                        \"amount_imposed\": 500,\n" +
        "                        \"amount_paid\": 200,\n" +
        "                        \"major_creditor_id\": %s,\n" +
        "                        \"minor_creditor\": null,\n" +
        "                        \"result_id\": \"FCOMP\"\n" +
        "                    }\n" +
        "                ],\n" +
        "                \"offence_id\": 294885\n" +
        "            }\n" +
        "        ],\n" +
        "        \"originator_id\": %s,\n" +
        "        \"originator_name\": \"%s\",\n" +
        "        \"originator_type\": \"NEW\",\n" +
        "        \"payment_card_request\": null,\n" +
        "        \"payment_terms\": {\n" +
        "            \"default_days_in_jail\": null,\n" +
        "            \"effective_date\": \"2026-01-14\",\n" +
        "            \"enforcements\": [\n" +
        "               {\n" +
        "                   \"enforcement_result_responses\": [\n" +
        "                       {\n" +
        "                           \"parameter_name\": \"earliestreleasedate\",\n" +
        "                           \"response\": \"%s\"\n" +
        "                       },\n" +
        "                       {\n" +
        "                           \"parameter_name\": \"prisonandprisonnumber\",\n" +
        "                           \"response\": \"test\"\n" +
        "                       }\n" +
        "                     ],\n" +
        "                    \"result_id\": \"PRIS\"\n" +
        "                }\n" +
        "              ],\n" +
        "            \"instalment_amount\": null,\n" +
        "            \"instalment_period\": null,\n" +
        "            \"lump_sum_amount\": null,\n" +
        "            \"payment_terms_type_code\": \"B\"\n" +
        "        },\n" +
        "        \"prosecutor_case_reference\": \"%s\",\n" +
        "        \"suspended_committal_date\": null\n" +
        "    },\n" +    
        "    \"account_snapshot\": null,\n" +
        "    \"account_status\": \"Submitted\",\n" +
        "    \"account_status_date\": null,\n" +
        "    \"account_status_message\": null,\n" +
        "    \"account_type\": \"Fine\",\n" +
        "    \"business_unit_id\": %s,\n" +
        "    \"created_at\": null,\n" +
        "    \"draft_account_id\": null,\n" +
        "    \"submitted_by\": \"%s\",\n" +
        "    \"submitted_by_name\": \"%s\",\n" + 
        "    \"version\": \"0\"\n" +
        "}",
        accountNoteText, accountNoteText, 
        addressLine1, addressLine2, aliasesForename, aliasessurname, employeeRef, employerAddressLine1, 
        employerAddressLine2, employerCompanyName, vehicleMake, vehicleReg, 
        adultDob, email1, forename, surname,        
        courtId, majorCreditorId, LocalJusticeAreaId, LocalJusticeAreaName,responseDate, prosecutorCaseRef, 
        businessUnitId, businessUnitUserIds, userName);
    }

    public static String BuildDraftAccountParentGuardianRequestBody(Session session) {

        String userName = session.get("getUserName") != null ? session.get("getUserName").toString() : "";
        String businessUnitId = session.get("selectedBusinessUnitId") != null ? session.get("selectedBusinessUnitId").toString() : "";
        String businessUnitUserIds = session.get("selectedBusinessUnitUserId") != null ? session.get("selectedBusinessUnitUserId").toString() : ""; 
        String courtId = session.get("getCourtId") != null ? session.get("getCourtId").toString() : ""; 
        String prosecutorId = session.get("selectedProsecutorId") != null ? session.get("selectedProsecutorId").toString() : ""; 
        String prosecutorName = session.get("selectedProsecutorName") != null ? session.get("selectedProsecutorName").toString() : ""; 
        String LocalJusticeAreaName = session.get("selectedLocalJusticeAreaName") != null ? session.get("selectedLocalJusticeAreaName").toString() : ""; 
        String LocalJusticeAreaId = session.get("selectedLocalJusticeAreaId") != null ? session.get("selectedLocalJusticeAreaId").toString() : ""; 


        // Retrieve reused data from session (generated in BuildDraftAccountRequestBody)
        String forename = session.get("generatedForename") != null ? session.get("generatedForename").toString() : DataGenerator.generateRandomFirstName();
        String surname = session.get("generatedSurname") != null ? session.get("generatedSurname").toString() : DataGenerator.generateRandomLastName();
        String vehicleReg = session.get("generatedVehicleReg") != null ? session.get("generatedVehicleReg").toString() : DataGenerator.generateRandomVehicleRegistration();
        String email1 = session.get("generatedEmail1") != null ? session.get("generatedEmail1").toString() : (forename.toLowerCase() + "." + surname.toLowerCase() + "@example.com");
        String employerCompanyName = session.get("generatedEmployerCompanyName") != null ? session.get("generatedEmployerCompanyName").toString() : DataGenerator.generateRandomEmployerName();
        String employeeRef = session.get("generatedEmployeeRef") != null ? session.get("generatedEmployeeRef").toString() : DataGenerator.generateRandomEmployeeReference();
        String addressLine1 = session.get("generatedAddressLine1") != null ? session.get("generatedAddressLine1").toString() : DataGenerator.generateRandomAddress();
        String addressLine2 = session.get("generatedAddressLine2") != null ? session.get("generatedAddressLine2").toString() : DataGenerator.generateRandomCity();
        String vehicleMake = session.get("generatedVehicleMake") != null ? session.get("generatedVehicleMake").toString() : DataGenerator.generateRandomVehicleMake();
        String prosecutorCaseRef = session.get("generatedProsecutorCaseRef") != null ? session.get("generatedProsecutorCaseRef").toString() : ("CASE" + DataGenerator.generateRandomNumber(100000, 999999));
        String employerAddressLine1 = session.get("generatedEmployerAddressLine1") != null ? session.get("generatedEmployerAddressLine1").toString() : DataGenerator.generateRandomAddress();
        String accountNoteText = "Account review for " + forename + " " + surname;
        String pgAddressLine1 = session.get("generatedPGAddressLine1") != null ? session.get("generatedPGAddressLine1").toString() : DataGenerator.generateRandomAddress();
        String pgAddressLine2 = session.get("generatedPGAddressLine2") != null ? session.get("generatedPGAddressLine2").toString() : DataGenerator.generateRandomAddress();
        String pgEmail1 = session.get("generatedPGEmail1") != null ? session.get("generatedPGEmail1").toString() : (forename.toLowerCase() + "." + surname.toLowerCase() + "@example.com");
        String pgForename = session.get("generatedPGForename") != null ? session.get("generatedPGForename").toString() : DataGenerator.generateRandomFirstName();
        String pgSurname = session.get("generatedPGSurname") != null ? session.get("generatedPGSurname").toString() : DataGenerator.generateRandomLastName();
        String adultDob = DataGenerator.generateRandomAdultDateOfBirth();
        String youthDob = DataGenerator.generateRandomYouthDateOfBirth();
        String aliasesForename = session.get("generatedAliases") != null ? session.get("generatedAliases").toString() : DataGenerator.generateRandomAliasesFirstName();
        String aliasessurname = session.get("generatedAliases") != null ? session.get("generatedAliases").toString() : DataGenerator.generateRandomAliasesLastName();

        return String.format(
        "{\n" +
        "    \"account\": {\n" +
        "            \"account_notes\": [\n" +
        "             {\n" +
        "                \"account_note_serial\": 3,\n" +
        "                \"account_note_text\": \"%s\",\n" +
        "                \"note_type\": \"AC\"\n" +
        "              },\n" +
        "              {\n" +
        "                \"account_note_serial\": 2,\n" +
        "                \"account_note_text\": \"%s\",\n" +
        "                \"note_type\": \"AA\"\n" +
        "              }\n" +
        "            ],\n" +
        "        \"account_sentence_date\": \"2026-01-14\",\n" + 
        "        \"account_type\": \"Fine\",\n" +
        "        \"collection_order_date\": null,\n" +
        "        \"collection_order_made\": null,\n" +
        "        \"collection_order_made_today\": null,\n" +
        "        \"defendant\": {\n" +
        "            \"address_line_1\": \"%s\",\n" +
        "            \"address_line_2\": \"%s\",\n" +
        "            \"address_line_3\": null,\n" +
        "            \"address_line_4\": null,\n" +
        "            \"address_line_5\": null,\n" +
        "            \"company_flag\": false,\n" +
        "            \"company_name\": null,\n" +
        "            \"cro_number\": null,\n" +
        "            \"custody_status\": null,\n" +
        "            \"debtor_detail\": null,\n" +
        "            \"dob\": \"%s\",\n" +
        "            \"driving_licence_number\": null,\n" +
        "            \"email_address_1\": \"%s\",\n" +
        "            \"email_address_2\": null,\n" +  
        "            \"ethnicity_observed\": null,\n" +
        "            \"ethnicity_self_defined\": null,\n" +
        "            \"forenames\": \"%s\",\n" +
        "            \"gender\": null,\n" +
        "            \"interpreter_lang\": null,\n" +
        "            \"national_insurance_number\": null,\n" +
        "            \"nationality_1\": null,\n" +
        "            \"nationality_2\": null,\n" + 
        "            \"occupation\": null,\n" +
        "            \"parent_guardian\": {\n" +
        "               \"address_line_1\": \"%s\",\n" +
        "               \"address_line_2\": \"%s\",\n" +
        "               \"address_line_3\": null,\n" +
        "               \"address_line_4\": null,\n" +
        "               \"address_line_5\": null,\n" +
        "               \"company_flag\": false,\n" +
        "               \"company_name\": null,\n" +
        "               \"debtor_detail\": {\n" +
        "                \"aliases\": [\n" +
        "                   {\n" +
        "                       \"alias_company_name\": null,\n" +
        "                       \"alias_forenames\": \"%s\",\n" +
        "                       \"alias_surname\": \"%s\"\n" +
        "                   }\n" +
        "                ],\n" +
        "                   \"document_language\": null,\n" +
        "                   \"employee_reference\": \"%s\",\n" +
        "                   \"employer_address_line_1\": \"%s\",\n" +
        "                   \"employer_address_line_2\": null,\n" +
        "                   \"employer_address_line_3\": null,\n" +
        "                   \"employer_address_line_4\": null,\n" +
        "                   \"employer_address_line_5\": null,\n" +
        "                   \"employer_company_name\": \"%s\",\n" +
        "                   \"employer_email_address\": null,\n" +
        "                   \"employer_post_code\": null,\n" +
        "                   \"employer_telephone_number\": null,\n" +
        "                   \"hearing_language\": null,\n" +
        "                   \"vehicle_make\": \"%s\",\n" +
        "                   \"vehicle_registration_mark\": \"%s\"\n" +
        "               },\n" +
        "               \"dob\": \"%s\",\n" +
        "               \"email_address_1\": \"%s\",\n" +
        "               \"email_address_2\": null,\n" +  
        "               \"forenames\": \"%s\",\n" +
        "               \"national_insurance_number\": null,\n" +
        "               \"post_code\": null,\n" +
        "               \"surname\": \"%s\",\n" +
        "               \"telephone_number_business\": null,\n" +
        "               \"telephone_number_home\": null,\n" +
        "               \"telephone_number_mobile\": null\n" +
        "            },\n" +
        "            \"pnc_id\": null,\n" +
        "            \"post_code\": null,\n" +
        "            \"prison_number\": null,\n" +
        "            \"surname\": \"%s\",\n" +
        "            \"telephone_number_business\": null,\n" +
        "            \"telephone_number_home\": null,\n" +
        "            \"telephone_number_mobile\": null,\n" +
        "            \"title\": \"Mr\"\n" +
        "        },\n" +
        "        \"defendant_type\": \"pgToPay\",\n" +
        "        \"enforcement_court_id\": %s,\n" +
        "        \"fp_ticket_detail\": null,\n" +
        "        \"offences\": [\n" +
        "            {\n" +
        "                \"date_of_sentence\": \"2026-01-14\",\n" +
        "                \"imposing_court_id\": null,\n" +
        "                \"impositions\": [\n" +
        "                    {\n" +
        "                        \"amount_imposed\": 500,\n" +
        "                        \"amount_paid\": 200,\n" +
        "                        \"major_creditor_id\": null,\n" +
        "                        \"minor_creditor\": null,\n" +
        "                        \"result_id\": \"FVS\"\n" +
        "                    }\n" +
        "                ],\n" +
        "                \"offence_id\": 294885\n" +
        "            }\n" +
        "        ],\n" +
        "        \"originator_id\": %s,\n" +
        "        \"originator_name\": \"%s\",\n" +
        "        \"originator_type\": \"NEW\",\n" +
        "        \"payment_card_request\": null,\n" +
        "        \"payment_terms\": {\n" +
        "            \"default_days_in_jail\": null,\n" +
        "            \"effective_date\": \"2026-01-14\",\n" +
        "            \"enforcements\": [\n" +
        "                {\n" +
        "                    \"enforcement_result_responses\": null,\n" +
        "                    \"result_id\": \"COLLO\"\n" +
        "                }\n" +
        "            ],\n" +             
        "            \"instalment_amount\": null,\n" +
        "            \"instalment_period\": null,\n" +
        "            \"lump_sum_amount\": null,\n" +
        "            \"payment_terms_type_code\": \"B\"\n" +
        "        },\n" +
        "        \"prosecutor_case_reference\": \"%s\",\n" +
        "        \"suspended_committal_date\": null\n" +
        "    },\n" +    
        "    \"account_snapshot\": null,\n" +
        "    \"account_status\": \"Submitted\",\n" +
        "    \"account_status_date\": null,\n" +
        "    \"account_status_message\": null,\n" +
        "    \"account_type\": \"Fine\",\n" +
        "    \"business_unit_id\": %s,\n" +
        "    \"created_at\": null,\n" +
        "    \"draft_account_id\": null,\n" +
        "    \"submitted_by\": \"%s\",\n" +
        "    \"submitted_by_name\": \"%s\",\n" +  
        "    \"version\": \"0\"\n" +
        "}",
        accountNoteText, accountNoteText, 
		addressLine1, addressLine2, youthDob, email1, forename,		
        pgAddressLine1, pgAddressLine2, aliasesForename, aliasessurname, employeeRef, employerAddressLine1, 
        employerCompanyName, vehicleMake, vehicleReg, adultDob,
		pgEmail1, pgForename, pgSurname, surname,
		courtId, LocalJusticeAreaId, LocalJusticeAreaName, prosecutorCaseRef, 
        businessUnitId, businessUnitUserIds, userName);
    }

    public static String BuildDraftAccountYouthRequestBody(Session session) {

        String userName = session.get("getUserName") != null ? session.get("getUserName").toString() : "";
        String businessUnitId = session.get("selectedBusinessUnitId") != null ? session.get("selectedBusinessUnitId").toString() : "";
        String businessUnitUserIds = session.get("selectedBusinessUnitUserId") != null ? session.get("selectedBusinessUnitUserId").toString() : ""; 
        String courtId = session.get("getCourtId") != null ? session.get("getCourtId").toString() : ""; 
        String prosecutorId = session.get("selectedProsecutorId") != null ? session.get("selectedProsecutorId").toString() : ""; 
        String prosecutorName = session.get("selectedProsecutorName") != null ? session.get("selectedProsecutorName").toString() : ""; 
        String LocalJusticeAreaName = session.get("selectedLocalJusticeAreaName") != null ? session.get("selectedLocalJusticeAreaName").toString() : ""; 
        String LocalJusticeAreaId = session.get("selectedLocalJusticeAreaId") != null ? session.get("selectedLocalJusticeAreaId").toString() : ""; 


        // Retrieve reused data from session (generated in BuildDraftAccountRequestBody)
        String forename = session.get("generatedForename") != null ? session.get("generatedForename").toString() : DataGenerator.generateRandomFirstName();
        String surname = session.get("generatedSurname") != null ? session.get("generatedSurname").toString() : DataGenerator.generateRandomLastName();
        String vehicleReg = session.get("generatedVehicleReg") != null ? session.get("generatedVehicleReg").toString() : DataGenerator.generateRandomVehicleRegistration();
        String email1 = session.get("generatedEmail1") != null ? session.get("generatedEmail1").toString() : (forename.toLowerCase() + "." + surname.toLowerCase() + "@example.com");
        String employerCompanyName = session.get("generatedEmployerCompanyName") != null ? session.get("generatedEmployerCompanyName").toString() : DataGenerator.generateRandomEmployerName();
        String employeeRef = session.get("generatedEmployeeRef") != null ? session.get("generatedEmployeeRef").toString() : DataGenerator.generateRandomEmployeeReference();
        String addressLine1 = session.get("generatedAddressLine1") != null ? session.get("generatedAddressLine1").toString() : DataGenerator.generateRandomAddress();
        String addressLine2 = session.get("generatedAddressLine2") != null ? session.get("generatedAddressLine2").toString() : DataGenerator.generateRandomCity();
        String vehicleMake = session.get("generatedVehicleMake") != null ? session.get("generatedVehicleMake").toString() : DataGenerator.generateRandomVehicleMake();
        String prosecutorCaseRef = session.get("generatedProsecutorCaseRef") != null ? session.get("generatedProsecutorCaseRef").toString() : ("CASE" + DataGenerator.generateRandomNumber(100000, 999999));
        String employerAddressLine1 = session.get("generatedEmployerAddressLine1") != null ? session.get("generatedEmployerAddressLine1").toString() : DataGenerator.generateRandomAddress();
        String accountNoteText = "Account review for " + forename + " " + surname;
        String youthDob = DataGenerator.generateRandomYouthDateOfBirth();
        String aliasesForename = session.get("generatedAliases") != null ? session.get("generatedAliases").toString() : DataGenerator.generateRandomAliasesFirstName();
        String aliasessurname = session.get("generatedAliases") != null ? session.get("generatedAliases").toString() : DataGenerator.generateRandomAliasesLastName();

        return String.format(
        "{\n" +
        "    \"account\": {\n" +
        "            \"account_notes\": [\n" +
        "             {\n" +
        "                \"account_note_serial\": 3,\n" +
        "                \"account_note_text\": \"%s\",\n" +
        "                \"note_type\": \"AC\"\n" +
        "              },\n" +
        "              {\n" +
        "                \"account_note_serial\": 2,\n" +
        "                \"account_note_text\": \"%s\",\n" +
        "                \"note_type\": \"AA\"\n" +
        "              }\n" +
        "            ],\n" +
        "        \"account_sentence_date\": \"2026-01-14\",\n" + 
        "        \"account_type\": \"Fine\",\n" +
        "        \"collection_order_date\": null,\n" +
        "        \"collection_order_made\": null,\n" +
        "        \"collection_order_made_today\": null,\n" +
        "        \"defendant\": {\n" +
        "            \"address_line_1\": \"%s\",\n" +
        "            \"address_line_2\": \"%s\",\n" +
        "            \"address_line_3\": null,\n" +
        "            \"address_line_4\": null,\n" +
        "            \"address_line_5\": null,\n" +
        "            \"company_flag\": false,\n" +
        "            \"company_name\": null,\n" +
        "            \"cro_number\": null,\n" +
        "            \"custody_status\": null,\n" +
        "            \"debtor_detail\": {\n" +
        "                \"aliases\": [\n" +
        "                   {\n" +
        "                       \"alias_company_name\": null,\n" +
        "                       \"alias_forenames\": \"%s\",\n" +
        "                       \"alias_surname\": \"%s\"\n" +
        "                   }\n" +
        "                ],\n" +
        "                 \"document_language\": null,\n" +
        "                 \"employee_reference\": \"%s\",\n" +
        "                 \"employer_address_line_1\": \"%s\",\n" +
        "                 \"employer_address_line_2\": null,\n" +
        "                 \"employer_address_line_3\": null,\n" +
        "                 \"employer_address_line_4\": null,\n" +
        "                 \"employer_address_line_5\": null,\n" +
        "                 \"employer_company_name\": \"%s\",\n" +
        "                 \"employer_email_address\": null,\n" +
        "                 \"employer_post_code\": null,\n" +
        "                 \"employer_telephone_number\": null,\n" +
        "                 \"hearing_language\": null,\n" +
        "                 \"vehicle_make\": \"%s\",\n" +
        "                 \"vehicle_registration_mark\": \"%s\"\n" +
        "            },\n" +
        "            \"dob\": \"%s\",\n" +
        "            \"driving_licence_number\": null,\n" +
        "            \"email_address_1\": \"%s\",\n" +
        "            \"email_address_2\": null,\n" +  
        "            \"ethnicity_observed\": null,\n" +
        "            \"ethnicity_self_defined\": null,\n" +
        "            \"forenames\": \"%s\",\n" +
        "            \"gender\": null,\n" +
        "            \"interpreter_lang\": null,\n" +
        "            \"national_insurance_number\": null,\n" +
        "            \"nationality_1\": null,\n" +
        "            \"nationality_2\": null,\n" + 
        "            \"occupation\": null,\n" +
        "            \"parent_guardian\": null,\n" +                        
        "            \"pnc_id\": null,\n" +
        "            \"post_code\": null,\n" +
        "            \"prison_number\": null,\n" +
        "            \"surname\": \"%s\",\n" +
        "            \"telephone_number_business\": null,\n" +
        "            \"telephone_number_home\": null,\n" +
        "            \"telephone_number_mobile\": null,\n" +
        "            \"title\": \"Mr\"\n" +
        "        },\n" +
        "        \"defendant_type\": \"adultOrYouthOnly\",\n" +
        "        \"enforcement_court_id\": %s,\n" +
        "        \"fp_ticket_detail\": null,\n" +
        "        \"offences\": [\n" +
        "            {\n" +
        "                \"date_of_sentence\": \"2026-01-14\",\n" +
        "                \"imposing_court_id\": null,\n" +
        "                \"impositions\": [\n" +
        "                    {\n" +
        "                        \"amount_imposed\": 500,\n" +
        "                        \"amount_paid\": 200,\n" +
        "                        \"major_creditor_id\": null,\n" +
        "                        \"minor_creditor\": null,\n" +
        "                        \"result_id\": \"FVS\"\n" +
        "                    }\n" +
        "                ],\n" +
        "                \"offence_id\": 294885\n" +
        "            }\n" +
        "        ],\n" +
        "        \"originator_id\": %s,\n" +
        "        \"originator_name\": \"%s\",\n" +
        "        \"originator_type\": \"NEW\",\n" +
        "        \"payment_card_request\": null,\n" +
        "        \"payment_terms\": {\n" +
        "            \"default_days_in_jail\": null,\n" +
        "            \"effective_date\": \"2026-01-14\",\n" +
        "            \"enforcements\": [\n" +
        "                {\n" +
        "                    \"enforcement_result_responses\": null,\n" +
        "                    \"result_id\": \"COLLO\"\n" +
        "                }\n" +
        "            ],\n" +             
        "            \"instalment_amount\": null,\n" +
        "            \"instalment_period\": null,\n" +
        "            \"lump_sum_amount\": null,\n" +
        "            \"payment_terms_type_code\": \"B\"\n" +
        "        },\n" +
        "        \"prosecutor_case_reference\": \"%s\",\n" +
        "        \"suspended_committal_date\": null\n" +
        "    },\n" +    
        "    \"account_snapshot\": null,\n" +
        "    \"account_status\": \"Submitted\",\n" +
        "    \"account_status_date\": null,\n" +
        "    \"account_status_message\": null,\n" +
        "    \"account_type\": \"Fine\",\n" +
        "    \"business_unit_id\": %s,\n" +
        "    \"created_at\": null,\n" +
        "    \"draft_account_id\": null,\n" +
        "    \"submitted_by\": \"%s\",\n" +
        "    \"submitted_by_name\": \"%s\",\n" +  
        "    \"version\": \"0\"\n" +
        "}",
        accountNoteText, accountNoteText, 
		addressLine1, addressLine2,  aliasesForename, aliasessurname, employeeRef, employerAddressLine1, employerCompanyName, 
        vehicleMake, vehicleReg, youthDob, email1, forename, surname, courtId, LocalJusticeAreaId, LocalJusticeAreaName,
        prosecutorCaseRef, businessUnitId, businessUnitUserIds, userName); 
    }
    
public static String BuildDraftAccountMinorCreditorRequestBody(Session session) {

        String userName = session.get("getUserName") != null ? session.get("getUserName").toString() : "";
        String businessUnitId = session.get("selectedBusinessUnitId") != null ? session.get("selectedBusinessUnitId").toString() : "";
        String businessUnitUserIds = session.get("selectedBusinessUnitUserId") != null ? session.get("selectedBusinessUnitUserId").toString() : ""; 
        String courtId = session.get("getCourtId") != null ? session.get("getCourtId").toString() : ""; 
        String prosecutorId = session.get("selectedProsecutorId") != null ? session.get("selectedProsecutorId").toString() : ""; 
        String prosecutorName = session.get("selectedProsecutorName") != null ? session.get("selectedProsecutorName").toString() : ""; 
        String LocalJusticeAreaName = session.get("selectedLocalJusticeAreaName") != null ? session.get("selectedLocalJusticeAreaName").toString() : ""; 
        String LocalJusticeAreaId = session.get("selectedLocalJusticeAreaId") != null ? session.get("selectedLocalJusticeAreaId").toString() : ""; 


        // Retrieve reused data from session (generated in BuildDraftAccountRequestBody)
        String forename = session.get("generatedForename") != null ? session.get("generatedForename").toString() : DataGenerator.generateRandomFirstName();
        String surname = session.get("generatedSurname") != null ? session.get("generatedSurname").toString() : DataGenerator.generateRandomLastName();
        String vehicleReg = session.get("generatedVehicleReg") != null ? session.get("generatedVehicleReg").toString() : DataGenerator.generateRandomVehicleRegistration();
        String email1 = session.get("generatedEmail1") != null ? session.get("generatedEmail1").toString() : (forename.toLowerCase() + "." + surname.toLowerCase() + "@example.com");
        String employerCompanyName = session.get("generatedEmployerCompanyName") != null ? session.get("generatedEmployerCompanyName").toString() : DataGenerator.generateRandomEmployerName();
        String employeeRef = session.get("generatedEmployeeRef") != null ? session.get("generatedEmployeeRef").toString() : DataGenerator.generateRandomEmployeeReference();
        String addressLine1 = session.get("generatedAddressLine1") != null ? session.get("generatedAddressLine1").toString() : DataGenerator.generateRandomAddress();
        String addressLine2 = session.get("generatedAddressLine2") != null ? session.get("generatedAddressLine2").toString() : DataGenerator.generateRandomCity();
        String vehicleMake = session.get("generatedVehicleMake") != null ? session.get("generatedVehicleMake").toString() : DataGenerator.generateRandomVehicleMake();
        String prosecutorCaseRef = session.get("generatedProsecutorCaseRef") != null ? session.get("generatedProsecutorCaseRef").toString() : ("CASE" + DataGenerator.generateRandomNumber(100000, 999999));
        String employerAddressLine1 = session.get("generatedEmployerAddressLine1") != null ? session.get("generatedEmployerAddressLine1").toString() : DataGenerator.generateRandomAddress();
        String employerAddressLine2 = session.get("generatedEmployerAddressLine2") != null ? session.get("generatedEmployerAddressLine2").toString() : DataGenerator.generateRandomCity();
        String accountNoteText = "Account review for " + forename + " " + surname;
        String minorCreditorAddressLine1 = session.get("generatedMinorCreditorAddressLine1") != null ? session.get("generatedMinorCreditorAddressLine1").toString() : DataGenerator.generateRandomAddress();
        String minorForename = session.get("generatedMinorForename") != null ? session.get("generatedMinorForename").toString() : DataGenerator.generateRandomFirstName();
        String minorSurname = session.get("generatedMinorSurname") != null ? session.get("generatedMinorSurname").toString() : DataGenerator.generateRandomLastName();
        String aliasesForename = session.get("generatedAliases") != null ? session.get("generatedAliases").toString() : DataGenerator.generateRandomAliasesFirstName();
        String aliasessurname = session.get("generatedAliases") != null ? session.get("generatedAliases").toString() : DataGenerator.generateRandomAliasesLastName();

        return String.format(
        "{\n" +
        "    \"account\": {\n" +
        "            \"account_notes\": [\n" +
        "             {\n" +
        "                \"account_note_serial\": 3,\n" +
        "                \"account_note_text\": \"%s\",\n" +
        "                \"note_type\": \"AC\"\n" +
        "              },\n" +
        "              {\n" +
        "                \"account_note_serial\": 2,\n" +
        "                \"account_note_text\": \"%s\",\n" +
        "                \"note_type\": \"AA\"\n" +
        "              }\n" +
        "            ],\n" +
        "        \"account_sentence_date\": \"2026-01-14\",\n" + 
        "        \"account_type\": \"Fine\",\n" +
        "        \"collection_order_date\": null,\n" +
        "        \"collection_order_made\": null,\n" +
        "        \"collection_order_made_today\": null,\n" +
        "        \"defendant\": {\n" +
        "            \"address_line_1\": \"%s\",\n" +
        "            \"address_line_2\": \"%s\",\n" +
        "            \"address_line_3\": null,\n" +
        "            \"address_line_4\": null,\n" +
        "            \"address_line_5\": null,\n" +
        "            \"company_flag\": false,\n" +
        "            \"company_name\": null,\n" +
        "            \"cro_number\": null,\n" +
        "            \"custody_status\": null,\n" +
        "            \"debtor_detail\": {\n" +
        "                \"aliases\": [\n" +
        "                   {\n" +
        "                       \"alias_company_name\": null,\n" +
        "                       \"alias_forenames\": \"%s\",\n" +
        "                       \"alias_surname\": \"%s\"\n" +
        "                   }\n" +
        "                ],\n" +        
        "                \"document_language\": null,\n" +
        "                \"employee_reference\": \"%s\",\n" +
        "                \"employer_address_line_1\": \"%s\",\n" +
        "                \"employer_address_line_2\": \"%s\",\n" +
        "                \"employer_address_line_3\": null,\n" +
        "                \"employer_address_line_4\": null,\n" +
        "                \"employer_address_line_5\": null,\n" +
        "                \"employer_company_name\": \"%s\",\n" +
        "                \"employer_email_address\": null,\n" +
        "                \"employer_post_code\": null,\n" +
        "                \"employer_telephone_number\": null,\n" +
        "                \"hearing_language\": null,\n" +
        "                \"vehicle_make\": \"%s\",\n" +
        "                \"vehicle_registration_mark\": \"%s\"\n" +
        "            },\n" +
        "            \"dob\": null,\n" +
        "            \"driving_licence_number\": null,\n" +
        "            \"email_address_1\": \"%s\",\n" +
        "            \"email_address_2\": null,\n" +  
        "            \"ethnicity_observed\": null,\n" +
        "            \"ethnicity_self_defined\": null,\n" +
        "            \"forenames\": \"%s\",\n" +
        "            \"gender\": null,\n" +
        "            \"interpreter_lang\": null,\n" +
        "            \"national_insurance_number\": null,\n" +
        "            \"nationality_1\": null,\n" +
        "            \"nationality_2\": null,\n" + 
        "            \"occupation\": null,\n" +
        "            \"parent_guardian\": null,\n" +
        "            \"pnc_id\": null,\n" +
        "            \"post_code\": null,\n" +
        "            \"prison_number\": null,\n" +
        "            \"surname\": \"%s\",\n" +
        "            \"telephone_number_business\": null,\n" +
        "            \"telephone_number_home\": null,\n" +
        "            \"telephone_number_mobile\": null,\n" +
        "            \"title\": \"Mr\"\n" +
        "        },\n" +
        "        \"defendant_type\": \"adultOrYouthOnly\",\n" +
        "        \"enforcement_court_id\": %s,\n" +
        "        \"fp_ticket_detail\": null,\n" +
        "        \"offences\": [\n" +
        "            {\n" +
        "                \"date_of_sentence\": \"2026-01-14\",\n" +
        "                \"imposing_court_id\": null,\n" +
        "                \"impositions\": [\n" +
        "                    {\n" +
        "                        \"amount_imposed\": 500,\n" +
        "                        \"amount_paid\": 200,\n" +
        "                        \"major_creditor_id\": null,\n" +
        "                        \"minor_creditor\": {\n" +
                    "                \"address_line_1\": \"%s\",\n" +
                    "                \"address_line_2\": null,\n" +
                    "                \"address_line_3\": null,\n" +
                    "                \"bank_account_name\": null,\n" +
                    "                \"bank_account_number\": null,\n" +
                    "                \"bank_account_ref\": null,\n" +
                    "                \"bank_account_type\": \"1\",\n" +
                    "                \"bank_sort_code\": null,\n" +
                    "                \"company_flag\": false,\n" +
                    "                \"company_name\": null,\n" +
                    "                \"dob\": null,\n" +
                    "                \"email_address\": null,\n" +
                    "                \"forenames\": \"%s\",\n" +
                    "                \"pay_by_bacs\": false,\n" +
                    "                \"payout_hold\": false,\n" +
                    "                \"post_code\": null,\n" +
                    "                \"surname\": \"%s\",\n" +
                    "                \"telephone\": null,\n" +
                    "                \"title\": \"Mr\"\n" +
                    "            },\n" +
        "                        \"result_id\": \"FCOMP\"\n" +
        "                    }\n" +
        "                ],\n" +
        "                \"offence_id\": 294885\n" +
        "            }\n" +
        "        ],\n" +
        "        \"originator_id\": %s,\n" +
        "        \"originator_name\": \"%s\",\n" +
        "        \"originator_type\": \"NEW\",\n" +
        "        \"payment_card_request\": null,\n" +
        "        \"payment_terms\": {\n" +
        "            \"default_days_in_jail\": null,\n" +
        "            \"effective_date\": \"2026-01-14\",\n" +
        "            \"enforcements\": null,\n" +
        "            \"instalment_amount\": null,\n" +
        "            \"instalment_period\": null,\n" +
        "            \"lump_sum_amount\": null,\n" +
        "            \"payment_terms_type_code\": \"B\"\n" +
        "        },\n" +
        "        \"prosecutor_case_reference\": \"%s\",\n" +
        "        \"suspended_committal_date\": null\n" +
        "    },\n" +    
        "    \"account_snapshot\": null,\n" +
        "    \"account_status\": \"Submitted\",\n" +
        "    \"account_status_date\": null,\n" +
        "    \"account_status_message\": null,\n" +
        "    \"account_type\": \"Fine\",\n" +
        "    \"business_unit_id\": %s,\n" +
        "    \"created_at\": null,\n" +
        "    \"draft_account_id\": null,\n" +
        "    \"submitted_by\": \"%s\",\n" +
        "    \"submitted_by_name\": \"%s\",\n" +       
        "    \"version\": \"0\"\n" +
        "}",
        accountNoteText, accountNoteText, 
        addressLine1, addressLine2, aliasesForename, aliasessurname, employeeRef, employerAddressLine1, 
        employerAddressLine2, employerCompanyName, vehicleMake, vehicleReg, 
        email1, forename, surname,        
        courtId, minorCreditorAddressLine1, minorForename, minorSurname, LocalJusticeAreaId, LocalJusticeAreaName, prosecutorCaseRef, 
        businessUnitId, businessUnitUserIds, userName);
    }

    public static String BuildDraftAccountConditionalCautionRequestBody(Session session) {

        String userName = session.get("getUserName") != null ? session.get("getUserName").toString() : "";
        String businessUnitId = session.get("selectedBusinessUnitId") != null ? session.get("selectedBusinessUnitId").toString() : "";
        String businessUnitUserIds = session.get("selectedBusinessUnitUserId") != null ? session.get("selectedBusinessUnitUserId").toString() : ""; 
        String courtId = session.get("getCourtId") != null ? session.get("getCourtId").toString() : ""; 
        String prosecutorId = session.get("selectedProsecutorId") != null ? session.get("selectedProsecutorId").toString() : ""; 
        String prosecutorName = session.get("selectedProsecutorName") != null ? session.get("selectedProsecutorName").toString() : ""; 
      
        
        
        // Retrieve reused data from session (generated in BuildDraftAccountRequestBody)
        String forename = session.get("generatedForename") != null ? session.get("generatedForename").toString() : DataGenerator.generateRandomFirstName();
        String surname = session.get("generatedSurname") != null ? session.get("generatedSurname").toString() : DataGenerator.generateRandomLastName();
        String vehicleReg = session.get("generatedVehicleReg") != null ? session.get("generatedVehicleReg").toString() : DataGenerator.generateRandomVehicleRegistration();
        String email1 = session.get("generatedEmail1") != null ? session.get("generatedEmail1").toString() : (forename.toLowerCase() + "." + surname.toLowerCase() + "@example.com");
        String employerCompanyName = session.get("generatedEmployerCompanyName") != null ? session.get("generatedEmployerCompanyName").toString() : DataGenerator.generateRandomEmployerName();
        String employeeRef = session.get("generatedEmployeeRef") != null ? session.get("generatedEmployeeRef").toString() : DataGenerator.generateRandomEmployeeReference();
        String addressLine1 = session.get("generatedAddressLine1") != null ? session.get("generatedAddressLine1").toString() : DataGenerator.generateRandomAddress();
        String vehicleMake = session.get("generatedVehicleMake") != null ? session.get("generatedVehicleMake").toString() : DataGenerator.generateRandomVehicleMake();
        String prosecutorCaseRef = session.get("generatedProsecutorCaseRef") != null ? session.get("generatedProsecutorCaseRef").toString() : ("CASE" + DataGenerator.generateRandomNumber(100000, 999999));
        String employerAddressLine1 = session.get("generatedEmployerAddressLine1") != null ? session.get("generatedEmployerAddressLine1").toString() : DataGenerator.generateRandomAddress();
        String accountNoteText = "Account review for " + forename + " " + surname;
        String aliasesForename = session.get("generatedAliases") != null ? session.get("generatedAliases").toString() : DataGenerator.generateRandomAliasesFirstName();
        String aliasessurname = session.get("generatedAliases") != null ? session.get("generatedAliases").toString() : DataGenerator.generateRandomAliasesLastName();

    


        return String.format(
        "{\n" +
        "    \"account\": {\n" +
        "        \"account_notes\": [\n" +
        "            {\n" +
        "                \"account_note_serial\": 3,\n" +
        "                \"account_note_text\": \"%s\",\n" +
        "                \"note_type\": \"AC\"\n" +
        "            },\n" +
        "            {\n" +
        "                \"account_note_serial\": 2,\n" +
        "                \"account_note_text\": \"%s\",\n" +
        "                \"note_type\": \"AA\"\n" +
        "            }\n" +
        "        ],\n" +
        "        \"account_sentence_date\": \"2026-01-14\",\n" +
        "        \"account_type\": \"Conditional Caution\",\n" +
        "        \"collection_order_date\": null,\n" +
        "        \"collection_order_made\": null,\n" +
        "        \"collection_order_made_today\": null,\n" +
        "        \"defendant\": {\n" +
        "            \"address_line_1\": \"%s\",\n" +
        "            \"address_line_2\": null,\n" +
        "            \"address_line_3\": null,\n" +
        "            \"address_line_4\": null,\n" +
        "            \"address_line_5\": null,\n" +
        "            \"company_flag\": false,\n" +
        "            \"company_name\": null,\n" +
        "            \"cro_number\": null,\n" +
        "            \"custody_status\": null,\n" +
        "            \"debtor_detail\": {\n" +
        "                \"aliases\": [\n" +
        "                   {\n" +
        "                       \"alias_company_name\": null,\n" +
        "                       \"alias_forenames\": \"%s\",\n" +
        "                       \"alias_surname\": \"%s\"\n" +
        "                   }\n" +
        "                ],\n" +
        "                \"document_language\": null,\n" +
        "                \"employee_reference\": \"%s\",\n" +
        "                \"employer_address_line_1\": \"%s\",\n" +
        "                \"employer_address_line_2\": null,\n" +
        "                \"employer_address_line_3\": null,\n" +
        "                \"employer_address_line_4\": null,\n" +
        "                \"employer_address_line_5\": null,\n" +
        "                \"employer_company_name\": \"%s\",\n" +
        "                \"employer_email_address\": \"%s\",\n" +
        "                \"employer_post_code\": null,\n" +
        "                \"employer_telephone_number\": null,\n" +
        "                \"hearing_language\": null,\n" +
        "                \"vehicle_make\": \"%s\",\n" +
        "                \"vehicle_registration_mark\": \"%s\"\n" +
        "            },\n" +
        "            \"dob\": null,\n" +
        "            \"driving_licence_number\": null,\n" +
        "            \"email_address_1\": \"%s\",\n" +
        "            \"email_address_2\": null,\n" +
        "            \"ethnicity_observed\": null,\n" +
        "            \"ethnicity_self_defined\": null,\n" +
        "            \"forenames\": \"%s\",\n" +
        "            \"gender\": null,\n" +
        "            \"interpreter_lang\": null,\n" +
        "            \"national_insurance_number\": null,\n" +
        "            \"nationality_1\": null,\n" +
        "            \"nationality_2\": null,\n" +
        "            \"occupation\": null,\n" +
        "            \"parent_guardian\": null,\n" +
        "            \"pnc_id\": null,\n" +
        "            \"post_code\": null,\n" +
        "            \"prison_number\": null,\n" +
        "            \"surname\": \"%s\",\n" +
        "            \"telephone_number_business\": null,\n" +
        "            \"telephone_number_home\": null,\n" +
        "            \"telephone_number_mobile\": null,\n" +
        "            \"title\": \"Mr\"\n" +
        "        },\n" +
        "        \"defendant_type\": \"adultOrYouthOnly\",\n" +
        "        \"enforcement_court_id\": %s,\n" +
        "        \"fp_ticket_detail\": null,\n" +
        "        \"offences\": [\n" +
        "            {\n" +
        "                \"date_of_sentence\": \"2026-01-14\",\n" +
        "                \"imposing_court_id\": null,\n" +
        "                \"impositions\": [\n" +
        "                    {\n" +
        "                        \"amount_imposed\": 500,\n" +
        "                        \"amount_paid\": 100,\n" +
        "                        \"major_creditor_id\": null,\n" +
        "                        \"minor_creditor\": null,\n" +
        "                        \"result_id\": \"FVS\"\n" +
        "                    }\n" +
        "                ],\n" +
        "                \"offence_id\": 294885\n" +
        "            }\n" +
        "        ],\n" +
        "        \"originator_id\": %s,\n" +
        "        \"originator_name\": \"%s\",\n" +
        "        \"originator_type\": \"NEW\",\n" +
        "        \"payment_card_request\": null,\n" +
        "        \"payment_terms\": {\n" +
        "            \"default_days_in_jail\": null,\n" +
        "            \"effective_date\": \"2026-01-31\",\n" +
        "            \"enforcements\": null,\n" +
        "            \"instalment_amount\": null,\n" +
        "            \"instalment_period\": null,\n" +
        "            \"lump_sum_amount\": null,\n" +
        "            \"payment_terms_type_code\": \"B\"\n" +
        "        },\n" +
        "        \"prosecutor_case_reference\": \"%s\",\n" +
        "        \"suspended_committal_date\": null\n" +
        "    },\n" +
        "    \"account_snapshot\": null,\n" +
        "    \"account_status\": \"Submitted\",\n" +
        "    \"account_status_date\": null,\n" +
        "    \"account_status_message\": null,\n" +
        "    \"account_type\": \"Conditional Caution\",\n" +
        "    \"business_unit_id\": %s,\n" +
        "    \"created_at\": null,\n" +
        "    \"draft_account_id\": null,\n" +
        "    \"submitted_by\": \"%s\",\n" +
        "    \"submitted_by_name\": \"%s\",\n" +
        "    \"version\": \"0\"\n" +
        "}",
        accountNoteText, accountNoteText, addressLine1, 
        aliasesForename, aliasessurname, employeeRef, employerAddressLine1, employerCompanyName, 
        email1, vehicleMake, vehicleReg, email1, forename,
        surname, courtId, prosecutorId, prosecutorName, prosecutorCaseRef, businessUnitId, businessUnitUserIds, userName);
    }

   public static String BuildApproveAccountRequestBody(Session session) {

        // Gatling username
        String userName = session.get("Username") != null
            ? session.get("Username").toString()
            : "";

        // Business unit ID
        String businessUnitId = session.get("selectedBusinessUnitId") != null
            ? session.get("selectedBusinessUnitId").toString()
            : "65";

        // Extracted from draft summaries
        String validatedByCode = session.get("submittedBy") != null
            ? session.get("submittedBy").toString()
            : "";

        String validatedByName = session.get("submittedByName") != null
            ? session.get("submittedByName").toString()
            : "";

        // Current date
        String statusDate = java.time.LocalDate.now().toString();

        return String.format(
            "{\n" +
            "  \"account_status\": \"Publishing Pending\",\n" +
            "  \"business_unit_id\": %s,\n" +
            "  \"reason_text\": null,\n" +
            // "  \"timeline_data\": [\n" +
            // "    {\n" +
            // "      \"reason_text\": null,\n" +
            // "      \"status\": \"Submitted\",\n" +
            // "      \"status_date\": \"2026-01-09\",\n" +
            // "      \"username\": \"%s\"\n" +
            // "    },\n" +
            // "    {\n" +
            // "      \"reason_text\": null,\n" +
            // "      \"status\": \"Publishing Pending\",\n" +
            // "      \"status_date\": \"%s\",\n" +
            // "      \"username\": \"%s\"\n" +
            // "    }\n" +
            // "  ],\n" +
            "  \"validated_by\": \"%s\",\n" +
            "  \"validated_by_name\": \"%s\",\n" +
            "  \"version\": \"\\\"0\\\"\"\n" +
            "}",
            businessUnitId, userName, statusDate, userName, validatedByCode, validatedByName
        );
    }

    public static String BuildRejectAccountRequestBody(Session session) {

        // Gatling username
        String userName = session.get("Username") != null
            ? session.get("Username").toString()
            : "";

        // Business unit ID
        String businessUnitId = session.get("selectedBusinessUnitId") != null
            ? session.get("selectedBusinessUnitId").toString()
            : "65";

        // Random rejection reason text
        String[] rejectionReasons = {
            "Incomplete documentation",
            "Invalid personal details",
            "Insufficient evidence",
            "Duplicate account detected",
            "Failed verification process",
            "Information does not match records",
            "Required documents missing",
            "Account data inconsistency",
            "Unable to verify identity",
            "Incorrect business unit assignment"
        };
        String reasonText = rejectionReasons[new java.util.Random().nextInt(rejectionReasons.length)];

        // Current date
        String statusDate = java.time.LocalDate.now().toString();

        return String.format(
            "{\n" +
            "  \"account_status\": \"Rejected\",\n" +
            "  \"business_unit_id\": %s,\n" +
            "  \"reason_text\": \"%s\",\n" +
            // "  \"timeline_data\": [\n" +
            // "    {\n" +
            // "      \"reason_text\": null,\n" +
            // "      \"status\": \"Submitted\",\n" +
            // "      \"status_date\": \"2026-01-09\",\n" +
            // "      \"username\": \"%s\"\n" +
            // "    },\n" +
            // "    {\n" +
            // "      \"reason_text\": \"%s\",\n" +
            // "      \"status\": \"Rejected\",\n" +
            // "      \"status_date\": \"%s\",\n" +
            // "      \"username\": \"%s\"\n" +
            // "    }\n" +
            // "  ],\n" +
            "  \"validated_by\": null,\n" +
            "  \"validated_by_name\": null,\n" +
            "  \"version\": \"\\\"0\\\"\"\n" +
            "}",
            businessUnitId, reasonText, userName, reasonText, statusDate, userName
        );
    }

        public static String buildDeletedAccountRequestBody(Session session) {

            String userName = session.get("Username") != null
                ? session.get("Username").toString()
                : "";

            String statusDeletedDate = java.time.LocalDate.now().toString();

            int businessUnitId = session.get("selectedBusinessUnitId") != null
                ? Integer.parseInt(session.get("selectedBusinessUnitId").toString())
                : 0;

            String submittedByName = session.getString("submittedByName").toString();

            String accountStatusDate = session.get("accountStatusDate") != null
                ? session.get("accountStatusDate").toString()
                : "";

            DataGenerator randomStringGenerator = new DataGenerator();
             String reasonText = randomStringGenerator.generateRandomString(10);

        return String.format(
            "{\n" +
            "  \"account_status\": \"Deleted\",\n" +
            "  \"business_unit_id\": %s,\n" +
            "  \"reason_text\": \"Perf_%s\",\n" +
            "  \"timeline_data\": [\n" +
            "    {\n" +
            "      \"reason_text\": null,\n" +
            "      \"status\": \"Submitted\",\n" +
            "      \"status_date\": \"%s\",\n" +
            "      \"username\": \"%s\"\n" +
            "    },\n" +
            "    {\n" +
            "      \"reason_text\": \"%s\",\n" +
            "      \"status\": \"Deleted\",\n" +
            "      \"status_date\": \"%s\",\n" +
            "      \"username\": \"%s\"\n" +
            "    }\n" +
            "  ],\n" +
            "  \"validated_by\": null,\n" +
            "  \"validated_by_name\": null,\n" +
            "  \"version\": \"\\\"0\\\"\"\n" +
            "}",
            businessUnitId, reasonText, accountStatusDate, submittedByName, reasonText, statusDeletedDate, userName
        );
    }

        public static String buildSearchAccountRequestBody(Session session) {

            String businessUnitIdsJson = session.get("getListBusinessUnitId") != null
                    ? session.get("getListBusinessUnitId").toString()
                    : "[]";

            String surname = session.getString("surname");

            return String.format(
                "{\n" +
                "  \"active_accounts_only\": true,\n" +
                "  \"business_unit_ids\": %s,\n" +  
                "  \"defendant\": {\n" +
                "    \"address_line_1\": null,\n" +
                "    \"birth_date\": null,\n" +
                "    \"exact_match_forenames\": false,\n" +
                "    \"exact_match_organisation_name\": null,\n" +
                "    \"exact_match_surname\": false,\n" +
                "    \"forenames\": \"\",\n" +
                "    \"include_aliases\": false,\n" +
                "    \"national_insurance_number\": null,\n" +
                "    \"organisation\": false,\n" +
                "    \"organisation_name\": null,\n" +
                "    \"postcode\": null,\n" +
                "    \"surname\": \"%s\"\n" +
                "  },\n" +
                "  \"reference_number\": null\n" +
                "}",
                businessUnitIdsJson,
                surname
            );
        }

         public static String buildSearchConsolidateAccountRequestBody(Session session) {

            String businessUnitIdsJson = session.get("getListBusinessUnitId") != null
                    ? session.get("getListBusinessUnitId").toString()
                    : "[]";

            String forenames = session.getString("forename");
            String surname = session.getString("surname");

            return String.format(
                "{\n" +
                "  \"active_accounts_only\": true,\n" +
                "  \"business_unit_ids\": %s,\n" +  
                "  \"defendant\": {\n" +
                "    \"address_line_1\": null,\n" +
                "    \"birth_date\": null,\n" +
                "    \"exact_match_forenames\": false,\n" +
                "    \"exact_match_organisation_name\": null,\n" +
                "    \"exact_match_surname\": false,\n" +
                "    \"forenames\": \"%s\",\n" +
                "    \"include_aliases\": false,\n" +
                "    \"national_insurance_number\": null,\n" +
                "    \"organisation\": false,\n" +
                "    \"organisation_name\": null,\n" +
                "    \"postcode\": null,\n" +
                "    \"surname\": \"%s\"\n" +
                "  },\n" +
                "  \"reference_number\": null\n" +
                "}",
                businessUnitIdsJson,
                forenames,
                surname
            );
        }
        public static String buildSearchCompanyAccountRequestBody(Session session) {

            String businessUnitIdsJson = session.get("getListBusinessUnitId") != null
                    ? session.get("getListBusinessUnitId").toString()
                    : "[]";

            String CompanyName = session.getString("companyName");

            return String.format(
                "{\n" +
                "  \"active_accounts_only\": true,\n" +
                "  \"business_unit_ids\": %s,\n" +  
                "  \"consolidation_search\": false,\n" +
                "  \"defendant\": {\n" +
                "    \"address_line_1\": null,\n" +
                "    \"birth_date\": null,\n" +
                "    \"exact_match_forenames\": null,\n" +
                "    \"exact_match_organisation_name\": false,\n" +
                "    \"exact_match_surname\": null,\n" +
                "    \"forenames\": null,\n" +
                "    \"include_aliases\": false,\n" +
                "    \"national_insurance_number\": null,\n" +
                "    \"organisation\": true,\n" +
                "    \"organisation_name\": \"%s\",\n" +                
                "    \"postcode\": null,\n" +
                "    \"surname\": null\n" +
                "  },\n" +
                "  \"reference_number\": null\n" +
                "}",
                businessUnitIdsJson,
                CompanyName                
            );
        }
        
    public static String buildOffencesSearchRequestPayload(Session session) {


            String offencesSearch = "airport";

            return String.format(
                "{\n" +
                "  \"active_date\": \"2026-07-02T15:06:33.873Z\",\n" +
                "  \"title\": \"%s\"\n" +
                "  \"max_results\": 100\n" +               
                "}",                
                offencesSearch
            );
        }
        
    }

