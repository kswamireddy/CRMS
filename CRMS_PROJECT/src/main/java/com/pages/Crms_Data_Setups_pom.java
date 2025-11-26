package com.pages;

import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.utils.Common_Elements;
import com.utils.Excel_Utils;

public class Crms_Data_Setups_pom {
	public WebDriver driver;
	public WebDriverWait wait;
	Common_Elements common;
	String XLFILE = "C:/Users/Swami Reddy/eclipse-workspace/CRMS_PROJECT/CRMS_PROJECT/src/main/java/com/utils/validlogin.xlsx";
	
	public Crms_Data_Setups_pom(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		PageFactory.initElements(driver, this);
		common = new Common_Elements(driver);
	}
	
//	public List<String> Get_Excel_data() throws IOException {
//		List<String> Excel_value = new ArrayList<>();
//		for(int i = 0; i <= 89; i++) {
//			String value = Excel_Utils.getcelldata(XLFILE, "DataSetups", i, 1);
//			Excel_value.add(value);
//		}
//		return Excel_value;
//	}
//------------------------------------------------------------------------------------
	@FindBy(xpath = "(//span[text() = 'SDMS'])[1]")
	WebElement SDMS;
	@FindBy(xpath = "//span[text() = 'Data Setups']")
	WebElement DataSetups;
	@FindBy(xpath = "//a[contains(@id,'application-zdbmaster')]")
	WebElement Side_nav_bar;
	@FindBy(xpath = "//a[@title='Geography']")
	WebElement Geography;
	@FindBy(xpath = "(//span[text()='Geography'])[last()]")
	WebElement Geography_title;
	@FindBy(xpath = "//button[@title='Add']")
	WebElement Add_btn;
	@FindBy(xpath = "(//input[@type = 'text'])[1]")
	WebElement input_field_1;
	@FindBy(xpath = "//input[@placeholder= 'Search']")
	WebElement Search_field;
	@FindBy(xpath = "(//bdi[text() = 'Go'])[1]")
	WebElement Go_button;
	@FindBy(xpath = "(//input[@type = 'text'])[2]")
	WebElement input_field_2;
	@FindBy(xpath = "(//input[@type= 'text'])[3]")
	WebElement input_field_3;
	@FindBy(xpath = "//bdi[text() = 'Save']")
	WebElement Save_btn;
	@FindBy(xpath = "//button[@title='Edit']")
	WebElement Edit_icon;
	@FindBy(xpath = "//bdi[text() = 'OK']")
	WebElement Ok_button;
//------------------------------------------------------------------------------------
	@FindBy(xpath = "//a[@title='Employee']")
	WebElement Employee;
	@FindBy(xpath = "(//button[@title= 'Add'])[last()]")
	WebElement Add_btn_1;
	@FindBy(xpath = "//span[@class = 'sapMSltArrow']")
	WebElement Department;
	String Department_value = "//div[@class = 'sapUiSimpleFixFlexFlexContent']//ul//li";
	@FindBy(xpath = "(//input[@type='text'])[4]")
	WebElement input_field_4;
	@FindBy(xpath = "(//input[@type='text'])[5]")
	WebElement input_field_5;
//---------------------------------------------------------------------------------------------
	@FindBy(xpath = "//a[@title='Service Category']")
	WebElement Service_Category;
//-------------------------------------------------------------------------------------------
	@FindBy(xpath = "//a[@title='Site Services']")
	WebElement Site_Services;
	@FindBy(xpath = "//bdi[text() = 'Service Category Indicator']//following::span[2]")
	WebElement Service_Category_Indicator;
	@FindBy(xpath = "//bdi[text() = 'Service Category Description']//following::span[2]")
	WebElement Service_Category_Description;
	@FindBy(xpath = "//bdi[text() = 'Service Category Indicator Description']//following::span[2]")
	WebElement Service_Category_Indicator_Description;
//-------------------------------------------------------------------------------------------------
	@FindBy(xpath = "//a[@title='Document Category']")
	WebElement Document_Category;
	@FindBy(xpath = "//li[text() = 'CR (Clinical Research)']")
	WebElement Dropdown_value;
	@FindBy(xpath = "//bdi[text() = 'Cancel']")
	WebElement cancel;
//------------------------------------------------------------------------------------------------
	@FindBy(xpath = "//a[@title='Document Mapping']")
	WebElement DOC_Mapping;
//-------------------------------------------------------------------------------------------------
	@FindBy(xpath = "//a[@title= 'Document Status']")
	WebElement DOC_Status;
//--------------------------------------------------------------------------------------------------
	@FindBy(xpath = "//a[@title='ICD']") WebElement ICD;
	@FindBy(xpath = "(//input[@type = 'text'])[6]") WebElement input_field_6;
	@FindBy(xpath = "(//input[@type = 'text'])[7]") WebElement input_field_7;
	@FindBy(xpath = "(//input[@type = 'text'])[8]") WebElement input_field_8;
//------------------------------------------------------------------------------------------------------	
	@FindBy(xpath = "//a[@title='Specialities']")WebElement Specialities_section;
//-----------------------------------------------------------------------------------------------------	
	@FindBy(xpath = "//a[@title='Population Group']") WebElement Population_Group;
//-----------------------------------------------------------------------------------------------------	
	@FindBy(xpath = "//a[@title= 'Equipment Type']") WebElement Equipment_Type;
//----------------------------------------------------------------------------------------------------
	@FindBy(xpath = "//a[@title='Equipment Mapping']")WebElement Equipment_mapping;
//--------------------------------------------------------------------------------------------------
	@FindBy(xpath = "//a[@title= 'Study Phases']") WebElement Study_Phase;
//--------------------------------------------------------------------------------------------------
	@FindBy(xpath = "//a[@title='Study Scope']") WebElement Study_Scope;
//--------------------------------------------------------------------------------------------------
	@FindBy(xpath = "//a[@title= 'Research Products']") WebElement Research_Products;
//--------------------------------------------------------------------------------------------------
	@FindBy(xpath = "//a[@title='Site Service Certifications']") WebElement Site_Service_Certificates;
//--------------------------------------------------------------------------------------------------	
	@FindBy(xpath = "//a[@title= 'Study Roles']") WebElement Study_Roles;
//--------------------------------------------------------------------------------------------------
	@FindBy(xpath = "//a[@title= 'CR License Type']") WebElement Cr_License_Type;
//--------------------------------------------------------------------------------------------------
	@FindBy(xpath = "//a[@title= 'CR Status']") WebElement Cr_Status;
	
//##################################################___ GEOGRAPHY SECTION__ #################################################	
	public void sdms() {
		wait.until(ExpectedConditions.visibilityOf(SDMS));
		boolean value = SDMS.isDisplayed();
		System.out.println(value);
		if (value == true) {
			SDMS.click();
		}
	}

