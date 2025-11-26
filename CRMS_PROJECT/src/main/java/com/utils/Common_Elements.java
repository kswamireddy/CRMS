package com.utils;

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Common_Elements {
	WebDriver driver;
	WebDriverWait wait;

	public Common_Elements(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	}

	String XLFILE = "C:/Users/Swami Reddy/eclipse-workspace/CRMS_PROJECT/CRMS_PROJECT/src/main/java/com/utils/validlogin.xlsx";

//  								***		COUNTRY VALUE HELP		***

	public void country_value(WebElement input_1, WebElement search, WebElement go)
			throws IOException, InterruptedException {
		wait.until(ExpectedConditions.visibilityOf(input_1));
		input_1.click();
		String Country = Excel_Utils.getcelldata(XLFILE, "DataSetups", 0, 1);
		System.out.println(Country);
		search.sendKeys(Country); // search
		wait.until(ExpectedConditions.visibilityOf(go));
		go.click();
		Thread.sleep(5000);
		WebElement Country_value = driver.findElement(By.xpath("//span[text() = '" + Country + "']")); // To read the
																										// data from
																										// excel and
																										// store value
																										// WebElement
		wait.until(ExpectedConditions.visibilityOf(Country_value));
		Country_value.click();
		Thread.sleep(2000);
	}
//  								***		REGION VALUE HELP		***

	public void region_value(WebElement input_2, WebElement search, WebElement go)
			throws IOException, InterruptedException {
		wait.until(ExpectedConditions.visibilityOf(input_2));
		input_2.click();
		String Region = Excel_Utils.getcelldata(XLFILE, "DataSetups", 1, 1);
		System.out.println(Region);
		search.sendKeys(Region);
		go.click();
		Thread.sleep(2000);
		WebElement Region_value = driver.findElement(By.xpath("//span[text() = '" + Region + "']"));
		wait.until(ExpectedConditions.visibilityOf(Region_value));
		Region_value.click();
		Thread.sleep(2000);
	}

	// *** ACTIVE TOOGLE SWITCH ***
	public void toogle_switch_status(WebElement Ok_button, String Active_Switch, String InActiveswitch)
			throws IOException, InterruptedException {
		Thread.sleep(2000);
		WebElement Active_toogle_Switch = driver.findElement(By.xpath(Active_Switch));
		wait.until(ExpectedConditions.visibilityOf(Active_toogle_Switch));
		if (Active_toogle_Switch.isDisplayed()) {
			Thread.sleep(2000);
			wait.until(ExpectedConditions.visibilityOf(Active_toogle_Switch)).click();
			wait.until(ExpectedConditions.visibilityOf(Ok_button)).click();
		}

		WebElement Inactive_toogle_Switch = driver.findElement(By.xpath(InActiveswitch));
		wait.until(ExpectedConditions.visibilityOf(Inactive_toogle_Switch));
		if (Inactive_toogle_Switch.isDisplayed()) {
			wait.until(ExpectedConditions.visibilityOf(Active_toogle_Switch)).click();
			wait.until(ExpectedConditions.visibilityOf(Ok_button)).click();
		}
	}

//											***		 DATE PICKER 	***
	public void date_picker(int index, int days, int index_1) throws InterruptedException {
		WebElement date = driver.findElement(By
				.xpath("(//div[@class='sapMInputBaseIconContainer']//span[@aria-label='Open Picker'])[" + index + "]"));
		System.out.println(date);
		// if (date.isDisplayed()) {
		wait.until(ExpectedConditions.visibilityOf(date)).click();
		// }

		// Get current system date and add 10 days
		LocalDate futureDate = LocalDate.now().plusDays(days);

		// Format the future date as yyyyMMdd (e.g., 20250523)
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
		String formattedDate = futureDate.format(formatter);
		System.out.println(formattedDate);

		WebElement date_value = driver
				.findElement(By.xpath("(//div[@data-sap-day= '" + formattedDate + "'])[" + index_1 + "]"));
		wait.until(ExpectedConditions.visibilityOf(date_value)).click();
	}

// 											***		FOR SINGLE DROPDOWN HANDLE 		***

	public void department_value(WebElement department, String path, String Value) throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(department)).click();
		Thread.sleep(1000);
		List<WebElement> department_value = driver.findElements(By.xpath(path));
		for (WebElement item : department_value) {
			System.out.println(item.getText());
			if (item.getText().equals(Value)) {
				wait.until(ExpectedConditions.elementToBeClickable(item)).click();
				break;
			}
		}
	}

// 								***		 VALUE HELP 	***

	public void value_help(WebElement input, String path) throws InterruptedException {
		wait.until(ExpectedConditions.elementToBeClickable(input)).click();
		Thread.sleep(1000);
		WebElement value_help = driver.findElement(By.xpath(path));
		wait.until(ExpectedConditions.visibilityOf(value_help)).click();
	}

//									***		MULTIPLE DROPDOWN HANDLE 	***

	public void Multiple_data(WebElement add, WebElement department, WebElement Input_1, WebElement Input_2,
			WebElement savebtn, int a, int b, int c) throws InterruptedException, IOException {
		int j = a;
		for (int i = 1; i <= b; i++) {
			wait.until(ExpectedConditions.elementToBeClickable(add)).click();
			String value_1 = Excel_Utils.getcelldata(XLFILE, "DataSetups", j, 1);
			String value_2 = Excel_Utils.getcelldata(XLFILE, "DataSetups", j + 1, 1);
			Thread.sleep(2000);
			Input_1.sendKeys(value_1);
			Input_2.sendKeys(value_2);
			wait.until(ExpectedConditions.elementToBeClickable(department)).click();
			WebElement drop_dwn_value = driver.findElement(By.xpath("//li[@aria-posinset='" + i + "']"));
			wait.until(ExpectedConditions.elementToBeClickable(drop_dwn_value)).click();
			wait.until(ExpectedConditions.elementToBeClickable(savebtn)).click();
			Thread.sleep(2000);
			j += c;
		}
	}

	// *** JAVASCRIPT EXECUTOR ***

	public void Scroll_Page_click(String path) {
		WebElement element = driver.findElement(By.xpath(path)); // or any locator
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
		wait.until(ExpectedConditions.visibilityOf(element)).click();
	}

	// *** JAVASCRIPT EXECUTOR SCROLL VIEW ***

	public void Scroll_view(String xpath_value) {
		WebElement element = driver.findElement(By.xpath(xpath_value)); // or any locator
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
		System.out.println(element.isDisplayed());
	}

}
