package com.pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Crms_Login_Page_Pom {
	public WebDriver driver;
	WebDriverWait wait;

	public Crms_Login_Page_Pom(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@id='j_username']")
	WebElement Emailid;
	@FindBy(xpath = "//button[@id = 'logOnFormSubmit']")
	WebElement Continue_btn;
	@FindBy(xpath = "//input[@id='j_password']")
	WebElement Password;

	public void emailid(String email) {
		Emailid.sendKeys(email);
	}

	public void contiuebtn() {
		Continue_btn.click();
	}

	public void password(String password) {
		Password.sendKeys(password);
	}

}
