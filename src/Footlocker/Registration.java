package Footlocker;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Registration {
	static WebDriver  driver;
	public static void Registration() throws InterruptedException
	{
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		 driver.findElement(By.xpath("//a[contains(@class,'custom-account-link')]")).click();

	        Thread.sleep(3000);

	        String name = randomeString();
	        String email = randomeString() + "@gmail.com";
	        String phone = "8" + randomNumber();
	        String password = randomAlphanumeric();

	        driver.findElement(By.id("firstname")).sendKeys(name);
	        driver.findElement(By.id("lastname")).sendKeys(name);
	        driver.findElement(By.id("dob")).sendKeys("11/04/1997");

	        WebElement genderDropdown = driver.findElement(By.id("gender"));
	        Select select = new Select(genderDropdown);
	        select.selectByVisibleText("Male");

	        driver.findElement(By.id("customer_telephone")).sendKeys(phone);
	        driver.findElement(By.id("email_address")).sendKeys(email);
	        driver.findElement(By.id("password")).sendKeys(password);
	        driver.findElement(By.id("password-confirmation")).sendKeys(password);
	        try {
	        driver.findElement(By.id("signup_subscription_consent")).click();
	        }
	        catch(Exception am)
	        {
	        	
	        }
	        
	        driver.findElement(By.xpath("//button[contains(@class,'submit primary')]")).click();
	        wait.until(ExpectedConditions.presenceOfElementLocated(
 	                By.xpath("//div[@data-bind='html: $parent.prepareMessageForHtml(message.text)']")));
	        String SuccessMsg = driver.findElement(By.xpath("//div[@data-bind='html: $parent.prepareMessageForHtml(message.text)']")).getText();
	        if(SuccessMsg.equalsIgnoreCase("Thank you for registering with Footlocker."))
	        {
	        	System.out.println("Account Created Successfully");
	        }
	       
	}
	public static void emailVerificationBackend() throws InterruptedException
	{
		 String tab1 = driver.getWindowHandle();
	        driver.switchTo().newWindow(WindowType.TAB);
	        String tab2 = driver.getWindowHandle();

	        driver.get("https://bo-aws-staging.footlocker.id/61ccb696986954abbe14bce266a373a7/admin/");
	        driver.manage().window().maximize();

	        Thread.sleep(2000);

	        driver.findElement(By.id("username")).sendKeys("Vilas");
	        driver.findElement(By.id("login")).sendKeys("Test@123");
	        driver.findElement(By.xpath("//button[contains(@class,'action-login')]")).click();

	        Thread.sleep(4000);

	        JavascriptExecutor jse = (JavascriptExecutor) driver;
	        jse.executeScript("window.scrollBy(0,300)");

	        driver.findElement(By.xpath("//li[@data-ui-id='menu-magento-reports-report']")).click();
	        jse.executeScript("window.scrollBy(0,-100)");

	        Thread.sleep(2000);

	        driver.findElement(By.xpath("//li[@data-ui-id='menu-amasty-smtp-reports-sent']")).click();

	        Thread.sleep(8000);

	        driver.findElement(By.xpath("//a[contains(@class,'action-menu-item')]")).click();
	        driver.findElement(By.xpath("//span[contains(text(),'Confirm Your Account')]")).click();
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	        wait.until(d -> d.getWindowHandles().size() == 3);

	        List<String> tabs = new ArrayList<>(driver.getWindowHandles());

	        String tab3 = tabs.stream()
	                .filter(handle -> !handle.equals(tab1) && !handle.equals(tab2))
	                .findFirst()
	                .get();

	        driver.switchTo().window(tab3);

	        String successMessage = driver.findElement(
	                By.xpath("//div[contains(text(),'Thank you for registering with Footlocker.')]"))
	                .getText();

	        System.out.println("Success Message: " + successMessage);
	        driver.close();
	        driver.switchTo().window(tab2);
	        driver.close();
	        driver.switchTo().window(tab1);
	        driver.navigate().refresh();	
	}
	public static String randomeString()
	{
		String GeneratedString = RandomStringUtils.randomAlphabetic(5);
		return GeneratedString;	
	}
	public static String randomNumber() {
	    String generatedNumber = RandomStringUtils.randomNumeric(9);
	    return generatedNumber;
	}
	public static String randomAlphanumeric()
	{
		String GeneratedString = RandomStringUtils.randomAlphabetic(7);
		String GenerateNumber = RandomStringUtils.randomNumeric(7);
		return GeneratedString+GenerateNumber;		
	}
	public static void setup() throws InterruptedException
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Webdriver\\chromedriver.exe");
		driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.get("https://aws-staging.footlocker.id/");
		//driver.get("https://aws-staging.footlocker.my/");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		try {
		    // Handle newsletter popup (if present)
		    By newsletterClose = By.xpath("//aside[contains(@class,'popup-newsletter')]//button");

		    wait.until(ExpectedConditions.visibilityOfElementLocated(newsletterClose));
		    wait.until(ExpectedConditions.elementToBeClickable(newsletterClose)).click();

		} catch (Exception e) {
		    System.out.println("Newsletter popup not present");
		}

		try {
		    // قبول cookies
		    By cookieBtn = By.xpath("//button[contains(@class,'amgdprcookie-button')]");
		    wait.until(ExpectedConditions.elementToBeClickable(cookieBtn)).click();

		} catch (Exception e) {
		    System.out.println("Cookie popup not present");
		}

		// Language switch
		try {
		By langDropdown = By.xpath("//div[contains(@class,'custom-dropdown-switcher')]");
		wait.until(ExpectedConditions.elementToBeClickable(langDropdown)).click();

		By langOption = By.xpath("//div[@id='switcher-language']//li[1]");
		wait.until(ExpectedConditions.elementToBeClickable(langOption)).click();
		}
		catch(Exception an)
		{
			
	   }
	}
	public static void login() throws InterruptedException
	{
		 driver.findElement(By.xpath("//a[contains(@class,'custom-account-link')]")).click();

	        Thread.sleep(3000);
	        driver.findElement(By.xpath("//input[@name='login[username]']")).sendKeys("vilas.hj@codilar.com");
	        driver.findElement(By.xpath("//input[@name='login[password]']")).sendKeys("Test@123");
	        driver.findElement(By.xpath("//button[@class='action login primary']")).click();
	}

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
	
		setup();
		Registration();
		emailVerificationBackend();
	       
	}
}
//Thank you for registering with Footlocker.