	public void datasetups() {
		wait.until(ExpectedConditions.visibilityOf(DataSetups));
		boolean value = DataSetups.isDisplayed();
		System.out.println(value);
		if (value == true) {
			DataSetups.click();
		}
	}

	public void sidenav() {
		wait.until(ExpectedConditions.visibilityOf(Side_nav_bar));
		boolean value = Side_nav_bar.isDisplayed();
		System.out.println(value);
		if (value == true) {
			Side_nav_bar.click();
		}
	}

	public void geograpgy() {
		wait.until(ExpectedConditions.visibilityOf(Geography));
		boolean value = Geography.isDisplayed();
		System.out.println(value);
		if (value == true) {
			Geography.click();
		}
		boolean title = Geography_title.isDisplayed();
		System.out.println(title + " Geography section is displayed");
	}

	public void add() {
		wait.until(ExpectedConditions.visibilityOf(Add_btn));
		boolean button = Add_btn.isDisplayed();
		System.out.println(button);
		if (button == true) {
			Add_btn.click();
		}
	}

	public void countryfield() throws InterruptedException, IOException {
		common.country_value(input_field_1, Search_field, Go_button);
	}

	public void regionfield() throws InterruptedException, IOException {
		common.region_value(input_field_2, Search_field, Go_button);
	}

	public void city() throws IOException {
		String city = Excel_Utils.getcelldata(XLFILE, "DataSetups", 2, 1);
		input_field_3.sendKeys(city);
	}

	public void save() {
		wait.until(ExpectedConditions.elementToBeClickable(Save_btn)).click();
	}

	public void submitedrecord() throws IOException, InterruptedException {
		Thread.sleep(3000);
		String city = Excel_Utils.getcelldata(XLFILE, "DataSetups", 2, 1);
		WebElement city_value = driver.findElement(By.xpath("//span[text() = '" + city + "']"));
		Thread.sleep(3000);
		wait.until(ExpectedConditions.visibilityOf(city_value));
		boolean value = city_value.isDisplayed();
		System.out.println(value);
		if (value == true) {
			city_value.click();
		}
	}

	public void edit_city() throws IOException {
		String editcity = Excel_Utils.getcelldata(XLFILE, "DataSetups", 3, 1);
		wait.until(ExpectedConditions.visibilityOf(Edit_icon));
		Edit_icon.click();
		wait.until(ExpectedConditions.visibilityOf(input_field_1));
		input_field_1.clear();
		input_field_1.sendKeys(editcity);
	}

	public void updated_record() throws IOException {
		String updated_record = Excel_Utils.getcelldata(XLFILE, "DataSetups", 3, 1);
		WebElement record_updated = driver.findElement(By.xpath("//span[text() = '" + updated_record + "']"));
		wait.until(ExpectedConditions.visibilityOf(record_updated));
		boolean value = record_updated.isDisplayed();
		System.out.println(value + " Updated data is displayed");
	}

	public void switch_status() throws IOException, InterruptedException {
		String Active = Excel_Utils.getcelldata(XLFILE, "DataSetups", 1, 1);
		String Active_switch = "//span[contains(text(), '" + Active
				+ "')]//following::td[2]//div[@aria-checked='true']";
		String Inactive = Excel_Utils.getcelldata(XLFILE, "DataSetups", 1, 1);
		String Inactive_switch = "//span[contains(text(), '" + Inactive
				+ "')]//following::td[2]//div[@aria-checked='false']";
		common.toogle_switch_status(Ok_button, Active_switch, Inactive_switch);
	}

//______________________________________________________ EMPLOYEE SECTION___________________________________________________

	public void employee() {
		Employee.click();
	}

	public void Add() {
		Add_btn_1.click();
	}

	public void employeecode() throws IOException {
		String empcode = Excel_Utils.getcelldata(XLFILE, "DataSetups", 4, 1);
		wait.until(ExpectedConditions.visibilityOf(input_field_1)).sendKeys(empcode);
	}

	public void employeename() throws IOException {
		String empname = Excel_Utils.getcelldata(XLFILE, "DataSetups", 5, 1);
		wait.until(ExpectedConditions.visibilityOf(input_field_2)).sendKeys(empname);
	}

	public void role() throws IOException {
		String Role = Excel_Utils.getcelldata(XLFILE, "DataSetups", 6, 1);
		wait.until(ExpectedConditions.visibilityOf(input_field_3)).sendKeys(Role);
	}

	public void department() throws InterruptedException {
		String Path = "//div[@class = 'sapUiSimpleFixFlexFlexContent']//ul//li";
		common.department_value(Department, Path, "RH (Recursos Humanos)");
	}

	public void mobilenumber() throws IOException {
		String phnumber = Excel_Utils.getcelldata(XLFILE, "DataSetups", 7, 1);
		input_field_4.sendKeys(phnumber);
	}

	public void email_id() throws IOException {
		String Email_id = Excel_Utils.getcelldata(XLFILE, "DataSetups", 8, 1);
		input_field_5.sendKeys(Email_id);
	}

	public void startdate() throws InterruptedException {
		common.date_picker(1, 3, 1);
	}

	public void enddate() throws InterruptedException {
		common.date_picker(2, 4, 2);
	}

	public void employee_sdmt_record() throws IOException, InterruptedException {
		String employee_sdmt_record = Excel_Utils.getcelldata(XLFILE, "DataSetups", 4, 1);
		Thread.sleep(3000);
		WebElement employee_record = driver
				.findElement(By.xpath("(//span[text() = '" + employee_sdmt_record + "'])[last()]"));
		System.out.println(employee_record);
		wait.until(ExpectedConditions.elementToBeClickable(employee_record)).click();
		wait.until(ExpectedConditions.elementToBeClickable(Edit_icon)).click();
	}

	public void edit_employee_name() throws IOException {
		input_field_1.clear();
		String edt_emp_name = Excel_Utils.getcelldata(XLFILE, "DataSetups", 9, 1);
		input_field_1.sendKeys(edt_emp_name);
	}

	public void edit_employee_role() throws IOException {
		input_field_2.clear();
		String edt_emp_role = Excel_Utils.getcelldata(XLFILE, "DataSetups", 10, 1);
		input_field_2.sendKeys(edt_emp_role);
	}

	public void edit_mobile_number() throws IOException {
		input_field_3.clear();
		String edt_emp_phno = Excel_Utils.getcelldata(XLFILE, "DataSetups", 11, 1);
		input_field_3.sendKeys(edt_emp_phno);
	}

