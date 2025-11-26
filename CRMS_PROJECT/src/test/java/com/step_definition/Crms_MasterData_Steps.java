package com.step_definition;

import java.io.IOException;
import com.driver_factory.Driver_Factory;
import com.pages.Crms_MasterData_Pom;

import io.cucumber.java.en.*;

public class Crms_MasterData_Steps {
	Crms_MasterData_Pom master_data = new Crms_MasterData_Pom(Driver_Factory.getdriver());

	@Then("User can check the Master data section and click on master data section")
	public void user_can_check_the_master_data_section_and_click_on_master_data_section() throws InterruptedException {
		master_data.Masterdata();
	}

	@Then("User can check the institution section and click on institution section")
	public void user_can_check_the_institution_section_and_click_on_institution_section() throws InterruptedException {
		master_data.side_nav();
		master_data.institution();
	}

	@Then("User can enter details in institution input fields")
	public void user_can_enter_details_in_institution_input_fields() throws IOException, InterruptedException {
		master_data.institution_data();
	}

	@Then("User can check the saved record and click on that record")
	public void user_can_check_the_saved_record_and_click_on_that_record() throws IOException, InterruptedException {
		master_data.saved_record();
	}

	@Then("User can check add button in SMO Contact Details section and click on add button")
	public void user_can_check_add_button_in_smo_contact_details_section_and_click_on_add_button()
			throws InterruptedException {
		master_data.Child_table_Add();
	}

	@When("User can enter details in Add SMO Contact details page")
	public void User_can_enter_details_in_Add_SMO_Contact_details_page() throws IOException, InterruptedException {
		master_data.smo_contact_details();
	}

	@Then("User can check submitted data is displayed or not")
	public void User_can_check_submitted_data_is_displayed_or_not() throws IOException, InterruptedException {
		master_data.submitted_smo_contact_table();
	}

	@Then("User can check add button in Institution Contact Details section and click on add button")
	public void User_can_check_add_button_in_Institution_Contact_Details_section_and_click_on_add_button() {
		master_data.child_table_2_Add();
	}

	@When("User can enter details in Add Institution Contact Details page")
	public void User_can_enter_details_in_Add_Institution_Contact_Details_page() throws IOException {
		master_data.add_institution_contact_details();
	}

	@Then("User can check the submitted contact information record")
	public void User_can_check_the_submitted_contact_information_record() throws IOException, InterruptedException {
		master_data.submitted_smo_contact_table();
	}

	@Then("User can check the edit icon and click on edit icon")
	public void User_can_check_the_edit_icon_and_click_on_edit_icon() {
		master_data.editbutton();
	}

	@When("User can edit the text in Edit institution page")
	public void User_can_edit_the_text_in_edit_institution_page() throws InterruptedException, IOException {
		master_data.edit_institution_details();
	}

	@Then("User can check the updated record and click on that record")
	public void User_can_check_the_updated_record_and_click_on_that_record() throws InterruptedException, IOException {
		master_data.edited_institution_record();
	}

	@Then("User can check the submitted SMO contact details and click on it")
	public void User_can_check_the_submitted_SMO_contact_details_and_click_on_it() throws IOException {
		master_data.submitted_smo_contact_details();
	}

	@Then("User can edit the SMO contact information")
	public void User_can_edit_the_SMO_contact_information() throws InterruptedException, IOException {
		master_data.edit_smo_contact_details();
	}

	@Then("User can check updated SMO Contact details")
	public void User_can_check_updated_SMO_Contact_details() throws InterruptedException {
		master_data.updated_smo_contact_details();
	}

	@Then("User can check the submitted Contact information record and click on it")
	public void User_can_check_the_submitted_Contact_information_record_and_click_on_it()
			throws IOException, InterruptedException {
		master_data.submitted_Contact_info();
	}

	@When("User can edit the Contact information section")
	public void User_can_edit_the_Contact_information_section() throws IOException {
		master_data.edit_contact_info();
	}

	@Then("User can check the updated contact information")
	public void User_can_check_the_updated_contact_information() throws IOException, InterruptedException {
		master_data.updated_contact_info();
	}

	@Then("User check the institution switch status")
	public void User_check_the_institution_switch_status() throws IOException, InterruptedException {
		master_data.Institution_Switch_Status();
	}

	@Then("User check the sites section and click on sites section")
	public void User_check_the_sites_section_and_click_on_sites_section() {
		master_data.side_nav();
		master_data.Sites();
	}

	@When("User enter details in site input fields")
	public void User_enter_details_in_site_input_fields() throws IOException, InterruptedException {
		master_data.site_details();
	}

	@Then("User can check saved site record and click on that record")
	public void User_can_check_saved_site_record_and_click_on_that_record() throws IOException, InterruptedException {
		master_data.submitted_site();
	}

	@When("User enter text in edit site input fields")
	public void User_enter_text_in_edit_site_input_fields() throws IOException, InterruptedException {
		master_data.edit_site_data();
	}

	@Then("User can check updated site record and click on that record")
	public void User_can_check_updated_site_record_and_click_on_that_record() throws IOException {
		master_data.updated_site_record();
	}

	@Then("User click on cancel button")
	public void User_click_on_cancel_button() {
		master_data.cancel_button();
	}

	@Then("User check the Site switch status")
	public void User_check_the_Site_switch_status() throws IOException, InterruptedException {
		master_data.site_switch_status();
	}
	
	@Then ("User can check the Services section and click on it")
	public void User_can_check_the_Services_section_and_click_on_it() {
		master_data.side_nav();
		master_data.services();
	}
	
	@When ("User enter data in services input fields")
	public void User_enter_data_in_services_input_fields() throws IOException, InterruptedException {
		master_data.services_input();
	}
}
