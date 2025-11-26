package com.pages;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.driver_factory.Driver_Factory;
import com.utils.Common_Elements;
import com.utils.Excel_Utils;
import org.openqa.selenium.interactions.Actions;

public class Crms_MasterData_Pom {
	WebDriver driver;
	WebDriverWait wait;
	Crms_Data_Setups_pom data_Setups = new Crms_Data_Setups_pom(Driver_Factory.getdriver());
	Common_Elements common;
	String XLFILE = "C:/Users/Swami Reddy/eclipse-workspace/CRMS_PROJECT/CRMS_PROJECT/src/main/java/com/utils/validlogin.xlsx";

	public Crms_MasterData_Pom(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		PageFactory.initElements(driver, this);
		common = new Common_Elements(driver);
	}

	@FindBy(xpath = "//a[contains(@aria-label, 'Master Data')]")
	WebElement Master_Data;
	@FindBy(xpath = "//a[contains(@id,'SiteMaster--MenuId')]")
	WebElement Side_nav_bar;
	@FindBy(xpath = "(//span[text() = 'Institution'])[1]")
	WebElement Institution;
	@FindBy(xpath = "(//input[@type = 'text'])[9]")
	WebElement input_field_9;
	@FindBy(xpath = "(//input[@type = 'text'])[10]")
	WebElement input_field_10;
	@FindBy(xpath = "(//input[@type = 'text'])[11]")
	WebElement input_field_11;
	@FindBy(xpath = "(//input[@type = 'text'])[12]")
	WebElement input_field_12;
	@FindBy(xpath = "//textarea[contains(@class, 'sapMTextAreaInner')]")
	WebElement Text_area;
	@FindBy(xpath = "(//button[@title= 'Add'])[1]")
	WebElement Child_table_1;
	@FindBy(xpath = "(//button[@title=  'Add'])[2]")
	WebElement Child_table_2;
	@FindBy(xpath = "//button[@title='Edit']")
	WebElement Edit_button;
	@FindBy(xpath = "(//div[contains(@class, 'sapUiFormCLCellsL8')])[15]//span")
	WebElement Get_Employee_name;
	@FindBy(xpath = "(//div[contains(@class, 'sapUiFormCLCellsL8')])[16]//span")
	WebElement Get_Role;
	@FindBy(xpath = "(//div[contains(@class, 'sapUiFormCLCellsL8')])[17]//span")
	WebElement Get_Mobile_Number;
	@FindBy(xpath = "(//div[contains(@class, 'sapUiFormCLCellsL8')])[18]//span")
	WebElement Get_Email_id;
	@FindBy(xpath = "(//div[@class = 'sapUiCompSmartField'])[23]")
	WebElement Get_updated_emp_email_value;
	@FindBy(xpath = "(//div[@class = 'sapUiCompSmartField'])[32]")
	WebElement updated_email_value;

	@FindBy(xpath = "//a[@title='Sites']")
	WebElement Sites;
	@FindBy(xpath = "(//div[@class = 'sapUiCompSmartField'])[5]//span")
	WebElement Get_Institution_name;
	@FindBy(xpath = "(//input[@type = 'text'])[13]")
	WebElement input_field_13;
	@FindBy(xpath = "(//input[@type = 'text'])[14]")
	WebElement input_field_14;
	@FindBy(xpath = "//bdi[text() = 'Cancel']")
	WebElement cancel_button;
	
	@FindBy(xpath = "//a[@title='Services']") 
	WebElement Services;
	
	@FindBy(xpath = "(//div[@class = 'sapUiCompSmartField'])[4]")
	WebElement Site_Service_Description;
	@FindBy(xpath = "(//div[@class = 'sapUiCompSmartField'])[6]")
	WebElement Service_category_Description;
	@FindBy(xpath = "(//div[@class = 'sapUiCompSmartField'])[7]")
	WebElement Service_category_Indicator;
	@FindBy(xpath = "(//div[@class = 'sapUiCompSmartField'])[8]")
	WebElement Service_category_Indicator_Description;

	public void Masterdata() throws InterruptedException {
		// Thread.sleep(5000);
		wait.until(ExpectedConditions.elementToBeClickable(Master_Data)).click();
	}

	public void side_nav() {
		wait.until(ExpectedConditions.elementToBeClickable(Side_nav_bar)).click();
	}

