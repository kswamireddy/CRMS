package com.step_definition;

import java.io.IOException;
import com.driver_factory.Driver_Factory;
import com.pages.Crms_Data_Setups_pom;
import io.cucumber.java.en.*;

public class Crms_DataSetups_steps {
	Crms_Data_Setups_pom page = new Crms_Data_Setups_pom(Driver_Factory.getdriver());
	
//___________________________________________________ GEOGRAPHY SECTION ___________________________________________________
	
	@When("User can check the SDMS Section and click on SDMS section")
	public void user_can_check_the_sdms_section_and_click_on_sdms_section() {
		page.sdms();
	}

	@Then("User can check data setups section and click on Data Setups section")
	public void User_can_check_data_setups_section_and_click_on_Data_Setups_section() {
		page.datasetups();
	}

	@Then("User can check the side nav bar and click on side nav bar")
	public void User_can_check_the_side_nav_bar_and_click_on_side_nav_bar() {
		page.sidenav();
	}
	
	

	@Then("User can check Geography section and click on Geography section and check the title")
	public void User_can_check_Geography_section_and_click_on_Geography_section_and_check_the_title() {
		page.geograpgy();
	}

	@Then("User can check the add btn and click on add button in Geography section")
	public void User_can_check_the_add_btn_and_click_on_add_button_in_Geography_section() {
		page.add();
	}

	@Then("User can click on country field and select value from value help")
	public void User_can_click_on_country_field_and_select_value_from_value_help()
			throws IOException, InterruptedException {
		page.countryfield();
	}

	@Then("User can click on Region field and select value from value help")
	public void User_can_click_on_Region_field_and_select_value_from_value_help()
			throws InterruptedException, IOException {
		page.regionfield();
	}

	@Then("User enter text in city field")
	public void User_enter_text_in_city_field() throws IOException {
		page.city();
	}

	@And("User click on save button")
	public void User_click_on_save_button() throws InterruptedException {
		page.save();
		Thread.sleep(1000);
	}

	@Then("User can check the submitted record and click on submitted record")
	public void User_can_check_the_submitted_record_and_click_on_submitted_record()
			throws IOException, InterruptedException {
		page.submitedrecord();
	}

	@When("User can edit text in city field")
	public void User_can_edit_text_in_city_field() throws IOException {
		page.edit_city();
	}

	@Then("User can check updated Geography record")
	public void User_can_check_updated_Geography_record() throws IOException {
		page.updated_record();
	}
	
	@Then("User can check the Status is Active")
	public void user_can_check_the_status_is_active() throws IOException, InterruptedException {
		page.switch_status();
	}
//___________________________________________________ EMPLOYEE SECTION ___________________________________________________
	
	@And ("User can check Employee section and click on employee section")
	public void User_can_check_Employee_section_and_click_on_employee_section() {
		page.employee();
	}
	
	@And ("User can check the add btn and click on add button")
	public void User_can_check_the_add_btn_and_click_on_add_button() {
		page.Add();
	}
	
	@When ("User enter text in Employee code field")
	public void User_enter_text_in_Employee_code_field() throws IOException {
		page.employeecode();
	}
	
	@When ("User enter text in Employee name field")
	public void User_enter_text_in_Employee_name_field() throws IOException {
		page.employeename();
	}
	
	@When ("User enter text in Role field")
	public void User_enter_text_in_Role_field() throws IOException {
		page.role();
	}
	
	@Then ("User click on department field and select value from dropdown")
	public void User_click_on_department_field_and_select_value_from_dropdown() throws InterruptedException {
		page.department();
	}
	
	@When ("User enter text in mobile number field")
	public void User_enter_text_in_mobile_number_field() throws IOException {
		page.mobilenumber();
	}
	
	@When ("User enter text in email id field")
	public void User_enter_text_in_email_id_field() throws IOException {
		page.email_id();
	}
	
	@Then ("User can select start date from datepicker")
	public void User_can_select_start_date_from_datepicker() throws InterruptedException {
		page.startdate();
	}
	
	@Then ("User can select end date from datepicker")
	public void User_can_select_end_date_from_datepicker() throws InterruptedException {
		page.enddate();
	}
	
	@Then ("User can check submitted employee record is visible and click on record")
	public void User_can_check_submitted_employee_record_is_visible_and_click_on_record() throws IOException, InterruptedException {
		page.employee_sdmt_record();
	}
	
