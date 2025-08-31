package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BaseTest;

public class PatentDetailsPage extends BaseTest {
	WebDriver driver;

	public PatentDetailsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void searchPatent(String keyword) throws InterruptedException {
		searchBox.clear();
		searchBox.sendKeys(keyword);
	}

	public void closePops() throws InterruptedException {
		handlePopups.click();
	}

	public void clickOnFirstPatent() throws InterruptedException {
		firstResult.click();
	}

	/* Locaters */
	@FindBy(xpath = "//*[@class='c-search flex fullWidth center-all']/input")
	private WebElement searchBox;

	@FindBy(xpath = "//*[text()='I have read and agree to the terms']")
	private WebElement handlePopups;

	@FindBy(xpath = "//*[text()='PATENTS']/../../following-sibling::tbody/tr/td[3]/ul/li//div")
	private WebElement firstResult;
}
