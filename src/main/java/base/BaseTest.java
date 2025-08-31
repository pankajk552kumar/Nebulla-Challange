package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	public static WebDriver driver;

	/*
	 * This method is for launching chrome browser in Incognito mode
	 */
	public static void launchBrowser() {
		WebDriverManager.chromedriver().setup();

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");

		driver = new ChromeDriver(options);
		driver.manage().window().maximize();
	}

	/*
	 * This method is for closing all the opened browser
	 */
	public static void closeBrowser() {
		if (driver != null) {
			driver.quit();
		}
	}
}