	@And ("User click on edit button and edit employee details")
	public void User_click_on_edit_button_and_edit_employee_details() throws IOException, InterruptedException {
		page.edit_employee_name();
		page.edit_employee_role();
		page.department();
		page.edit_mobile_number();
		page.edit_employee_email();
		page.startdate();
		page.enddate();
	}
	
	@Then("User can check the updated employee record")
	public void User_can_check_the_updated_employee_record() throws IOException {
		page.updated_employee();
	}
	
	@Then ("user can check the status in employee section")
	public void user_can_check_the_status_in_employee_section() throws IOException, InterruptedException {
		page.employee_switch();
	}
	
	//___________________________________________________ Service Category ___________________________________________________
	
	@Then ("User can check the Service Category section and click on Service Category Section")
	public void User_can_check_the_Service_Category_section_and_click_on_Service_Category_Section() {
		page.service_category();
	}
	
	@And ("User click on add button and enter deatils in service category and click on save button")
	public void User_click_on_add_button_and_enter_deatils_in_service_category_and_click_on_save_button() throws InterruptedException, IOException {
		page.service_categories_values();
	}
	
	@Then ("User can check the submitted service category record is visible and click on record")
	public void User_can_check_the_submitted_service_category_record_is_visible_and_click_on_record() throws IOException {
		page.submitted_service_category();
	}
	
	@And ("User click on edit button and edit service category details")
	public void User_click_on_edit_button_and_edit_service_category_details() throws IOException, InterruptedException {
		page.edit_service_category();
	}
	
	@Then ("User can check the updated service category description is visible")
	public void User_can_check_the_updated_service_category_description_is_visible() throws IOException {
		page.updated_service_category();
	}
	
	@Then ("User can check the status in service category description")
	public void User_can_check_the_status_in_service_category_description() throws IOException, InterruptedException {
		page.sr_switch_status();
	}
	
	//___________________________________________________ Site Services ___________________________________________________
	
	@Then ("User can check the Site Service section and click on Site Service Section")
	public void User_can_check_the_Site_Service_section_and_click_on_Site_Service_Section() {
		page.site_services();
	}
	
	@When ("User click on service category field and select value")
	public void User_click_on_service_category_field_and_select_value() throws IOException, InterruptedException {
		page.service_category_valuehelp();
	}
	
	@Then("User can check service category indicator value service category description and service category indicator description are autopopulated")
	public void user_can_check_service_category_indicator_value_is_visible() throws InterruptedException {
	page.autopopulated();
	}
	
	@When ("User enter text in site service id field")
	public void User_enter_text_in_site_service_id_field() throws IOException {
		page.site_service_id();
	}
	
	@When ("User enter text in site service id description field")
	public void User_enter_text_in_site_service_id_description_field() throws IOException {
		page.site_service_id_description();
	}
	
	@When("User can check submitted site service record and click on record")
	public void user_can_check_submitted_site_service_record_and_click_on_record() throws IOException, InterruptedException {
		page.submitted_site_service();
	}
	
	@Then ("User can click on edit icon and edit site service id description")
	public void User_can_click_on_edit_icon_and_edit_site_service_id_description() throws IOException {
		page.edit_site_service();
	}
	
	@Then ("User can check the updated site service record")
	public void User_can_check_the_updated_site_service_record() throws IOException {
		page.updated_site_services();
	}
	
	@Then ("User can check the status in site service section")
	public void User_can_check_the_status_in_site_service_section() throws IOException, InterruptedException {
		page.switch_site_service();
	}
	
//___________________________________________________ DOCUMENT CATEGORY ___________________________________________________
	
	@Then ("User can check document category section click on document category")
	public void User_can_check_document_category_section_click_on_document_category() {
		page.document_category();
	}
	
	@Then ("User click on add button and enter data in document cateory page and click on save")
	public void User_click_on_add_button_and_enter_data_in_document_cateory_page_and_click_on_save() throws InterruptedException, IOException {
		page.Doc_cat_data();
	}
	
	@Then("User can check the submitted document category section and click on document category")
	public void user_can_check_the_submitted_document_category_section_and_click_on_document_category() throws InterruptedException, IOException {
	    page.submitted_DC();
	}

	@Then("User can click on edit icon and edit Document category section")
	public void user_can_click_on_edit_icon_and_edit_document_category_section() throws InterruptedException, IOException {
		page.edit_doc_cat();
		page.edit_DCI();
	}