	public void institution() throws InterruptedException {
		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(Institution)).click();
	}

	public void institution_data() throws IOException, InterruptedException {
		String institution_code = Excel_Utils.getcelldata(XLFILE, "Master Data", 0, 1);
		data_Setups.input_field_1.sendKeys(institution_code);

		String institution_name = Excel_Utils.getcelldata(XLFILE, "Master Data", 1, 1);
		data_Setups.input_field_2.sendKeys(institution_name);

		String path = "//ul[contains(@class, 'MSltList-CTX')]//li";
		common.department_value(data_Setups.Department, path, "02 (Clinic)");

		String Address_1 = Excel_Utils.getcelldata(XLFILE, "Master Data", 2, 1);
		data_Setups.input_field_3.sendKeys(Address_1);

		String Address_2 = Excel_Utils.getcelldata(XLFILE, "Master Data", 3, 1);
		data_Setups.input_field_4.sendKeys(Address_2);

		String Address_3 = Excel_Utils.getcelldata(XLFILE, "Master Data", 4, 1);
		data_Setups.input_field_5.sendKeys(Address_3);

		String Address_4 = Excel_Utils.getcelldata(XLFILE, "Master Data", 5, 1);
		data_Setups.input_field_6.sendKeys(Address_4);

		String City = Excel_Utils.getcelldata(XLFILE, "Master Data", 6, 1);
		data_Setups.input_field_7.sendKeys(City);

		String District = Excel_Utils.getcelldata(XLFILE, "Master Data", 7, 1);
		data_Setups.input_field_8.sendKeys(District);

		common.country_value(input_field_9, data_Setups.Search_field, data_Setups.Go_button);

		common.region_value(input_field_10, data_Setups.Search_field, data_Setups.Go_button);

		String Zip_code = Excel_Utils.getcelldata(XLFILE, "Master Data", 8, 1);
		input_field_11.sendKeys(Zip_code);

		String Website = Excel_Utils.getcelldata(XLFILE, "Master Data", 9, 1);
		input_field_12.sendKeys(Website);

		String Remarks = Excel_Utils.getcelldata(XLFILE, "Master Data", 10, 1);
		Text_area.sendKeys(Remarks);
	}

	public void saved_record() throws IOException, InterruptedException {
		Thread.sleep(2000);
		String record = Excel_Utils.getcelldata(XLFILE, "Master Data", 0, 1);
		String path = "//span[text() = '" + record + "']";
		common.Scroll_Page_click(path);
	}

	public void Child_table_Add() throws InterruptedException {
		Thread.sleep(2000);
		wait.until(ExpectedConditions.elementToBeClickable(Child_table_1)).click();
	}

	public void smo_contact_details() throws IOException, InterruptedException {
		Thread.sleep(1000);
		String value = Excel_Utils.getcelldata(XLFILE, "DataSetups", 4, 1);
		String path = "//span[text() = '" + value + "']";
		common.value_help(data_Setups.input_field_1, path);
		WebElement employee_code = driver.findElement(By.xpath("//span[text() = '" + value + "']"));
		String value_1 = employee_code.getText();
		Assert.assertEquals(value, value_1, "Both values are not matched");
		wait.until(ExpectedConditions.elementToBeClickable(employee_code)).click();
		Thread.sleep(2000);

		String employee_Name = Excel_Utils.getcelldata(XLFILE, "DataSetups", 9, 1);
		WebElement emp_Name = driver.findElement(By.xpath("//span[text() = '" + employee_Name + "']"));
		wait.until(ExpectedConditions.elementToBeClickable(emp_Name)).isDisplayed();
		System.out.println(emp_Name.isDisplayed() + " Employee Name is displayed");

		String Role = Excel_Utils.getcelldata(XLFILE, "DataSetups", 10, 1);
		WebElement emp_role = driver.findElement(By.xpath("//span[text() = '" + Role + "']"));
		System.out.println(emp_role.isDisplayed() + " Role is displayed");

		String mobile_num = Excel_Utils.getcelldata(XLFILE, "DataSetups", 11, 1);
		WebElement mobile_number = driver.findElement(By.xpath("//span[text() = '" + mobile_num + "']"));
		System.out.println(mobile_number.isDisplayed() + " mobile number is displayed");

		String email_id = Excel_Utils.getcelldata(XLFILE, "DataSetups", 12, 1);
		WebElement Email = driver.findElement(By.xpath("//span[text() = '" + email_id + "']"));
		System.out.println(Email.isDisplayed() + " Email id is displayed");

		String extension = Excel_Utils.getcelldata(XLFILE, "Master Data", 11, 1);
		data_Setups.input_field_2.sendKeys(extension);

		String office_Telephone_num = Excel_Utils.getcelldata(XLFILE, "Master Data", 12, 1);
		data_Setups.input_field_3.sendKeys(office_Telephone_num);

		common.date_picker(1, 2, 1);

		common.date_picker(2, 4, 2);

		String Remarks = Excel_Utils.getcelldata(XLFILE, "Master Data", 10, 1);
		data_Setups.input_field_6.sendKeys(Remarks);
	}

	public void submitted_smo_contact_table() throws IOException, InterruptedException {
		String submitted_smo_data = Excel_Utils.getcelldata(XLFILE, "DataSetups", 12, 1);
		Thread.sleep(2000);
		String xpath = "//span[text() = '" + submitted_smo_data + "']";
		common.Scroll_view(xpath);
	}

	public void child_table_2_Add() {
		wait.until(ExpectedConditions.elementToBeClickable(Child_table_2)).click();
	}

	public void add_institution_contact_details() throws IOException {
		String contact_name = Excel_Utils.getcelldata(XLFILE, "Master Data", 13, 1);
		data_Setups.input_field_1.sendKeys(contact_name);

		String role = Excel_Utils.getcelldata(XLFILE, "Master Data", 14, 1);
		data_Setups.input_field_2.sendKeys(role);

		String Extension = Excel_Utils.getcelldata(XLFILE, "Master Data", 11, 1);
		data_Setups.input_field_3.sendKeys(Extension);

		String Office_Telephone = Excel_Utils.getcelldata(XLFILE, "Master Data", 12, 1);
		data_Setups.input_field_4.sendKeys(Office_Telephone);

		String Mobile_number = Excel_Utils.getcelldata(XLFILE, "Master Data", 15, 1);
		data_Setups.input_field_5.sendKeys(Mobile_number);

		String Email_id = Excel_Utils.getcelldata(XLFILE, "Master Data", 16, 1);
		data_Setups.input_field_6.sendKeys(Email_id);

		String Remarks = Excel_Utils.getcelldata(XLFILE, "Master Data", 10, 1);
		data_Setups.input_field_7.sendKeys(Remarks);

	}

	public void contact_info_submitted_record() throws IOException, InterruptedException {
		String submitted_contact_info = Excel_Utils.getcelldata(XLFILE, "Master Data", 16, 1);
		Thread.sleep(2000);
		String xpath = "//span[text() = '" + submitted_contact_info + "']";
		common.Scroll_view(xpath);
	}

	public void editbutton() {
		wait.until(ExpectedConditions.elementToBeClickable(Edit_button)).click();
	}

	public void edit_institution_details() throws InterruptedException, IOException {
		String path = "//ul[contains(@class, 'MSltList-CTX')]//li";
		common.department_value(data_Setups.Department, path, "04 (Hospital)");

		String Edit_institution_name = Excel_Utils.getcelldata(XLFILE, "Master Data", 17, 1);
		data_Setups.input_field_1.clear();
		data_Setups.input_field_1.sendKeys(Edit_institution_name);

		String Edit_Address_1 = Excel_Utils.getcelldata(XLFILE, "Master Data", 18, 1);
		data_Setups.input_field_2.clear();
		data_Setups.input_field_2.sendKeys(Edit_Address_1);

		String Edit_Address_2 = Excel_Utils.getcelldata(XLFILE, "Master Data", 19, 1);
		data_Setups.input_field_3.clear();
		data_Setups.input_field_3.sendKeys(Edit_Address_2);

		String Edit_Address_3 = Excel_Utils.getcelldata(XLFILE, "Master Data", 20, 1);
		data_Setups.input_field_4.clear();
		data_Setups.input_field_4.sendKeys(Edit_Address_3);

		String Edit_Address_4 = Excel_Utils.getcelldata(XLFILE, "Master Data", 21, 1);
		data_Setups.input_field_5.clear();
		data_Setups.input_field_5.sendKeys(Edit_Address_4);

		String Edit_city = Excel_Utils.getcelldata(XLFILE, "Master Data", 22, 1);
		data_Setups.input_field_6.clear();
		data_Setups.input_field_6.sendKeys(Edit_city);

		String Edit_District = Excel_Utils.getcelldata(XLFILE, "Master Data", 23, 1);
		data_Setups.input_field_7.clear();
		data_Setups.input_field_7.sendKeys(Edit_District);

		common.country_value(data_Setups.input_field_8, data_Setups.Search_field, data_Setups.Go_button);

		common.region_value(input_field_9, data_Setups.Search_field, data_Setups.Go_button);

		String Edit_Zipcode = Excel_Utils.getcelldata(XLFILE, "Master Data", 24, 1);
		input_field_10.clear();
		input_field_10.sendKeys(Edit_Zipcode);

		String Edit_website = Excel_Utils.getcelldata(XLFILE, "Master Data", 25, 1);
		input_field_11.clear();
		input_field_11.sendKeys(Edit_website);

		String Edit_Remarks = Excel_Utils.getcelldata(XLFILE, "Master Data", 10, 1);
		String path_1 = "//textarea[contains(@class, 'sapMTextAreaInner')]";
		common.Scroll_view(path_1);
		Text_area.clear();
		Text_area.sendKeys(Edit_Remarks);
	}

	public void edited_institution_record() throws IOException, InterruptedException {
		String edited_institution_name = Excel_Utils.getcelldata(XLFILE, "Master Data", 17, 1);
		Thread.sleep(2000);
		WebElement element = driver.findElement(By.xpath("//span[text() = '" + edited_institution_name + "']"));
		wait.until(ExpectedConditions.visibilityOf(element)).click();
	}

	public void submitted_smo_contact_details() throws IOException {
		String Employee_id = Excel_Utils.getcelldata(XLFILE, "DataSetups", 4, 1);
		String path = "//span[text()='" + Employee_id + "']";
		common.Scroll_Page_click(path);
	}

	public void edit_smo_contact_details() throws InterruptedException, IOException {
		Thread.sleep(1000);
		String path = "(//tr[@aria-rowindex='2'])[3]//td[1]";
		common.value_help(data_Setups.input_field_1, path);

		String emp_name = Get_Employee_name.getText();
		System.out.println(emp_name);

		String role = Get_Role.getText();
		System.out.println(role);

		String mobile_number = Get_Mobile_Number.getText();
		System.out.println(mobile_number);

		String email_id = Get_Email_id.getText();
		System.out.println(email_id);

		String edit_exe = Excel_Utils.getcelldata(XLFILE, "Master Data", 26, 1);
		data_Setups.input_field_2.clear();
		data_Setups.input_field_2.sendKeys(edit_exe);

		String edit_office_number = Excel_Utils.getcelldata(XLFILE, "Master Data", 26, 1);
		data_Setups.input_field_3.clear();
		data_Setups.input_field_3.sendKeys(edit_office_number);

		common.date_picker(1, 3, 1);

		common.date_picker(2, 5, 2);

		String edit_remarks = Excel_Utils.getcelldata(XLFILE, "Master Data", 10, 1);
		data_Setups.input_field_6.clear();
		data_Setups.input_field_6.sendKeys(edit_remarks);
	}

	public void updated_smo_contact_details() throws InterruptedException {

		wait.until(ExpectedConditions.visibilityOf(Get_updated_emp_email_value)).isDisplayed();
		System.out.println(Get_updated_emp_email_value.getText());
	}

	public void submitted_Contact_info() throws IOException, InterruptedException {
		String Submitted_contact_record = Excel_Utils.getcelldata(XLFILE, "Master Data", 16, 1);
		Thread.sleep(1000);
		String Submit_rec_data = "//span[text() = '" + Submitted_contact_record + "']";
		common.Scroll_Page_click(Submit_rec_data);
	}

	public void edit_contact_info() throws IOException {
		String Edit_contactname = Excel_Utils.getcelldata(XLFILE, "Master Data", 28, 1);
		data_Setups.input_field_1.clear();
		data_Setups.input_field_1.sendKeys(Edit_contactname);

		String Edit_Role = Excel_Utils.getcelldata(XLFILE, "Master Data", 29, 1);
		data_Setups.input_field_2.clear();
		data_Setups.input_field_2.sendKeys(Edit_Role);

		String Edit_Extension = Excel_Utils.getcelldata(XLFILE, "Master Data", 26, 1);
		data_Setups.input_field_3.clear();
		data_Setups.input_field_3.sendKeys(Edit_Extension);

		String Edit_Office_tel_no = Excel_Utils.getcelldata(XLFILE, "Master Data", 27, 1);
		data_Setups.input_field_4.clear();
		data_Setups.input_field_4.sendKeys(Edit_Office_tel_no);

		String Edit_mobile_no = Excel_Utils.getcelldata(XLFILE, "Master Data", 30, 1);
		data_Setups.input_field_5.clear();
		data_Setups.input_field_5.sendKeys(Edit_mobile_no);

		String Edit_Email_id = Excel_Utils.getcelldata(XLFILE, "Master Data", 31, 1);
		data_Setups.input_field_6.clear();
		data_Setups.input_field_6.sendKeys(Edit_Email_id);

		String Edit_Remarks = Excel_Utils.getcelldata(XLFILE, "Master Data", 10, 1);
		data_Setups.input_field_7.clear();
		data_Setups.input_field_7.sendKeys(Edit_Remarks);
	}

	public void updated_contact_info() throws IOException, InterruptedException {
		Thread.sleep(2000);
		String updated_email_id = Excel_Utils.getcelldata(XLFILE, "Master Data", 31, 1);
		WebElement email_value = driver.findElement(By.xpath("//span[text() = '" + updated_email_id + "']"));
		String Expected_value = email_value.getText();
		System.out.println(Expected_value);
		String Actual_value = updated_email_value.getText();
		System.out.println(Actual_value);
		Assert.assertEquals(Expected_value, Actual_value, "value not matched");
	}

	public void Institution_Switch_Status() throws IOException, InterruptedException {
		String Institution_id = Excel_Utils.getcelldata(XLFILE, "Master Data", 0, 1);
		String Active_Switch = "//span[text() = '" + Institution_id + "']//following::td[3]//div[@aria-checked='true']";
		String INActive_Switch = "//span[text() = '" + Institution_id
				+ "']//following::td[3]//div[@aria-checked='false']";
		common.toogle_switch_status(data_Setups.Ok_button, Active_Switch, INActive_Switch);
	}

	public void Sites() {
		wait.until(ExpectedConditions.elementToBeClickable(Sites)).click();
	}

	public void site_details() throws IOException, InterruptedException {
		String Sitecode = Excel_Utils.getcelldata(XLFILE, "Master Data", 32, 1);
		data_Setups.input_field_1.sendKeys(Sitecode);

		String Sitename = Excel_Utils.getcelldata(XLFILE, "Master Data", 33, 1);
		data_Setups.input_field_2.sendKeys(Sitename);

		String path = "//div[@class= 'sapUiSimpleFixFlexFlexContent']//ul//li";
		common.department_value(data_Setups.Department, path, "04 (Hospital)");

		wait.until(ExpectedConditions.elementToBeClickable(data_Setups.input_field_3)).click();
		WebElement element = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class = 'sapUiTableVSb']")));
		Actions action = new Actions(driver);
		action.dragAndDropBy(element, 0, 100).build().perform();
		String inst_id = Excel_Utils.getcelldata(XLFILE, "Master Data", 0, 1);
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//span[text() = '" + inst_id + "'])[1]")))
				.click();
		String Actual_Result = Excel_Utils.getcelldata(XLFILE, "Master Data", 17, 1);
		String Expected_Result = Get_Institution_name.getText();
		Assert.assertEquals(Actual_Result, Expected_Result, "Name are not matched");

		String address_1 = Excel_Utils.getcelldata(XLFILE, "Master Data", 2, 1);
		data_Setups.input_field_4.sendKeys(address_1);

		String address_2 = Excel_Utils.getcelldata(XLFILE, "Master Data", 3, 1);
		data_Setups.input_field_5.sendKeys(address_2);

		String address_3 = Excel_Utils.getcelldata(XLFILE, "Master Data", 4, 1);
		data_Setups.input_field_6.sendKeys(address_3);

		String address_4 = Excel_Utils.getcelldata(XLFILE, "Master Data", 5, 1);
		data_Setups.input_field_7.sendKeys(address_4);

		String city = Excel_Utils.getcelldata(XLFILE, "Master Data", 6, 1);
		data_Setups.input_field_8.sendKeys(city);

		String district = Excel_Utils.getcelldata(XLFILE, "Master Data", 7, 1);
		input_field_9.sendKeys(district);

		common.country_value(input_field_10, data_Setups.Search_field, data_Setups.Go_button);

		/*
		 * wait.until(ExpectedConditions.elementToBeClickable(input_field_11)).click();
		 * wait.until(ExpectedConditions.elementToBeClickable(By.
		 * xpath("//span[text() = 'ZH']"))).click();
		 */

		common.region_value(input_field_12, data_Setups.Search_field, data_Setups.Go_button);

		String zipcode = Excel_Utils.getcelldata(XLFILE, "Master Data", 8, 1);
		input_field_13.sendKeys(zipcode);

		String website = Excel_Utils.getcelldata(XLFILE, "Master Data", 9, 1);
		input_field_14.sendKeys(website);

		String text_area = Excel_Utils.getcelldata(XLFILE, "Master Data", 10, 1);
		Text_area.sendKeys(text_area);
	}

	public void submitted_site() throws IOException, InterruptedException {
		Thread.sleep(3000);

		String site_code = Excel_Utils.getcelldata(XLFILE, "Master Data", 32, 1);
		String Site_code_Ele = "//span[text() = '" + site_code + "']";

		common.Scroll_view(Site_code_Ele);

		String Institution_code = Excel_Utils.getcelldata(XLFILE, "Master Data", 0, 1);
		WebElement Institution_Code_Element = driver
				.findElement(By.xpath("//span[text() = '" + site_code + "']//following::td[2]"));

		List<WebElement> values = driver.findElements(
				By.xpath("//span[text() = 'Site Code: " + site_code + "']//following::tr//following::td"));
		List<String> texts = new ArrayList<>();
		for (WebElement value : values) {
			String text = value.getText().trim();
			texts.add(text);
		}

		System.out.println("Looking for Site Code: " + site_code);
		System.out.println("Looking for Institution Code: " + Institution_code);

		System.out.println(texts);
		Thread.sleep(3000);
		if (texts.contains(site_code.trim()) && texts.contains(Institution_code.trim())) {
			wait.until(ExpectedConditions.elementToBeClickable(Institution_Code_Element)).click();
		} else {
			System.out.println("❌ Site code or Institution code not matched.");
		}
	}

	public void edit_site_data() throws IOException, InterruptedException {
		String Edit_site_Name = Excel_Utils.getcelldata(XLFILE, "Master Data", 34, 1);
		data_Setups.input_field_1.clear();
		data_Setups.input_field_1.sendKeys(Edit_site_Name);

		String path = "//div[@class= 'sapUiSimpleFixFlexFlexContent']//ul//li";
		common.department_value(data_Setups.Department, path, "06 (Veteran Affair's Facility)");

		String Edit_Address_1 = Excel_Utils.getcelldata(XLFILE, "Master Data", 18, 1);
		data_Setups.input_field_2.clear();
		data_Setups.input_field_2.sendKeys(Edit_Address_1);

		String Edit_Address_2 = Excel_Utils.getcelldata(XLFILE, "Master Data", 19, 1);
		data_Setups.input_field_3.clear();
		data_Setups.input_field_3.sendKeys(Edit_Address_2);

		String Edit_Address_3 = Excel_Utils.getcelldata(XLFILE, "Master Data", 20, 1);
		data_Setups.input_field_4.clear();
		data_Setups.input_field_4.sendKeys(Edit_Address_3);

		String Edit_Address_4 = Excel_Utils.getcelldata(XLFILE, "Master Data", 21, 1);
		data_Setups.input_field_5.clear();
		data_Setups.input_field_5.sendKeys(Edit_Address_4);

		String Edit_City = Excel_Utils.getcelldata(XLFILE, "Master Data", 22, 1);
		data_Setups.input_field_6.clear();
		data_Setups.input_field_6.sendKeys(Edit_City);

		String Edit_District = Excel_Utils.getcelldata(XLFILE, "Master Data", 23, 1);
		data_Setups.input_field_7.clear();
		data_Setups.input_field_7.sendKeys(Edit_District);

		common.country_value(data_Setups.input_field_8, data_Setups.Search_field, data_Setups.Go_button);

		/*
		 * wait.until(ExpectedConditions.elementToBeClickable(input_field_11)).click();
		 * wait.until(ExpectedConditions.elementToBeClickable(By.
		 * xpath("//span[text() = 'ZH']"))).click();
		 */

		common.region_value(input_field_10, data_Setups.Search_field, data_Setups.Go_button);

		String Edit_zipcode = Excel_Utils.getcelldata(XLFILE, "Master Data", 24, 1);
		input_field_11.clear();
		input_field_11.sendKeys(Edit_zipcode);

		String Edit_Website = Excel_Utils.getcelldata(XLFILE, "Master Data", 25, 1);
		input_field_12.clear();
		input_field_12.sendKeys(Edit_Website);

		String textarea = Excel_Utils.getcelldata(XLFILE, "Master Data", 10, 1);
		Text_area.clear();
		Text_area.sendKeys(textarea);
	}

	public void updated_site_record() throws IOException {
		String Site_code = Excel_Utils.getcelldata(XLFILE, "Master Data", 32, 1);
		String Site_name = Excel_Utils.getcelldata(XLFILE, "Master Data", 34, 1);
		String Institution_Id = Excel_Utils.getcelldata(XLFILE, "Master Data", 0, 1);
		WebElement updated_site_record = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//span[text() = '" + Site_code + "']//following::span[text() = '"
						+ Site_name + "']//following::span[text() = '" + Institution_Id + "']")));
		boolean value = wait.until(ExpectedConditions.visibilityOf(updated_site_record)).isDisplayed();
		System.out.println(value);
		updated_site_record.click();
	}

	public void cancel_button() {
		wait.until(ExpectedConditions.elementToBeClickable(cancel_button)).click();
	}

	public void site_switch_status() throws IOException, InterruptedException {
		String Site_code = Excel_Utils.getcelldata(XLFILE, "Master Data", 32, 1);
		String Institution_Id = Excel_Utils.getcelldata(XLFILE, "Master Data", 0, 1);
		String Active_Switch = "//td//span[text() = '" + Site_code + "']//following::span[text() = '" + Institution_Id
				+ "']/../../following::td[4]//div[@aria-checked='true']";
		String InActive_Switch = "//td//span[text() = '" + Site_code + "']//following::span[text() = '" + Institution_Id
				+ "']/../../following::td[4]//div[@aria-checked='false']";
		common.toogle_switch_status(data_Setups.Ok_button, Active_Switch, InActive_Switch);
	}
	
	public void services() {
		wait.until(ExpectedConditions.visibilityOf(Services)).click();
	}
	
	public void services_input() throws IOException, InterruptedException {
		
		
//		int k = 13;
//		for (int i = k; i <= 16; i++) {
//			String site_code = Excel_Utils.getcelldata(XLFILE, "Master Data", 32, 1);
//			String path = "//span[text() = '"+site_code+"']";
//			common.value_help(data_Setups.input_field_1, path);
//			
//		String SC_ID = Excel_Utils.getcelldata(XLFILE, "DataSetups", i, 1);
//		String SC_path = "(//span[text() = '"+SC_ID+"'])[1]";
//		common.value_help(data_Setups.input_field_2, SC_path);
//		
//		String SC_DES = Excel_Utils.getcelldata(XLFILE, "DataSetups", i+1, 1);
//		String SC_DES_path = "(//span[text() = '"+SC_DES+"'])[1]";
//		common.value_help(data_Setups.input_field_3, SC_DES_path);
//		
//		boolean value = wait.until(ExpectedConditions.visibilityOf(Site_Service_Description)).isDisplayed();
//		System.out.println(value);
//		
//		String shortname = Excel_Utils.getcelldata(XLFILE, "Master Data", 35, 1);
//		data_Setups.input_field_4.sendKeys(shortname);
//		
//		boolean value_1 = wait.until(ExpectedConditions.visibilityOf(Service_category_Description)).isDisplayed();
//		System.out.println(value_1);
//		
//		boolean value_2 = wait.until(ExpectedConditions.visibilityOf(Service_category_Indicator)).isDisplayed();
//		System.out.println(value_2);
//		
//		boolean value_3 = wait.until(ExpectedConditions.visibilityOf(Service_category_Indicator_Description)).isDisplayed();
//		System.out.println(value_3);
//		k+=2;
//		}
		
	}
}