	public void edit_employee_email() throws IOException {
		input_field_4.clear();
		String edt_emp_email = Excel_Utils.getcelldata(XLFILE, "DataSetups", 12, 1);
		input_field_4.sendKeys(edt_emp_email);

	}

	public void updated_employee() throws IOException {
		String Emp_Email = Excel_Utils.getcelldata(XLFILE, "DataSetups", 12, 1);
		WebElement updatde_emp_record = driver.findElement(By.xpath("//span[text() = '" + Emp_Email + "']"));
		wait.until(ExpectedConditions.visibilityOf(updatde_emp_record)).isDisplayed();
	}

	public void employee_switch() throws IOException, InterruptedException {
		String Active = Excel_Utils.getcelldata(XLFILE, "DataSetups", 12, 1);
		String Active_Switch = "//span[text() = '" + Active + "']//following::td[3]//div[@aria-checked='true']";
		String Inactive_Switch = "//span[text() = '" + Active + "']//following::td[3]//div[@aria-checked='false']";
		common.toogle_switch_status(Ok_button, Active_Switch, Inactive_Switch);
	}

	// ___________________________________________________ SERVICE CATEGORY___________________________________________________

	public void service_category() {
		wait.until(ExpectedConditions.elementToBeClickable(Service_Category)).click();
	}

	public void service_categories_values() throws InterruptedException, IOException {
		common.Multiple_data(Add_btn_1, Department, input_field_1, input_field_2, Save_btn, 13, 2, 2);
	}
	
	public void submitted_service_category() throws IOException {
		String category_id = Excel_Utils.getcelldata(XLFILE, "DataSetups", 13, 1);
		WebElement submited_sr_category = driver.findElement(By.xpath("//span[text() = '" + category_id + "']"));
		wait.until(ExpectedConditions.visibilityOf(submited_sr_category)).isDisplayed();
		wait.until(ExpectedConditions.elementToBeClickable(submited_sr_category)).click();
	}

	public void edit_service_category() throws IOException, InterruptedException {
		Edit_icon.click();
		String up_service_category_desc = Excel_Utils.getcelldata(XLFILE, "DataSetups", 15, 1);
		input_field_1.sendKeys(up_service_category_desc);
		String indicator = "//div[contains(@class, 'FlexContentContainer')]//ul//li";
		common.department_value(Department, indicator, "SA (Site Assessment)");
	}

	public void updated_service_category() throws IOException {
		String up_service_category_desc = Excel_Utils.getcelldata(XLFILE, "DataSetups", 15, 1);
		WebElement updated_sr_category = driver
				.findElement(By.xpath("//span[text() = '" + up_service_category_desc + "']"));
		wait.until(ExpectedConditions.visibilityOf(updated_sr_category)).isDisplayed();
		System.out.println(up_service_category_desc + " is displayed");
	}

	public void sr_switch_status() throws IOException, InterruptedException {
		String Active = Excel_Utils.getcelldata(XLFILE, "DataSetups", 13, 1);
		String Active_Switch = "//span[text() = '" + Active + "']//following::td[4]//div[@aria-checked='true']";
		String Inactive_switch = "//span[text() = '" + Active + "']//following::td[4]//div[@aria-checked='false']";
		common.toogle_switch_status(Ok_button, Active_Switch, Inactive_switch);
	}

	// ___________________________________________________SITE SERVICES___________________________________________________

	public void site_services() {
		boolean value = Site_Services.isDisplayed();
		System.out.println(value + " is displayed");
		wait.until(ExpectedConditions.elementToBeClickable(Site_Services)).click();
	}

	public void service_category_valuehelp() throws IOException, InterruptedException {
		String id = Excel_Utils.getcelldata(XLFILE, "DataSetups", 13, 1);
		String value_help = "//span[text() = '" + id + "']";
		common.value_help(input_field_1, value_help);
	}

	public void autopopulated() throws InterruptedException {
		Thread.sleep(1000);
		String indicator = Service_Category_Indicator.getText();
		System.out.println(indicator);
		String indicator_1 = Service_Category_Description.getText();
		System.out.println(indicator_1);
		String indicator_2 = Service_Category_Indicator_Description.getText();
		System.out.println(indicator_2);
	}

	public void site_service_id() throws IOException {
		String SSI = Excel_Utils.getcelldata(XLFILE, "DataSetups", 17, 1);
		input_field_2.sendKeys(SSI);
	}

	public void site_service_id_description() throws IOException {
		String SSID = Excel_Utils.getcelldata(XLFILE, "DataSetups", 18, 1);
		input_field_3.sendKeys(SSID);
	}

	public void submitted_site_service() throws IOException, InterruptedException {
		String id = Excel_Utils.getcelldata(XLFILE, "DataSetups", 13, 1);
		Thread.sleep(2000);
		WebElement submit_record = driver.findElement(By.xpath("//span[text() = '" + id + "']"));
		boolean sbmt_record = submit_record.isDisplayed();
		System.out.println(sbmt_record + id + " is displayed");
		wait.until(ExpectedConditions.elementToBeClickable(submit_record)).click();
	}

	public void edit_site_service() throws IOException {
		wait.until(ExpectedConditions.elementToBeClickable(Edit_icon)).click();
		String edit_ss = Excel_Utils.getcelldata(XLFILE, "DataSetups", 19, 1);
		input_field_1.clear();
		input_field_1.sendKeys(edit_ss);
	}

	public void updated_site_services() throws IOException {
		String update_ss = Excel_Utils.getcelldata(XLFILE, "DataSetups", 19, 1);
		WebElement updated_ss = driver.findElement(By.xpath("//span[text() = '" + update_ss + "']"));
		boolean update_value = updated_ss.isDisplayed();
		System.out.println(update_value);
		System.out.println(update_ss + "is displayed");
	}

	public void switch_site_service() throws IOException, InterruptedException {
		String Active = Excel_Utils.getcelldata(XLFILE, "DataSetups", 13, 1);
		String Activestatus = "//span[text() = '" + Active + "']//following::td[6]//div[@aria-checked='true']";
		String Inactivestatus = "//span[text() = '" + Active + "']//following::td[6]//div[@aria-checked='false']";
		common.toogle_switch_status(Ok_button, Activestatus, Inactivestatus);
	}

	// ___________________________________________________DOCUMENT CATEGORY___________________________________________________

	public void document_category() {
		wait.until(ExpectedConditions.visibilityOf(Document_Category)).isDisplayed();
		wait.until(ExpectedConditions.elementToBeClickable(Document_Category)).click();
	}

	public void Doc_cat_data() throws InterruptedException, IOException {
		common.Multiple_data(Add_btn_1, Department, input_field_1, input_field_2, Save_btn, 20, 3, 2);
	}