	@Then("User can check the updated document category section")
	public void user_can_check_the_updated_document_category_section() throws IOException, InterruptedException {
	page.up_doc_rec();    
	}

	@Then("User can check the status in document category section")
	public void user_can_check_the_status_in_document_category_section() throws IOException, InterruptedException {
	    page.Doc_cat_status();
	}

	
	//___________________________________________________ DOCUMENT MAPPING ___________________________________________________
	
	@Then ("User can check the Document Mapping section and click on document mapping")
	public void User_can_check_the_Document_Mapping_section_and_click_on_document_mapping() {
		page.Doc_Mapping();
	}
	
	@When ("User select value from document category valuhelp")
	public void User_select_value_from_document_category_valuhelp() throws InterruptedException, IOException{
		page.document_category_value_help();
	}
	
	@When ("User enter text in document name field")
	public void User_enter_text_in_document_name_field() throws IOException {
		page.Doc_name();
	}
	
	@When ("User enter text in shortname field")
	public void User_enter_text_in_shortname_field() throws IOException {
		page.short_name();
	}
	
	@When ("User enter text in remarks field")
	public void User_enter_text_in_remarks_field() throws IOException {
		page.remarks();
	}
	
	@Then ("User can check the submitted record and click on record")
	public void User_can_check_the_submitted_record_and_click_on_record() throws IOException, InterruptedException {
		page.submited_doc_map_rec();
	}
	
	@Then ("User click on edit icon and edit document mapping section")
	public void User_click_on_edit_icon_and_edit_document_mapping_section() throws IOException {
		page.edit_icon();
		page.edit_doc_map_fields();
	}
	
	@Then ("User can check the updated document mapping section")
	public void User_can_check_the_updated_document_mapping_section() throws IOException {
		page.updated_doc_map();
	}
	
	@Then ("User can check the status in document mapping section")
	public void User_can_check_the_status_in_document_mapping_section() throws IOException, InterruptedException {
		page.doc_map_switch_status();
	}
	
	//___________________________________________________ DOCUMENT STATUS ___________________________________________________
	
	@Then ("User can check the Document status section and click on document status")
	public void User_can_check_the_Document_status_section_and_click_on_document_status() {
		page.Doc_status();
	}
	
	@When ("User enter data in document status and click on save")
	public void User_enter_data_in_document_status_and_click_on_save() throws IOException {
		page.Doc_status_details();
	}
	
	@Then ("User can click on submitted record and edit the record")
	public void User_can_click_on_submitted_record_and_edit_the_record() throws IOException, InterruptedException {
		page.sub_edit_doc_status_rec();
	}
	
	@Then ("User can check the updated document status record")
	public void User_can_check_the_updated_document_status_record() throws IOException, InterruptedException {
		page.updated_rec();
	}
	
	@Then ("User can check the status in document status section")
	public void User_can_check_the_status_in_document_status_section() throws IOException, InterruptedException {
		page.switch_doc_status();
	}
	
	//___________________________________________________ ICD ___________________________________________________
	
	@Then ("User can check the ICD section and click on ICD section")
	public void User_can_check_the_ICD_section_and_click_on_ICD_section() {
		page.icd_section();
	}
	
	@When ("User enter text in input fields in ICD Section")
	public void User_enter_text_in_input_fields_in_ICD_Section() throws IOException {
		page.input_data();
	}
	
	@Then ("User click on submitted ICD record and click on edit icon")
	public void User_click_on_submitted_ICD_record_and_click_on_edit_icon() throws IOException, InterruptedException {
		page.submitted_icd_record();
		page.edit_icon();
	}
	
	@When ("User can edit text in input field in ICD Section field")
	public void User_can_edit_text_in_input_field_in_ICD_Section_field() throws IOException {
		page.edit_icd_data();
	}
	
	@Then ("User can check the updated ICD Record")
	public void User_can_check_the_updated_ICD_Record() throws IOException {
		page.updated_icd_data();
	}
	
	@Then ("User can check the status in ICD section")
	public void User_can_check_the_status_in_ICD_section() throws IOException, InterruptedException {
		page.ICD_Switch();;
	}
	
	//___________________________________________________ SPECIALITIES ___________________________________________________

	
	@Then ("User can check the specialities section and click on specialities section")
	public void User_can_check_the_specialities_section_and_click_on_specialities_section() {
		page.specialities();
	}
	
	@When ("User enter text in specialities input fields")
	public void User_enter_text_in_specialities_input_fields() throws IOException {
		page.Specialities_values();
	}
	
