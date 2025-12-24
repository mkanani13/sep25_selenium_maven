package testscripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FirstTest {
	
	@Test
	public void loginTest() {
		System.out.println("STEP - Launch Chrome and navigate to hirecorrecto");
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		
		//FirefoxOptions fOptions = new FirefoxOptions();
		//fOptions.addPreference("dom.webnotifications.enabled", false);
		
		EdgeOptions edgeOptions = new EdgeOptions();
		options.addArguments("--disable-notifications");
		
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://staging.app.hirecorrecto.com");
		driver.manage().window().maximize();
		
		String title = driver.getTitle();
		System.out.println(title);
		System.out.println("VERIFY - HireCorrecto application title");
		Assert.assertEquals(title,"HireCorrecto");
		
		System.out.println("STEP - Enter Email");
		driver.findElement(By.id("outlined-adornment-email")).sendKeys("sep25.technocredits@gmail.com");
		System.out.println("STEP - Enter pswd");
		driver.findElement(By.xpath("//input[@placeholder='Enter Password']")).sendKeys("Pass@123");
		System.out.println("STEP - Click on login");
		driver.findElement(By.xpath("//button[text()='Login']")).click();
		
		System.out.println("VERIFY - Dashboard page is displayed");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // 500 ms
		WebElement dashboardElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Dashboard']")));
		
		int xPoint = dashboardElement.getLocation().x;
		int yPoint = dashboardElement.getLocation().y;
		System.out.println(xPoint + ":" + yPoint);
		
		boolean displayFlag = dashboardElement.isDisplayed();
		Assert.assertTrue(displayFlag);
	}
}