	public void submitted_DC() throws InterruptedException, IOException {
		Thread.sleep(3000);
		String submit_rec_1 = Excel_Utils.getcelldata(XLFILE, "DataSetups", 20, 1);
		WebElement First_Element = driver.findElement(By.xpath("//span[text() = '" + submit_rec_1 + "']"));
		System.out.println(First_Element.isDisplayed());

		String submit_rec_2 = Excel_Utils.getcelldata(XLFILE, "DataSetups", 22, 1);
		WebElement Second_Element = driver.findElement(By.xpath("//span[text() = '" + submit_rec_2 + "']"));
		System.out.println(Second_Element.isDisplayed());

		String submit_rec_3 = Excel_Utils.getcelldata(XLFILE, "DataSetups", 24, 1);
		WebElement Third_Element = driver.findElement(By.xpath("//span[text() = '" + submit_rec_3 + "']"));
		System.out.println(Third_Element.isDisplayed());
		wait.until(ExpectedConditions.elementToBeClickable(Third_Element)).click();
	}

	public void edit_doc_cat() throws IOException, InterruptedException {
		Thread.sleep(1000);
		Edit_icon.click();
		String Edit_DCD = Excel_Utils.getcelldata(XLFILE, "DataSetups", 26, 1);
		input_field_1.clear();
		input_field_1.sendKeys(Edit_DCD);
	}

	public void edit_DCI() throws InterruptedException {
		String xpath = "//li[text() = 'SA (Site Assessment)']";
		common.department_value(Department, xpath, "SA (Site Assessment)");
	}

	public void up_doc_rec() throws IOException, InterruptedException {
		String up_doc_cat = Excel_Utils.getcelldata(XLFILE, "DataSetups", 26, 1);
		Thread.sleep(2000);
		WebElement update_doc_cat = driver.findElement(By.xpath("//span[text() = '" + up_doc_cat + "']"));
		wait.until(ExpectedConditions.visibilityOf(update_doc_cat)).isDisplayed();
	}

	public void Doc_cat_status() throws IOException, InterruptedException {
		String up_doc_cat = Excel_Utils.getcelldata(XLFILE, "DataSetups", 26, 1);
		String Active_switch = "//span[text() = '" + up_doc_cat + "']//following::td[2]//div[@aria-checked='true']";
		String Inactive_switch = "//span[text() = '" + up_doc_cat + "']//following::td[2]//div[@aria-checked='false']";
		common.toogle_switch_status(Ok_button, Active_switch, Inactive_switch);

	}

	// ___________________________________________________DOCUMENT MAPPING___________________________________________________

	public void Doc_Mapping() {
		wait.until(ExpectedConditions.visibilityOf(DOC_Mapping)).click();
	}

	public void document_category_value_help() throws InterruptedException, IOException {
		String value = Excel_Utils.getcelldata(XLFILE, "DataSetups", 20, 1);
		String valuehelp = "//span[text() = '" + value + "']";
		common.value_help(input_field_1, valuehelp);
	}

	public void Doc_name() throws IOException {
		String doc_name = Excel_Utils.getcelldata(XLFILE, "DataSetups", 26, 1);
		input_field_2.sendKeys(doc_name);
	}

	public void short_name() throws IOException {
		String shortname = Excel_Utils.getcelldata(XLFILE, "DataSetups", 27, 1);
		input_field_3.sendKeys(shortname);
	}

	public void remarks() throws IOException {
		String remarks = Excel_Utils.getcelldata(XLFILE, "DataSetups", 26, 1);
		input_field_4.sendKeys(remarks);
	}

	public void submited_doc_map_rec() throws IOException, InterruptedException {
		String docname = Excel_Utils.getcelldata(XLFILE, "DataSetups", 26, 1);
		Thread.sleep(3000);
		WebElement sub_doc_rec = driver.findElement(By.xpath("//span[text() = '" + docname + "']"));
		wait.until(ExpectedConditions.visibilityOf(sub_doc_rec)).click();
	}

	public void edit_icon() {
		wait.until(ExpectedConditions.elementToBeClickable(Edit_icon)).click();
	}

	public void edit_doc_map_fields() throws IOException {
		input_field_1.clear();
		String Edit_name = Excel_Utils.getcelldata(XLFILE, "DataSetups", 30, 1);
		input_field_1.sendKeys(Edit_name);
		input_field_2.clear();
		String edt_shortname = Excel_Utils.getcelldata(XLFILE, "DataSetups", 31, 1);
		input_field_2.sendKeys(edt_shortname);
	}

	public void updated_doc_map() throws IOException {
		String Edit_doc_name = Excel_Utils.getcelldata(XLFILE, "DataSetups", 30, 1);
		WebElement Edit_Doc = driver.findElement(By.xpath("//span[text() = '" + Edit_doc_name + "']"));
		System.out.println(Edit_Doc.isDisplayed());
	}

	public void doc_map_switch_status() throws IOException, InterruptedException {
		String Active_switch = Excel_Utils.getcelldata(XLFILE, "DataSetups", 30, 1);
		String ActiveSwitch = "(//span[text() = '" + Active_switch + "'])//following::td[4]//div[@aria-checked='true']";
		String InActive_switch = Excel_Utils.getcelldata(XLFILE, "DataSetups", 30, 1);
		String InActiveSwitch = "(//span[text() = '" + InActive_switch
				+ "'])//following::td[4]//div[@aria-checked='false']";
		common.toogle_switch_status(Ok_button, ActiveSwitch, InActiveSwitch);
	}

	// ___________________________________________________DOCUMENT STATUS___________________________________________________

	public void Doc_status() {
		DOC_Status.isDisplayed();
		wait.until(ExpectedConditions.visibilityOf(DOC_Status)).click();
	}

