package stepDefinitions;

import java.io.IOException;
import java.text.ParseException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import base.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.PatentDetailsPage;
import utils.DateUtility;
import utils.PropertyOperations;
import utils.WaitUtility;

public class PatentStepDef extends BaseTest {

	PatentDetailsPage details = new PatentDetailsPage(driver);
	String filingDate = "";
	String publicationDate = "";
	String grantDate = "";
	By searchBoxLocator = By.xpath("//*[@class='c-search flex fullWidth center-all']/input");
	By popupsLocator = By.xpath("//*[text()='I have read and agree to the terms']");
	By firstPatentLocator = By.xpath("//*[text()='PATENTS']/../../following-sibling::tbody/tr/td[3]/ul/li//div");
	By filingDateLocator = By.xpath("//*[contains(text(),'Filing date')]/../following-sibling::td");
	By publicationDateLocator = By.xpath("//*[contains(text(),'Publication date')]/../following-sibling::td");
	By grantDateLocator = By.xpath("//*[contains(text(),'Grant date')]/../following-sibling::td");

	@Given("I navigate to Pat-Informed")
	public void i_navigate_to_pat_informed() throws IOException {
		String urlValue = PropertyOperations.getPropertyValueByKey("urls");
		WaitUtility.implicitWait(driver, 10);
		driver.get(urlValue);
	}

	@When("I search for a patent with {string}")
	public void i_search_for_a_patent_with(String keyword) throws InterruptedException {
		WaitUtility.waitForVisibility(driver, searchBoxLocator, 10);
	/*used to get the input from Command line argument like:-"patentName" for the search keys or text*/
		String patentName = System.getProperty("patentName");
		details.searchPatent(patentName);
	/*used to get the input from feature file like:-"keyword" for the search keys or text*/
	    //details.searchPatent(keyword);
		WaitUtility.waitForVisibility(driver, popupsLocator, 10);
		details.closePops();
	}

	@When("I click on the first patent result")
	public void i_click_on_the_first_patent_result() throws InterruptedException {
		WaitUtility.waitForClickable(driver, firstPatentLocator, 10);
		details.clickOnFirstPatent();
	}

	@Then("I extract Filing, Publication and Grant dates")
	public void i_extract_filing_publication_and_grant_dates() {
		try {
			WebElement filing = WaitUtility.waitForVisibility(driver, filingDateLocator, 10);
			filingDate = filing.getText().substring(0, 10);
		} catch (Exception e) {
			filingDate = "";
		}

		try {
			WebElement publication = WaitUtility.waitForVisibility(driver, publicationDateLocator, 10);
			publicationDate = publication.getText().substring(0, 10);
		} catch (Exception e) {
			publicationDate = "";
		}

		try {
			WebElement grant = WaitUtility.waitForVisibility(driver, grantDateLocator, 10);
			grantDate = grant.getText().substring(0, 10);
		} catch (Exception e) {
			grantDate = "";
		}

		System.out.println("Filing date:- " + filingDate);
		System.out.println("Publication date:- " + publicationDate);
		System.out.println("Grant date:- " + grantDate);
	}

	@Then("I calculate and Verify the date differences")
	public void i_calculate_and_verify_the_date_differences() throws ParseException, InterruptedException {
		if (!publicationDate.isEmpty() && !grantDate.isEmpty()) {
			System.out.println("Difference between Publication and Grant date are:--> "
					+ DateUtility.calculateDifferenceBetweenDates(publicationDate, grantDate) + " days.");
			long days = DateUtility.calculateDifferenceBetweenDates(publicationDate, grantDate);
			DateUtility.convertIntoYearMonthsAndDays(days);
		}

		if (!publicationDate.isEmpty() && !filingDate.isEmpty()) {
			System.out.println("Difference between Publication and Filing date are:--> "
					+ DateUtility.calculateDifferenceBetweenDates(publicationDate, filingDate) + " days.");
			long days = DateUtility.calculateDifferenceBetweenDates(publicationDate, filingDate);
			DateUtility.convertIntoYearMonthsAndDays(days);
		}

		if (!grantDate.isEmpty() && !filingDate.isEmpty()) {
			System.out.println("Difference between Grant and Filing date are:--> "
					+ DateUtility.calculateDifferenceBetweenDates(grantDate, filingDate) + " days.");
			long days = DateUtility.calculateDifferenceBetweenDates(grantDate, filingDate);
			DateUtility.convertIntoYearMonthsAndDays(days);
		}
		
	}
}
