package com.step_definition;

import java.io.IOException;
import com.driver_factory.Driver_Factory;
import com.utils.Excel_Utils;

import io.cucumber.java.en.*;

public class Crms_Login_Steps {

	com.pages.Crms_Login_Page_Pom page = new com.pages.Crms_Login_Page_Pom(Driver_Factory.getdriver());
	String XLFILE = "C:/Users/Swami Reddy/eclipse-workspace/CRMS_PROJECT/CRMS_PROJECT/src/main/java/com/utils/validlogin.xlsx";

	@Given("User enter url in chrome browser")
	public void user_enter_url_in_chrome_browser() {
		Driver_Factory.getdriver().get("https://38a7979d-44bb-45da-b2b1-c2323d5bacad.abap-web.us10.hana.ondemand.com/ui#Shell-home");
	}

	@When("User enter email and click on continue")
	public void user_enter_email_and_click_on_continue() throws IOException {
		String email_id = Excel_Utils.getcelldata(XLFILE, "Login", 0, 1);
		page.emailid(email_id);
		page.contiuebtn();
	}

	@When("User enter password and click on continue")
	public void user_enter_password_and_click_on_continue() throws IOException {
		String password = Excel_Utils.getcelldata(XLFILE, "Login", 1, 1);
		page.password(password);
		page.contiuebtn();

	}

}