	public void Doc_status_details() throws IOException {
		String Doc_status_id = Excel_Utils.getcelldata(XLFILE, "DataSetups", 32, 1);
		input_field_1.sendKeys(Doc_status_id);
		String Doc_status_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 33, 1);
		input_field_2.sendKeys(Doc_status_des);
		Save_btn.click();
	}

	public void sub_edit_doc_status_rec() throws IOException, InterruptedException {
		String doc_status_rec = Excel_Utils.getcelldata(XLFILE, "DataSetups", 33, 1);
		Thread.sleep(1000);
		WebElement sub_doc_status_rec = driver.findElement(By.xpath("//span[text() = '" + doc_status_rec + "']"));
		wait.until(ExpectedConditions.visibilityOf(sub_doc_status_rec)).click();
		wait.until(ExpectedConditions.elementToBeClickable(Edit_icon)).click();
		input_field_1.clear();
		String edit_doc_desc = Excel_Utils.getcelldata(XLFILE, "DataSetups", 34, 1);
		input_field_1.sendKeys(edit_doc_desc);
		wait.until(ExpectedConditions.elementToBeClickable(Save_btn)).click();
	}

	public void updated_rec() throws IOException, InterruptedException {
		String updated_value = Excel_Utils.getcelldata(XLFILE, "DataSetups", 34, 1);
		System.out.println(updated_value);

	}

	public void switch_doc_status() throws IOException, InterruptedException {
		String updated_value = Excel_Utils.getcelldata(XLFILE, "DataSetups", 34, 1);
		String Active_Switch = "//span[text() = '" + updated_value + "']//following::td//div[@aria-checked='true']";
		String INActive_Switch = "//span[text() = '" + updated_value + "']//following::td//div[@aria-checked='false']";
		common.toogle_switch_status(Ok_button, Active_Switch, INActive_Switch);
	}
	
	//___________________________________________________ ICD ___________________________________________________
	
	public void icd_section() {
		wait.until(ExpectedConditions.visibilityOf(ICD)).click();
	}
	
	public void input_data() throws IOException {
		String level1id = Excel_Utils.getcelldata(XLFILE, "DataSetups", 35, 1);
		input_field_1.sendKeys(level1id);
		String level1description = Excel_Utils.getcelldata(XLFILE, "DataSetups", 36, 1);
		input_field_2.sendKeys(level1description);
		String level2id = Excel_Utils.getcelldata(XLFILE, "DataSetups", 37, 1);
		input_field_3.sendKeys(level2id);
		String level2description = Excel_Utils.getcelldata(XLFILE, "DataSetups", 38, 1);
		input_field_4.sendKeys(level2description);
		String level3id = Excel_Utils.getcelldata(XLFILE, "DataSetups", 39, 1);
		input_field_5.sendKeys(level3id);
		String level3description = Excel_Utils.getcelldata(XLFILE, "DataSetups", 40, 1);
		input_field_6.sendKeys(level3description);
		String level4id = Excel_Utils.getcelldata(XLFILE, "DataSetups", 41, 1);
		input_field_7.sendKeys(level4id);
		String level4description = Excel_Utils.getcelldata(XLFILE, "DataSetups", 42, 1);
		input_field_8.sendKeys(level4description);	
	}
	
	public void submitted_icd_record() throws IOException, InterruptedException {
		String submitted_icd_record = Excel_Utils.getcelldata(XLFILE, "DataSetups", 42, 1);
		Thread.sleep(2000);
		WebElement submt_record = driver.findElement(By.xpath("//span[text() = '"+submitted_icd_record+"']"));
		wait.until(ExpectedConditions.elementToBeClickable(submt_record)).click();
	}
	
	public void edit_icd_data() throws IOException {
		String level1des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 43, 1);
		input_field_1.clear();
		input_field_1.sendKeys(level1des);
		String leve12id = Excel_Utils.getcelldata(XLFILE, "DataSetups", 44, 1);
		input_field_2.clear();
		input_field_2.sendKeys(leve12id);
		String level2des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 45, 1);
		input_field_3.clear();
		input_field_3.sendKeys(level2des);
		String level3id = Excel_Utils.getcelldata(XLFILE, "DataSetups", 46, 1);
		input_field_4.clear();
		input_field_4.sendKeys(level3id);
		String level3des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 47, 1);
		input_field_5.clear();
		input_field_5.sendKeys(level3des);
		String level4id = Excel_Utils.getcelldata(XLFILE, "DataSetups", 48, 1);
		input_field_6.clear();
		input_field_6.sendKeys(level4id);
		String level4des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 49, 1);
		input_field_7.clear();
		input_field_7.sendKeys(level4des);	
	}
	
	public void updated_icd_data() throws IOException {
		String updated_rec = Excel_Utils.getcelldata(XLFILE, "DataSetups", 49, 1);
		WebElement updated_data = driver.findElement(By.xpath("//span[text() = '"+updated_rec+"']"));
		wait.until(ExpectedConditions.visibilityOf(updated_data)).isDisplayed();	
	}
	
	public void ICD_Switch() throws IOException, InterruptedException {
		String Activetext = Excel_Utils.getcelldata(XLFILE, "DataSetups", 49, 1);
		String Active_switch = "//span[text() = '"+Activetext+"']//following::td[1]//div[@aria-checked='true']";
		String InActive_switch = "//span[text() = '"+Activetext+"']//following::td[1]//div[@aria-checked='false']";
		common.toogle_switch_status(Ok_button, Active_switch, InActive_switch);	
	}
	
	//___________________________________________________ SPECIALITIES ___________________________________________________

	public void specialities() {
		wait.until(ExpectedConditions.visibilityOf(Specialities_section)).click();
	}
	public void Specialities_values() throws IOException {
		String specialities_id = Excel_Utils.getcelldata(XLFILE, "DataSetups", 50, 1);
		input_field_1.sendKeys(specialities_id);
		String sub_specialities_id = Excel_Utils.getcelldata(XLFILE, "DataSetups", 51, 1);
		input_field_2.sendKeys(sub_specialities_id);
		String specialities_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 52, 1);
		input_field_3.sendKeys(specialities_des);
		String sub_specialities_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 53, 1);
		input_field_4.sendKeys(sub_specialities_des);
	}
	
	public void submitted_specialities() throws IOException, InterruptedException {
		String submitted_sp_rec = Excel_Utils.getcelldata(XLFILE, "DataSetups", 53, 1);
		Thread.sleep(2000);
		WebElement sbmt_sp_rec = driver.findElement(By.xpath("//span[text() = '"+submitted_sp_rec+"']"));
		wait.until(ExpectedConditions.elementToBeClickable(sbmt_sp_rec)).click();
	}
	
	public void edit_specialities_values() throws IOException {
		String edit_spec_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 54, 1);
		input_field_1.clear();
		input_field_1.sendKeys(edit_spec_des);
		String edit_sub_spec_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 55, 1);
		input_field_2.clear();
		input_field_2.sendKeys(edit_sub_spec_des);	
	}
	
	public void updated_specialities_rec() throws IOException {
		String up_spec_rec = Excel_Utils.getcelldata(XLFILE, "DataSetups", 55, 1);
        WebElement updated_specialities_rec = driver.findElement(By.xpath("//span[text() = '"+up_spec_rec+"']")); 
        wait.until(ExpectedConditions.visibilityOf(updated_specialities_rec)).isDisplayed();
	}
	
	public void specialities_switch_status() throws IOException, InterruptedException {
		String value = Excel_Utils.getcelldata(XLFILE, "DataSetups", 55, 1);
		String Active_switch = "//span[text() = '"+value+"']//following::td[1]//div[@aria-checked='true']";
		String Inactive_switch = "//span[text() = '"+value+"']//following::td[1]//div[@aria-checked='false']";
		common.toogle_switch_status(Ok_button, Active_switch, Inactive_switch);
	}
	
	//________________________________________________ POPULATION GROUP ___________________________________________________

	public void population_group() {
		wait.until(ExpectedConditions.elementToBeClickable(Population_Group)).click();
	}
	
	public void population_group_values() throws IOException {
		String population_grp_id = Excel_Utils.getcelldata(XLFILE, "DataSetups", 56, 1);
		input_field_1.sendKeys(population_grp_id);
		String population_grp_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 57, 1);
		input_field_2.sendKeys(population_grp_des);
	}
	
	public void submitted_pop_rec() throws IOException, InterruptedException {
		String population_grp_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 57, 1); 
		Thread.sleep(3000);
		WebElement sbmt_pop_rec = driver.findElement(By.xpath("//span[text() = '"+population_grp_des+"']"));
		wait.until(ExpectedConditions.visibilityOf(sbmt_pop_rec)).click();
	}
	
	public void edit_pop_group() throws IOException, InterruptedException {
		String edit_pop_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 58, 1); 
		Thread.sleep(2000);
		input_field_1.clear();
		wait.until(ExpectedConditions.visibilityOf(input_field_1)).sendKeys(edit_pop_des);
	}
	
	public void updated_pop_group() throws IOException, InterruptedException {
		String Up_pop_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 58, 1); 
		Thread.sleep(1000);
		WebElement Up_pop_rec = driver.findElement(By.xpath("//span[text() = '"+Up_pop_des+"']"));
		wait.until(ExpectedConditions.visibilityOf(Up_pop_rec)).isDisplayed();
	}
	
	public void pop_switch_status() throws IOException, InterruptedException {
		String value = Excel_Utils.getcelldata(XLFILE, "DataSetups", 58, 1);
		String Active_Switch = "//span[text() = '"+value+"']//following::td[1]//div[@aria-checked='true']";
		String Inactive_Switch = "//span[text() = '"+value+"']//following::td[1]//div[@aria-checked='false']";
		common.toogle_switch_status(Ok_button, Active_Switch, Inactive_Switch);			
	}
	
	//________________________________________________ SITE SERVICE CERTIFICATIONS ___________________________________________________

	public void site_service_certifications() {
		 wait.until(ExpectedConditions.elementToBeClickable(Site_Service_Certificates)).click();
	}
	
	public void site_service_certification_values_1() throws InterruptedException, IOException {
		String value = Excel_Utils.getcelldata(XLFILE, "DataSetups", 13, 1);
		String value_help = "//span[text() = '"+value+"']";
		common.value_help(input_field_1,value_help );
		
		String value1 = Excel_Utils.getcelldata(XLFILE, "DataSetups", 59, 1);
		input_field_1.sendKeys(value1);
		
		String value2 = Excel_Utils.getcelldata(XLFILE, "DataSetups", 60, 1);
		input_field_2.sendKeys(value2);
	}
	
	public void site_service_certification_values_2() throws InterruptedException, IOException {
		String value = Excel_Utils.getcelldata(XLFILE, "DataSetups", 15, 1);
		String value_help = "//span[text() = '"+value+"']";
		common.value_help(input_field_1,value_help );
		
		String value1 = Excel_Utils.getcelldata(XLFILE, "DataSetups", 61, 1);
		input_field_1.sendKeys(value1);
		
		String value2 = Excel_Utils.getcelldata(XLFILE, "DataSetups", 62, 1);
		input_field_2.sendKeys(value2);
	}
	
	//________________________________________________ EQUIPMENT TYPE ___________________________________________________
		public void EquipmentType() {
			wait.until(ExpectedConditions.visibilityOf(Equipment_Type)).click();
		}
		
		public void Equipment_type_values() throws IOException {
			String EQP_Type_id = Excel_Utils.getcelldata(XLFILE, "DataSetups", 63, 1);
			input_field_1.sendKeys(EQP_Type_id);
			String EQP_Type_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 64, 1);
			input_field_2.sendKeys(EQP_Type_des);	
		}
		
		public void sbmt_eqp_rec() throws IOException, InterruptedException {
			String EQP_Type_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 64, 1);
			Thread.sleep(2000);
			WebElement element = driver.findElement(By.xpath("//span[text() = '"+EQP_Type_des+"']"));
			wait.until(ExpectedConditions.elementToBeClickable(element)).click();
		}
	
		public void edt_eqp_rec() throws IOException{
			String Edit_EQP_Type_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 65, 1);
			input_field_1.clear();
			input_field_1.sendKeys(Edit_EQP_Type_des);
		}
		
		public void up_eqp_rec() throws IOException {
			String Up_EQP_Type_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 65, 1);
			WebElement element = driver.findElement(By.xpath("//span[text() = '"+Up_EQP_Type_des+"']"));
			wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
		}
		
		public void Eqp_switch() throws IOException, InterruptedException {
			String eqp_value = Excel_Utils.getcelldata(XLFILE, "DataSetups", 65, 1);
			String Active_Switch = "//span[text() = '"+eqp_value+"']//following::td//div[@aria-checked= 'true']";
			String Inactive_Switch = "//span[text() = '\"+eqp_value+\"']//following::td//div[@aria-checked= 'false']";
			common.toogle_switch_status(Ok_button, Active_Switch, Inactive_Switch);
		}
		
		//________________________________________________ EQUIPMENT MAPPING ___________________________________________________
		
		public void equipment_mapping() {
			wait.until(ExpectedConditions.elementToBeClickable(Equipment_mapping)).click();
		}
		
		public void equipment_mapping_values() throws IOException, InterruptedException {
			wait.until(ExpectedConditions.elementToBeClickable(input_field_1)).click();
			Thread.sleep(2000);
			String valuehelp = Excel_Utils.getcelldata(XLFILE, "DataSetups", 65, 1);
			WebElement element = driver.findElement(By.xpath("(//span[text() = '"+valuehelp+"'])[1]"));
			wait.until(ExpectedConditions.elementToBeClickable(element)).click();
			
			WebElement value = driver.findElement(By.xpath("(//span[text() = '"+valuehelp+"'])[1]"));
			wait.until(ExpectedConditions.visibilityOf(value)).isDisplayed();
			
			String eqp_id = Excel_Utils.getcelldata(XLFILE, "DataSetups", 66, 1);
			input_field_2.sendKeys(eqp_id);
			
			String eqp_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 67, 1);
			input_field_3.sendKeys(eqp_des);
		}
		
		public void submitted_eqp_map_rec() throws IOException, InterruptedException {
			String valuehelp = Excel_Utils.getcelldata(XLFILE, "DataSetups", 67, 1);
			Thread.sleep(2000);
			WebElement element = driver.findElement(By.xpath("//span[text() = '"+valuehelp+"']"));
			wait.until(ExpectedConditions.visibilityOf(element)).click();
		}
		
		public void edit_eqp_map_rec() throws IOException {
			String edit_field = Excel_Utils.getcelldata(XLFILE, "DataSetups", 68, 1);
			input_field_1.clear();
			input_field_1.sendKeys(edit_field);
		}
		
		public void updated_eqp_map_rec() throws IOException {
			String edit_field = Excel_Utils.getcelldata(XLFILE, "DataSetups", 68, 1);
			WebElement element = driver.findElement(By.xpath("//span[text() = '"+edit_field+"']"));
			wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
		}
		
		public void eqp_map_switch_status() throws IOException, InterruptedException {
			String edit_field = Excel_Utils.getcelldata(XLFILE, "DataSetups", 68, 1);
			String Active_Switch = "//span[text() = '"+edit_field+"']//following::td[1]//div[@aria-checked='true']";
			String Inactive_Switch = "//span[text() = '"+edit_field+"']//following::td[1]//div[@aria-checked='false']";
			common.toogle_switch_status(Ok_button, Active_Switch, Inactive_Switch);
			
		}
		
		//________________________________________________ STUDY PHASE ___________________________________________________

		public void study_phase() {
			wait.until(ExpectedConditions.elementToBeClickable(Study_Phase)).click();
		}
		
		public void Study_phase_values() throws IOException {
			String value1 = Excel_Utils.getcelldata(XLFILE, "DataSetups", 69, 1);
			input_field_1.sendKeys(value1);
			String value2 = Excel_Utils.getcelldata(XLFILE, "DataSetups", 70, 1);
			input_field_2.sendKeys(value2);
			String value3 = Excel_Utils.getcelldata(XLFILE, "DataSetups", 71, 1);
			input_field_3.sendKeys(value3);
			String value4 = Excel_Utils.getcelldata(XLFILE, "DataSetups", 72, 1);
			input_field_4.sendKeys(value4);
		}
		
		public void submitted_std_phs_rec() throws IOException, InterruptedException {
			String std_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 72, 1);
			Thread.sleep(2000);
			WebElement element = driver.findElement(By.xpath("//span[text() = '"+std_des+"']"));
			wait.until(ExpectedConditions.elementToBeClickable(element)).click();
		}
		
		public void edit_std_phs_values() throws IOException {
			String value1 = Excel_Utils.getcelldata(XLFILE, "DataSetups", 73, 1);
			input_field_1.clear();
			input_field_1.sendKeys(value1);
			String value2 = Excel_Utils.getcelldata(XLFILE, "DataSetups", 74, 1);
			input_field_2.clear();
			input_field_2.sendKeys(value2);
		}
		
		public void updated_std_phs_value() throws IOException {
			String up_std_phs_value = Excel_Utils.getcelldata(XLFILE, "DataSetups", 74, 1);
			WebElement element = driver.findElement(By.xpath("//span[text() = '"+up_std_phs_value+"']"));
			wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
		}
		
		public void std_phse_switch_status() throws IOException, InterruptedException {
			String value = Excel_Utils.getcelldata(XLFILE, "DataSetups", 74, 1);
			String Active_Switch = "//span[text() = '"+value+"']//following::td[1]//div[@aria-checked='true']";
			String Inactive_Switch = "//span[text() = '"+value+"']//following::td[1]//div[@aria-checked='false']";
			common.toogle_switch_status(Ok_button, Active_Switch, Inactive_Switch);	
		}
		
		//________________________________________________ STUDY SCOPE ___________________________________________________
		
		public void study_scope() {
			wait.until(ExpectedConditions.elementToBeClickable(Study_Scope)).click();
		}
		
		public void Study_scope_values() throws IOException {
			String Stdscp_id = Excel_Utils.getcelldata(XLFILE, "DataSetups", 75, 1);
			input_field_1.sendKeys(Stdscp_id);
			String Stdscp_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 76, 1);
			input_field_2.sendKeys(Stdscp_des);
		}
		
		public void sbmt_std_scp_rec() throws IOException, InterruptedException {
			String Stdscp_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 76, 1);
			Thread.sleep(2000);
			WebElement element = driver.findElement(By.xpath("//span[text() = '"+Stdscp_des+"']"));
			wait.until(ExpectedConditions.visibilityOf(element)).click();
		}
		
		public void edit_std_scp_values() throws IOException {
			String edit_value = Excel_Utils.getcelldata(XLFILE, "DataSetups", 77, 1);
			input_field_1.clear();
			input_field_1.sendKeys(edit_value);
		}
		
		public void up_std_scp_rec() throws IOException {
			String up_value = Excel_Utils.getcelldata(XLFILE, "DataSetups", 77, 1);
			WebElement element = driver.findElement(By.xpath("//span[text() = '"+up_value+"']"));
			wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
		}
		
		public void study_scope_switch() throws IOException, InterruptedException {
			String value = Excel_Utils.getcelldata(XLFILE, "DataSetups", 77, 1);
			String Active_Switch = "//span[text() = '"+value+"']//following::td[1]//div[@aria-checked='true']";
			String Inactive_Switch = "//span[text() = '"+value+"']//following::td[1]//div[@aria-checked='false']";
			common.toogle_switch_status(Ok_button, Active_Switch, Inactive_Switch);
		}
		
		//________________________________________________ RESEARCH PRODUCTS ___________________________________________________

		public void Research_products() {
			wait.until(ExpectedConditions.visibilityOf(Research_Products)).click();
		}
		
		public void Research_product_values() throws IOException {
			String Research_prod_id = Excel_Utils.getcelldata(XLFILE, "DataSetups", 78, 1);
			input_field_1.sendKeys(Research_prod_id);
			String Research_prod_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 79, 1);
			input_field_2.sendKeys(Research_prod_des);
		}
		
		public void submitted_Research_prod_rec() throws IOException, InterruptedException {
			String sbmt_record = Excel_Utils.getcelldata(XLFILE, "DataSetups", 79, 1);
			Thread.sleep(2000);
			WebElement element = driver.findElement(By.xpath("//span[text() = '"+sbmt_record+"']"));
			wait.until(ExpectedConditions.visibilityOf(element)).click();
		}
		
		public void edit_research_product_values() throws IOException {
			String edit_record = Excel_Utils.getcelldata(XLFILE, "DataSetups", 80, 1);
			input_field_1.clear();
			input_field_1.sendKeys(edit_record);
		}
		
		public void updated_research_product_rec() throws IOException {
			String edit_record = Excel_Utils.getcelldata(XLFILE, "DataSetups", 80, 1);
			WebElement element = driver.findElement(By.xpath("//span[text() = '"+edit_record+"']"));
			wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();
		}
		
		public void Research_product_switch() throws IOException, InterruptedException {
			String value = Excel_Utils.getcelldata(XLFILE, "DataSetups", 80, 1);
			String Actual_Switch = "//span[text() = '"+value+"']//following::td[1]//div[@aria-checked='true']";
			String Inactive_Switch = "//span[text() = '"+value+"']//following::td[1]//div[@aria-checked='false']";
			common.toogle_switch_status(Ok_button, Actual_Switch, Inactive_Switch);
		}
		
	    //____________________________________________ STUDY ROLES ____________________________________________
		
		public void study_roles() {
			wait.until(ExpectedConditions.visibilityOf(Study_Roles)).click();
		}
		
		public void Study_role_values() throws IOException, InterruptedException {
			String study_role_id = Excel_Utils.getcelldata(XLFILE, "DataSetups", 81, 1);
			input_field_1.sendKeys(study_role_id);
			String study_role_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 82, 1);
			input_field_2.sendKeys(study_role_des);
			
			String path = "//div[@class = 'sapUiSimpleFixFlexFlexContent']//ul//li";
			common.department_value(Department, path, "SDMS");
			
		}
		
		public void submitted_study_role_rec() throws IOException, InterruptedException {
			String sub_study_role_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 82, 1);
			Thread.sleep(2000);
			WebElement element = driver.findElement(By.xpath("//span[text() = '"+sub_study_role_des+"']"));
			wait.until(ExpectedConditions.visibilityOf(element)).click();
		}
		
		public void edit_study_role_values() throws IOException, InterruptedException {
			String edit_study_role_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 83, 1);
			input_field_1.clear();
			input_field_1.sendKeys(edit_study_role_des);
			
			String path = "//div[@class = 'sapUiSimpleFixFlexFlexContent']//ul//li";
			common.department_value(Department, path, "ALL");
		}
		
		public void updated_study_role() throws IOException {
			String edit_study_role_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 83, 1);
			boolean element = driver.findElement(By.xpath("//span[text() = '"+edit_study_role_des+"']")).isDisplayed();
			System.out.println(element + " is displayed...!");
		}
		
		public void study_role_switch() throws IOException, InterruptedException {
			String value = Excel_Utils.getcelldata(XLFILE, "DataSetups", 83, 1);
			String Active_Switch = "//span[text() = '"+value+"']//following::td[2]//div[@aria-checked='true']";
			String Inactive_Switch = "//span[text() = '"+value+"']//following::td[2]//div[@aria-checked='false']";
			common.toogle_switch_status(Ok_button, Active_Switch, Inactive_Switch);	
		}
		
	    //____________________________________________ CR LICENSE TYPE ____________________________________________
		
		public void cr_license_type() {
			wait.until(ExpectedConditions.visibilityOf(Cr_License_Type)).click();
		}
		
		public void cr_license_type_value() throws IOException {
			String cr_license_type_id = Excel_Utils.getcelldata(XLFILE, "DataSetups", 84, 1);
			input_field_1.sendKeys(cr_license_type_id);
			String cr_license_type_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 85, 1);
			input_field_2.sendKeys(cr_license_type_des);	
		}
		
		public void submitted_cr_type() throws IOException, InterruptedException {
			String cr_license_type_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 85, 1);
			Thread.sleep(2000);
			WebElement value = driver.findElement(By.xpath("//span[text() = '"+cr_license_type_des+"']"));
			wait.until(ExpectedConditions.visibilityOf(value)).click();
		}
		
		public void edit_cr_license_type_value() throws IOException {
			String Edit_cr_license_type_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 86, 1);
			input_field_1.clear();
			input_field_1.sendKeys(Edit_cr_license_type_des);
		}
		
		public void updated_cr_license_type_value() throws IOException {
			String Up_cr_license_type_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 86, 1);
			boolean value = driver.findElement(By.xpath("//span[text() = '"+Up_cr_license_type_des+"']")).isDisplayed();
			System.out.println(value + " is displayed...!");
		}

		public void Cr_license_type_switch() throws IOException, InterruptedException {
			String value = Excel_Utils.getcelldata(XLFILE, "DataSetups", 86, 1);
			String Active_Switch = "//span[text() = '"+value+"']//following::td[1]//div[@aria-checked='true']";
			String Inactive_Switch = "//span[text() = '"+value+"']//following::td[1]//div[@aria-checked='false']";
			common.toogle_switch_status(Ok_button, Active_Switch, Inactive_Switch);
		}
		
	    //____________________________________________ CR STATUS ____________________________________________

		public void cr_status() {
			wait.until(ExpectedConditions.visibilityOf(Cr_Status)).click();
		}
		
		public void Cr_status_values() throws IOException {
			String cr_status_id = Excel_Utils.getcelldata(XLFILE, "DataSetups", 87, 1);
			input_field_1.sendKeys(cr_status_id);
			String cr_status_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 88, 1);
			input_field_2.sendKeys(cr_status_des);
		}
		
		public void submitted_cr_status_record() throws IOException, InterruptedException {
			String cr_status_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 88, 1);
			Thread.sleep(2000);
			WebElement element = driver.findElement(By.xpath("//span[text() = '"+cr_status_des+"']"));
			wait.until(ExpectedConditions.elementToBeClickable(element)).click();
		}
		
		public void update_cr_status_record() throws IOException {
			String updated_cr_status_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 89, 1);
			input_field_1.clear();
			input_field_1.sendKeys(updated_cr_status_des);
		}
		
		public void updated_cr_status_value() throws IOException {
			String updated_cr_status_des = Excel_Utils.getcelldata(XLFILE, "DataSetups", 89, 1);
			boolean value = driver.findElement(By.xpath("//span[text() = '"+updated_cr_status_des+"']")).isDisplayed();
			System.out.println(value + " is displayed...!");
		}
		
		public void Cr_status_switch() throws IOException, InterruptedException {
			String value = Excel_Utils.getcelldata(XLFILE, "DataSetups", 89, 1);
			String Active_Switch = "//span[text() = '"+value+"']//following::td[1]//div[@aria-checked='true']";
			String Inactive_Switch = "//span[text() = '"+value+"']//following::td[1]//div[@aria-checked='false']";
			common.toogle_switch_status(Ok_button, Active_Switch, Inactive_Switch);
		}
		
		
}