	@Then ("User click on specialitied record and click on edit icon")
	public void User_click_on_specialitied_record_and_click_on_edit_icon() throws IOException, InterruptedException {
		page.submitted_specialities();
		page.edit_icon();
	}
	
	@When ("User can edit text in specialities section")
	public void User_can_edit_text_in_specialities_section() throws IOException {
		page.edit_specialities_values();
	}
	
	@Then ("User can check the updated specialities record")
	public void User_can_check_the_updated_specialities_record() throws IOException {
		page.updated_specialities_rec();
	}
	
	@Then ("User can check the status of specialities record")
	public void User_can_check_the_status_of_specialities_record() throws IOException, InterruptedException {
		page.specialities_switch_status();
	}
	
	//_________________________________________________ POPULATION GROUP ___________________________________________________

	
	@Then ("User can check the Population Group Section and click on Population Section Group")
	public void User_can_check_the_Population_Group_Section_and_click_on_Population_Section_Group() {
		page.population_group();
	}
	
	@When ("User Enter text in input fields in population group section")
	public void User_Enter_text_in_input_fields_in_population_group_section() throws IOException {
		page.population_group_values();
	}
	
	@Then ("User click on submitted population group record and click on edit icon")
	public void User_click_on_submitted_population_group_record_and_click_on_edit_icon() throws IOException, InterruptedException {
		page.submitted_pop_rec();
		page.edit_icon();
	}
	
	@When ("User can edit text in population group fields")
	public void User_can_edit_text_in_population_group_fields() throws IOException, InterruptedException {
		page.edit_pop_group();
	}
	
	@Then ("User can check the updated population group record")
	public void User_can_check_the_updated_population_group_record() throws IOException, InterruptedException {
		page.updated_pop_group();
	}
	
	@Then ("User can check the status on population group")
	public void User_can_check_the_status_on_population_group() throws IOException, InterruptedException {
		page.pop_switch_status();
	}
	
	//____________________________________________ SITE SERVICE CERTIFICATION ____________________________________________
    
	@Then ("User can check the Site Serivice certification section and click on Site Serivice certification")
	public void User_can_check_the_Site_Serivice_certification_section_and_click_on_Site_Serivice_certification() {
		page.site_service_certifications();
	}
	
	@When ("User enter text in Site Serivice certification input fields")
	public void User_enter_text_in_Site_Serivice_certification_input_fields() throws InterruptedException, IOException {
		page.site_service_certification_values_1();
		page.site_service_certification_values_2();
	}
	
	@Then ("User click on submitted Site Serivice certification record and click on edit icon")
	public void User_click_on_submitted_Site_Serivice_certification_record_and_click_on_edit_icon() {
		
	}
	
	@When ("User can edit text in Site Serivice certification fields")
	public void User_can_edit_text_in_Site_Serivice_certification_fields() {
		
	}
	
	@Then ("User can check the updated Site Serivice certification record")
	public void User_can_check_the_updated_Site_Serivice_certification_record() {
		
	}
	
	@Then ("User can check the status on Site Serivice certification")
	public void User_can_check_the_status_on_Site_Serivice_certification() {
		
	}
	
    //____________________________________________ EQUIPMENT TYPE ____________________________________________
	
	@Then ("User can check the Equipment type section and click on Equipment Type")
	public void User_can_check_the_Equipment_type_section_and_click_on_Equipment_Type() {
		page.EquipmentType();
	}
	
	@When ("User enter test in Equipment type input fields")
	public void User_enter_test_in_Equipment_type_input_fields() throws IOException {
		page.Equipment_type_values();
	}
	
	@Then ("User click on submitted Equipment Type record and click on Edit")
	public void User_click_on_submitted_Equipment_Type_record_and_click_on_Edit() throws IOException, InterruptedException {
		page.sbmt_eqp_rec();
		page.edit_icon();
	}
	
	@When ("User can Edit the test in Equipment Type fields")
	public void User_can_Edit_the_test_in_Equipment_Type_fields() throws IOException{
		page.edt_eqp_rec();
	}
	
	@Then ("User can check the updated Equipment Type Record")
	public void User_can_check_the_updated_Equipment_Type_Record() throws IOException {
		page.up_eqp_rec();
	}
	
	@Then ("User can check the status of Equipment Type record")
	public void User_can_check_the_status_of_Equipment_Type_record() throws IOException, InterruptedException {
		page.Eqp_switch();
	}
	
