package Footlocker;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class checkout extends cartPage {
	
public static void checkoutSetup()
{
	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    // Open mini cart
	    WebElement cartIcon = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//span[@class='counter qty']")));
	    cartIcon.click();

	    // Click view cart
	    WebElement viewCartBtn = wait.until(ExpectedConditions.elementToBeClickable(
	            By.id("btn-view-cart")));
	    viewCartBtn.click();
	    WebElement proceedToCheckouttBtn = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//span[contains(text(),'Proceed to Checkout')]")));
	    proceedToCheckouttBtn.click();
	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//strong[contains(text(),'Secure Checkout')]")));
}
public static void homePageSetup()
{
	driver.findElement(By.xpath("//a[@class='logo']")).click();
}
public static void checkoutValidation() throws InterruptedException
{
	Thread.sleep(2000);
	//driver.findElement(By.xpath("//input[@id='customer-email']")).sendKeys("vilas.hj@codilar.com");
	driver.findElement(By.xpath("//span[contains(text(),'Home Delivery')]")).click();
	try {
		Thread.sleep(2000);
	WebElement shippingAddress = 	driver.findElement(By.xpath("//div[@class='shipping-address-items-title']"));
	driver.findElement(By.xpath("//div[@class='shipping-address-items-title']")).click();
	Thread.sleep(2000);
	}
	catch(Exception ab)
	{
		WebElement firstName = driver.findElement(By.xpath("//input[@name='firstname']"));

		// Clear existing text
		firstName.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);

		// Enter new value
		firstName.sendKeys("Vilas");
		WebElement lasttName = driver.findElement(By.xpath("//input[@name='lastname']"));
		// Clear existing text
		lasttName.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);

		// Enter new value
		lasttName.sendKeys("Vilas");
		WebElement street = driver.findElement(By.xpath("//input[@placeholder='Street Address']"));
		street.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
		street.sendKeys("Updated Street");
		driver.findElement(By.xpath("//select[@name='region_id']")).click();
	    WebElement regionDropdown = driver.findElement(By.xpath("//select[@name='region_id']"));
		Select select = new Select(regionDropdown);
		select.selectByVisibleText("Bali");
		
		driver.findElement(By.xpath("//select[@placeholder='City']")).click();
		WebElement cityDropdown = driver.findElement(By.xpath("//select[@placeholder='City']"));
		Select select1 = new Select(cityDropdown);
		select1.selectByVisibleText("Amlapura");
		driver.findElement(By.xpath("//select[@name='custom_attributes[district_id]']")).click();
		WebElement districtDropdown = driver.findElement(By.xpath("//select[@name='custom_attributes[district_id]']"));
		Select select2 = new Select(districtDropdown);
		select2.selectByVisibleText("Amlapura");
		WebElement postCode = driver.findElement(By.name("postcode"));
		postCode.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
		postCode.sendKeys("89190");
		WebElement telePhone = driver.findElement(By.name("telephone"));
		telePhone.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
		telePhone.sendKeys("81998919901");
		Thread.sleep(2000);

	}
	
    JavascriptExecutor jse = (JavascriptExecutor) driver;
    jse.executeScript("window.scrollBy(0,800)");
    Thread.sleep(2000);
	driver.findElement(By.xpath("//span[contains(text(),'Regular Delivery')]")).click();
	Thread.sleep(2000);
	WebElement checkbox = driver.findElement(By.id("terms-agreement"));

	if (!checkbox.isSelected()) {
	    checkbox.click();
	    System.out.println("Checkbox was unchecked → now checked");
	} else {
	    System.out.println("Checkbox already checked → no action taken");
	}
	driver.findElement(By.xpath("//button[@class='button action continue primary']")).click();	
	Thread.sleep(2000);
}
public static void editShippingAddress() throws InterruptedException
{
	driver.findElement(By.xpath("//button[@data-bind='click: back']")).click();
	// First Name
	WebElement firstName = driver.findElement(By.name("firstname"));
	firstName.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
	firstName.sendKeys("Updated First Name");
	String updatedFirstName = firstName.getAttribute("value");

	// Last Name
	WebElement lastName = driver.findElement(By.name("lastname"));
	lastName.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
	lastName.sendKeys("Updated Last Name");
	String updatedLastName = lastName.getAttribute("value");

	// Street
	WebElement street = driver.findElement(By.xpath("//input[@placeholder='Street Address']"));
	street.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
	street.sendKeys("Updated Street");
	String updatedStreet = street.getAttribute("value");

	// Region (selected option)
	Select regionDropdown = new Select(driver.findElement(By.name("region_id")));
	regionDropdown.selectByVisibleText("Banten");
	String region = regionDropdown.getFirstSelectedOption().getText();

	// City
	Select cityDropdown = new Select(driver.findElement(By.xpath("//select[@placeholder='City']")));
	cityDropdown.selectByVisibleText("Kota Cilegon");
	String city = cityDropdown.getFirstSelectedOption().getText();

	// District
	Select districtDropdown = new Select(driver.findElement(By.name("custom_attributes[district_id]")));
	districtDropdown.selectByVisibleText("Gerogol");
	String district = districtDropdown.getFirstSelectedOption().getText();

	// Postcode
	WebElement postCode = driver.findElement(By.name("postcode"));
	postCode.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
	postCode.sendKeys("89190");
	String updatedPostCode = postCode.getAttribute("value");

	// Phone
	WebElement telePhone = driver.findElement(By.name("telephone"));
	telePhone.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
	telePhone.sendKeys("81998919901");
	String updatedTelephone = telePhone.getAttribute("value");
	
	String fullAddress =
	        updatedFirstName + " " + updatedLastName + "\n" +
	                updatedStreet + "\n" +
	                city + "/" + district + ", " + region + " " + updatedPostCode + "\n" +
	                "Indonesia\n" +
	                updatedTelephone;

	        System.out.println(fullAddress);
	Thread.sleep(2000);

    JavascriptExecutor jse = (JavascriptExecutor) driver;
    jse.executeScript("window.scrollBy(0,800)");
    Thread.sleep(2000);
	driver.findElement(By.xpath("//span[contains(text(),'Regular Delivery')]")).click();
	Thread.sleep(2000);
	//driver.findElement(By.xpath("//input[@id='terms-agreement']")).click();
	driver.findElement(By.xpath("//button[@class='button action continue primary']")).click();	
	Thread.sleep(2000);
	String NewshippingAddress =  driver.findElement(By.xpath("//div[@class='ship-to']//div[@class='shipping-information-content']")).getText();
	if(NewshippingAddress.contains(fullAddress))
	{
		System.out.println("Address Updated Successfully");
	}
	
}
	public static void editShippingMethod() throws InterruptedException
	{
		driver.findElement(By.xpath("//button[@data-bind='click: backToShippingMethod']")).click();
		String newShippingMethod = "Sicepat";
		driver.findElement(By.xpath("//span[contains(text(),'Sicepat')]")).click();
		 JavascriptExecutor jse = (JavascriptExecutor) driver;
		    jse.executeScript("window.scrollBy(0,800)");
		    Thread.sleep(2000);
	//	driver.findElement(By.xpath("//input[@id='terms-agreement']")).click();
		driver.findElement(By.xpath("//button[@class='button action continue primary']")).click();	
		Thread.sleep(2000);
		
	   String updatedShippingMethod =   driver.findElement(By.xpath("//div[@class='shipping-information-content']//span[@class='value']")).getText();
	   if(updatedShippingMethod.contains(newShippingMethod))
	   {
		   System.out.println("Shipping Method Updated Successfully");
	   }
	}
	public static void applyCouponCodeCheckout(String coupon)
	{
		driver.findElement(By.xpath("//input[@id='discount-code']")).sendKeys(coupon);
		driver.findElement(By.xpath("//button[@value='Apply']")).click();
		  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		    wait.until(ExpectedConditions.presenceOfElementLocated(
		    	    By.xpath("//div[@data-ui-id='checkout-cart-validationmessages-message-success']")));
		String successMsg =    driver.findElement(By.xpath("//div[@data-ui-id='checkout-cart-validationmessages-message-success']")).getText();
		String expectedSuccessMsg = "Your coupon was successfully applied.";
		if(successMsg.equalsIgnoreCase(successMsg))
		{
			System.out.println("Coupon code applied successfully at checkout");
		}
		}
	public static void removeCouponCodeCheckout() throws InterruptedException
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	  //  wait.until(ExpectedConditions.presenceOfElementLocated(
	  //  	    By.xpath("//button[@value='Cancel']")));
		Thread.sleep(5000);
		driver.findElement(By.xpath("//button[@value='Cancel']")).click();
	//	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	    wait.until(ExpectedConditions.presenceOfElementLocated(
	    	    By.xpath("//div[@data-ui-id='checkout-cart-validationmessages-message-success']")));
	String successMsg =    driver.findElement(By.xpath("//div[@data-ui-id='checkout-cart-validationmessages-message-success']")).getText();
	String expectedSuccessMsg = "Your coupon was successfully removed.";
	if(successMsg.equalsIgnoreCase(successMsg))
	{
		System.out.println("Coupon code removed successfully at checkout");
	}
		
	}
	public static void orderPlacing(String Payment) throws InterruptedException
	{
		Thread.sleep(3000);
		if (Payment.equalsIgnoreCase("Virtual Account BCA") ||
			    Payment.equalsIgnoreCase("BCA Virtual Account") ||
			    Payment.equalsIgnoreCase("Midtrans Mandiri VA"))
		{
		driver.findElement(By.xpath("//input[@id='virtualListCheck']")).click();
		List<WebElement> paymentMethods = driver.findElements(By.xpath("//span[@data-bind='text: getTitle()']"));
		for(int i=0;i<paymentMethods.size();i++)
		{
			String currentPayment = paymentMethods.get(i).getText();
			if(currentPayment.equalsIgnoreCase(Payment))
			{
				paymentMethods.get(i).click();
				break;
			}
		}
	//	driver.findElement(By.xpath("//span[contains(text(),'"+Payment+"')]")).click();
		 JavascriptExecutor jse = (JavascriptExecutor) driver;
		    jse.executeScript("window.scrollBy(0,800)");
		    Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='checkout_consent']")).click();
		driver.findElement(By.xpath("//button[@class='action primary custom-placeorder-button']")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
	    wait.until(ExpectedConditions.presenceOfElementLocated(
	    	    By.xpath("//span[@data-ui-id='page-title-wrapper']")));
	    String ordersuccessmsg = driver.findElement(By.xpath("//span[@data-ui-id='page-title-wrapper']")).getText();
	    String orderId = driver.findElement(By.xpath("//div[@class='column-success success-right-align order-num']")).getText();
	    if(ordersuccessmsg.equalsIgnoreCase("YOUR ORDER HAS BEEN CREATED!"))
	    {
	    	System.out.println("Order placed Successfully Using "+Payment+" method and the order id is "+orderId+"");
	    	try {
	    		driver.findElement(By.xpath("//button[@class='intercept-close']")).click();
	    	}
	    		catch(Exception aa)
	    		{
	    			
	    		}
	    	}
	    }
		
		if(Payment.equalsIgnoreCase("Doku Credit Card"))
		{
			List<WebElement> paymentMethods = driver.findElements(By.xpath("//span[@data-bind='text: getTitle()']"));
			for(int i=0;i<paymentMethods.size();i++)
			{
				String currentPayment = paymentMethods.get(i).getText();
				if(currentPayment.equalsIgnoreCase("Doku Credit Card"))
				{
					paymentMethods.get(i).click();
					break;
				}
			}
		 JavascriptExecutor jse = (JavascriptExecutor) driver;
		    jse.executeScript("window.scrollBy(0,800)");
		    Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@id='checkout_consent']")).click();
		driver.findElement(By.xpath("//button[@class='action primary custom-placeorder-button']")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	    wait.until(ExpectedConditions.presenceOfElementLocated(
	    	    By.xpath("//a[@id='CC-LANG']")));
	    WebElement ccNum = driver.findElement(By.id("CCNUM"));
	    ccNum.click();
	    ccNum.clear();

	    String card = "4111111111111111";

	    for (char c : card.toCharArray()) {
	        ccNum.sendKeys(String.valueOf(c));
	        Thread.sleep(120); // increase delay (important!)
	    }
	 // Switch to first iframe (usually card number)
	    WebElement ccExp = driver.findElement(By.id("CCEXP"));
	    ccExp.click();
	    ccExp.clear();

	    String exp = "1030"; // NOT 10/30

	    for (char c : exp.toCharArray()) {
	        ccExp.sendKeys(String.valueOf(c));
	        Thread.sleep(120);
	    }
	    driver.findElement(By.xpath("//input[@id='CVV2']")).sendKeys("123");
	    WebElement cardholdername = driver.findElement(By.name("CC_NAME"));
	    cardholdername.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
	    cardholdername.sendKeys("Vilas");
	    WebElement email = driver.findElement(By.name("EMAIL"));
	    email.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
	    email.sendKeys("vilas.hj@codilar.com");
	    WebElement phone = driver.findElement(By.name("MOBILEPHONE"));
	    phone.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
	    phone.sendKeys("899191999");
	    driver.findElement(By.xpath("//input[@type='submit']")).click();
	    wait.until(ExpectedConditions.presenceOfElementLocated(
	    	    By.xpath("//font[@color='#FF0000']")));
	    String otp = driver.findElement(By.xpath("//font[@color='#FF0000']")).getText();
	    driver.findElement(By.xpath("//input[@name='otp']")).sendKeys(otp);
	    driver.findElement(By.xpath("//input[@value='SUBMIT']")).click();
	    wait.until(ExpectedConditions.presenceOfElementLocated(
	    	    By.xpath("//div[@class='fleft text-notif-result']")));
	    driver.findElement(By.xpath("//input[@class='default-btn font-reg']")).click();
	    wait.until(ExpectedConditions.presenceOfElementLocated(
	    	    By.xpath("//span[@data-ui-id='page-title-wrapper']")));
	    String ordersuccessmsg = driver.findElement(By.xpath("//span[@data-ui-id='page-title-wrapper']")).getText();
	    String orderId = driver.findElement(By.xpath("//div[@class='column-success success-right-align order-num']")).getText();
	    if(ordersuccessmsg.equalsIgnoreCase("YOUR ORDER HAS BEEN CONFIRMED!"))
	    {
	    	System.out.println("Order placed Successfully Using "+Payment+" method and the order id is "+orderId+"");
	    	try {
	    		driver.findElement(By.xpath("//button[@class='intercept-close']")).click();
	    	}
	    		catch(Exception aa)
	    		{
	    			
	    		}
	    	}
	    }
	    	
		if(Payment.equalsIgnoreCase("Credit Card"))
		{
			List<WebElement> paymentMethods = driver.findElements(By.xpath("//span[@data-bind='text: getTitle()']"));
			for(int i=0;i<paymentMethods.size();i++)
			{
				String currentPayment = paymentMethods.get(i).getText();
				if(currentPayment.equalsIgnoreCase("Credit Card"))
				{
					paymentMethods.get(i).click();
					break;
				}
			}
		//driver.findElement(By.xpath("//span[contains(text(),'"+Payment+"')]")).click();
		driver.findElement(By.xpath("//input[@id='midtranscc_cc_number']")).sendKeys("4111111111111111");
		Thread.sleep(2000);
		WebElement expiryMonthDropdown = driver.findElement(By.xpath("//select[@id='midtranscc_expiration']"));
		expiryMonthDropdown.click();
		Select select = new Select(expiryMonthDropdown);
		select.selectByVisibleText("04 - April");
		WebElement expiryYearDropdown = driver.findElement(By.xpath("//select[@id='midtranscc_expiration_yr']"));
		expiryYearDropdown.click();
		Select select1 = new Select(expiryYearDropdown);
		select1.selectByVisibleText("2030");
		driver.findElement(By.xpath("//input[@id='midtranscc_cc_cid']")).sendKeys("123");
		driver.findElement(By.xpath("//input[@id='checkout_consent']")).click();
		driver.findElement(By.xpath("//button[@class='action primary custom-placeorder-button']")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		// Switch to iframe
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(
		    By.cssSelector("iframe.featherlight-inner")
		));

		// Enter OTP
		wait.until(ExpectedConditions.visibilityOfElementLocated(
		    By.xpath("//input[@type='password']")
		)).sendKeys("112233");

		// Click OK
		wait.until(ExpectedConditions.elementToBeClickable(
		    By.xpath("//button[contains(text(),'OK')]")
		)).click();

		// Wait until iframe disappears
		wait.until(ExpectedConditions.invisibilityOfElementLocated(
		    By.cssSelector("iframe.featherlight-inner")
		));

		// Back to main page
		driver.switchTo().defaultContent();
			    String ordersuccessmsg = driver.findElement(By.xpath("//span[@data-ui-id='page-title-wrapper']")).getText();
			    String orderId = driver.findElement(By.xpath("//div[@class='column-success success-right-align order-num']")).getText();
			    if(ordersuccessmsg.equalsIgnoreCase("YOUR ORDER HAS BEEN CREATED!"))
			    {
			    	System.out.println("Order placed Successfully Using "+Payment+" method and the order id is "+orderId+"");
			    	try {
			    		driver.findElement(By.xpath("//button[@class='intercept-close']")).click();
			    	}
			    		catch(Exception aa)
			    		{
			    			
			    		}
			    	}
			    }
		
		}
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		setup();
		//	String PLPproductinformation = Seedsman seeds//Autoflowering#Alaskan Diesel Auto!3 Seeds;
			//String PLPproductinformation = "Men//Running#";
		login();
			String PLPproductinformation = "Men//Slides & Flip Flops#Crocs Spongebob Classic Unisex Clog - Banana!1!US M5W7";
			String product = categorySelection(PLPproductinformation);
			addToCart(product);
					String Product = ProductName(PLPproductinformation);
					checkoutSetup();
					checkoutValidation();
					editShippingAddress();
					editShippingMethod();
					String coupon = "TESTCOUPON";
					applyCouponCodeCheckout(coupon);
					removeCouponCodeCheckout();
					String paymentMethod = "Credit Card";
					orderPlacing(paymentMethod);
					

	}

}
//input[@id='customer-email']
//span[contains(text(),'Home Delivery')]
//input[@name='firstname']
//input[@name='lastname']
//input[@placeholder='Street Address']
//select[@name='region_id']
//WebElement genderDropdown = driver.findElement(By.id("gender"));
//Select select = new Select(genderDropdown);
//select.selectByVisibleText("Male");
//select[@placeholder='City']
//select[@name='custom_attributes[district_id]']
//input[@name='postcode']
//input[@name='telephone']
//span[contains(text(),'Regular Delivery')]
//input[@id='terms-agreement']
//button[@class='button action continue primary']
//div[@class='ship-to']//div[@class='shipping-information-content']
//font[@color='#FF0000']
//input[@name='otp']
//input[@value='SUBMIT']
//div[@class='fleft text-notif-result']
//input[@class='default-btn font-reg']
//h1[contains(text(),'Issuing Bank')]
//input[@id='otp']
//button[@class='btn btn-sm btn-success']
//div[@class='shipping-address-items-title']