    //____________________________________________ EQUIPMENT Mapping ____________________________________________
	
	@Then ("User can check the Equipment Mapping section and click on Equipment Mapping")
	public void User_can_check_the_Equipment_Mapping_section_and_click_on_Equipment_Mapping() {
		page.equipment_mapping();
	}
	
	@When ("User can enter text in input fields in Equipment Mapping")
	public void User_can_enter_text_in_input_fields_in_Equipment_Mapping() throws IOException, InterruptedException {
		page.equipment_mapping_values();
	}
	
	@Then ("User click on submitted Equipment Mapping section and click on Edit")
	public void User_click_on_submitted_Equipment_Mapping_section_and_click_on_Edit() throws IOException, InterruptedException {
		page.submitted_eqp_map_rec();
		page.edit_icon();
	}
	
	@When ("User can edit the text in Equipment Mapping fields")
	public void User_can_edit_the_text_in_Equipment_Mapping_fields() throws IOException {
		page.edit_eqp_map_rec();
	}
	
	@Then ("User can check the updated Equipment Mapping record")
	public void User_can_check_the_updated_Equipment_Mapping_record() throws IOException {
		page.updated_eqp_map_rec();
	}
	
	@Then ("User can check the status of Equipment mapping record")
	public void User_can_check_the_status_of_Equipment_mapping_record() throws IOException, InterruptedException {
		page.eqp_map_switch_status();
	}
	
    //____________________________________________ STUDY PHASE ____________________________________________

	@Then ("User can check the Study Phase section and click on Study Phase")
	public void User_can_check_the_Study_Phase_section_and_click_on_Study_Phase() {
		page.study_phase();
	}
	
	@When ("User enter text in input fields in Study Phase Section")
	public void User_enter_text_in_input_fields_in_Study_Phase_Section() throws IOException {
		page.Study_phase_values();
	}
	
	@Then ("User click on submitted study phase record and click on edit icon")
	public void User_click_on_submitted_study_phase_record_and_click_on_edit_icon() throws IOException, InterruptedException {
		page.submitted_std_phs_rec();
		page.edit_icon();
	}
	
	@When ("User edit the text in study phase values")
	public void User_edit_the_text_in_study_phase_values() throws IOException {
		page.edit_std_phs_values();
	}
	
	@Then ("User can check the updated study phase record")
	public void User_can_check_the_updated_study_phase_record() throws IOException {
		page.updated_std_phs_value();
	}
	
	@Then ("User can check the status of Study phase record")
	public void User_can_check_the_status_of_Study_phase_record() throws IOException, InterruptedException {
		page.std_phse_switch_status();
	}
	
    //____________________________________________ STUDY SCOPE ____________________________________________
	
	@Then ("User can check the Study Scope section and click on Study Scope")
	public void User_can_check_the_Study_Scope_section_and_click_on_Study_Scope() {
		page.study_scope();
	}
	
	@When ("User enter text in input fields in study scope section")
	public void User_enter_text_in_input_fields_in_study_scope_section() throws IOException {
		page.Study_scope_values();;
	}
	
	@Then ("User click on submitted study scope record and click on edit icon")
	public void User_click_on_submitted_study_scope_record_and_click_on_edit_icon() throws IOException, InterruptedException {
		page.sbmt_std_scp_rec();
		page.edit_icon();
	}
	
	@When ("User edit text in study scope input fields")
	public void User_edit_text_in_study_scope_input_fields() throws IOException {
		page.edit_std_scp_values();
	}
	
	@Then ("User can check the updated study scope record")
	public void User_can_check_the_updated_study_scope_record() throws IOException {
		page.up_std_scp_rec();
	}
	
	@Then ("User can check the status of study scope record")
	public void User_can_check_the_status_of_study_scope_record() throws IOException, InterruptedException {
		page.study_scope_switch();
	}
	
    //____________________________________________ RESEARCH PRODUCTS ____________________________________________

	@Then ("User can check the Research Products section and click on Research Products")
	public void User_can_check_the_Research_Products_section_and_click_on_Research_Products() {
		page.Research_products();
	}
	
	@When ("User enter text in input fields in Research products section")
	public void User_enter_text_in_input_fields_in_Research_products_section() throws IOException {
		page.Research_product_values();
	}
	
	@Then ("User click on submitted Research products record and click on edit icon")
	public void User_click_on_submitted_Research_products_record_and_click_on_edit_icon() throws IOException, InterruptedException {
		page.submitted_Research_prod_rec();
		page.edit_icon();
	}
	
	@When ("User edit text in Research products input fields")
	public void User_edit_text_in_Research_products_input_fields() throws IOException {
		page.edit_research_product_values();
	}
	
	@Then ("User can check the updated Research products record")
	public void User_can_check_the_updated_Research_products_record() throws IOException {
		page.updated_research_product_rec();
	}
	
	@Then ("User can check the status of Research products record")
	public void User_can_check_the_status_of_Research_products_record() throws IOException, InterruptedException {
		page.Research_product_switch();
	}
	
    //____________________________________________ STUDY ROLES ____________________________________________

	@Then ("User can check the Study Roles section and click on Study Roles")
	public void User_can_check_the_Study_Roles_section_and_click_on_Study_Roles() {
		page.study_roles();
	}
	
	@When ("User enter text in input fields in Study Roles section")
	public void User_enter_text_in_input_fields_in_Study_Roles_section() throws IOException, InterruptedException {
		page.Study_role_values();
	}
	
	@Then ("User click on submitted Study Roles record and click on edit icon")
	public void User_click_on_submitted_Study_Roles_record_and_click_on_edit_icon() throws IOException, InterruptedException {
		page.submitted_study_role_rec();
		page.edit_icon();
	}
	
	@When ("User edit text in Study Roles input fields")
	public void User_edit_text_in_Study_Roles_input_fields() throws IOException, InterruptedException {
		page.edit_study_role_values();
	}
	
	@Then ("User can check the updated Study Roles record")
	public void User_can_check_the_updated_Study_Roles_record() throws IOException {
		page.updated_study_role();
	}
	
	@Then ("User can check the status of Study Roles record")
	public void User_can_check_the_status_of_Study_Roles_record() throws IOException, InterruptedException {
		page.study_role_switch();
	}
	
    //____________________________________________ CR LICENSE TYPE ____________________________________________

	@Then ("User can check the Cr License Type section and click on Cr License Type")
	public void User_can_check_the_Cr_License_Type_section_and_click_on_Cr_License_Type() {
		page.cr_license_type();
	}
	
	@When ("User enter text in input fields in Cr License Type section")
	public void User_enter_text_in_input_fields_in_Cr_License_Type_section() throws IOException {
		page.cr_license_type_value();
	}
	
	@Then ("User click on submitted Cr License Type record and click on edit icon")
	public void User_click_on_submitted_Cr_License_Type_record_and_click_on_edit_icon() throws IOException, InterruptedException {
		page.submitted_cr_type();
		page.edit_icon();
	}
	
	@When ("User edit text in Cr License Type input fields")
	public void User_edit_text_in_Cr_License_Type_input_fields() throws IOException {
		page.edit_cr_license_type_value();
	}
	
	@Then ("User can check the updated Cr License Type record")
	public void User_can_check_the_updated_Cr_License_Type_record() throws IOException {
		page.updated_cr_license_type_value();
	}
	
	@Then ("User can check the status of Cr License Type record")
	public void User_can_check_the_status_of_Cr_License_Type_record() throws IOException, InterruptedException {
		page.Cr_license_type_switch();
	}
	
    //____________________________________________ CR STATUS ____________________________________________

	@Then ("User can check the Cr Status section and click on Cr Status")
	public void User_can_check_the_Cr_Status_section_and_click_on_Cr_Status() {
		page.cr_status();
	}
	
	@When ("User enter text in input fields in Cr Status section")
	public void User_enter_text_in_input_fields_in_Cr_Status_section() throws IOException {
		page.Cr_status_values();
	}
	
	@Then ("User click on submitted Cr Status record and click on edit icon")
	public void User_click_on_submitted_Cr_Status_record_and_click_on_edit_icon() throws IOException, InterruptedException {
		page.submitted_cr_status_record();
		page.edit_icon();
	}
	
	@When ("User edit text in Cr Status input fields")
	public void User_edit_text_in_Cr_Status_input_fields() throws IOException {
		page.update_cr_status_record();
	}
	
	@Then ("User can check the updated Cr Status record")
	public void User_can_check_the_updated_Cr_Status_record() throws IOException {
		page.updated_cr_status_value();
	}
	
	@Then ("User can check the status of Cr Status record")
	public void User_can_check_the_status_of_Cr_Status_record() throws IOException, InterruptedException {
		page.Cr_status_switch();
	}
}
