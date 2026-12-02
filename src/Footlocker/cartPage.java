package Footlocker;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class cartPage extends miniCart{
	public static void cartPageSetup()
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
	}
	public static void increaseQuantityCartPage(String productName) {

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	    wait.until(ExpectedConditions.presenceOfElementLocated(
	    	    By.xpath("//span[@data-ui-id='page-title-wrapper']")
	    	));

	    String productNameLower = productName.toLowerCase();
	    // Click increase quantity button
	    WebElement increaseBtn = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//a[contains(text(),'"+productNameLower+"')]/parent::strong/parent::div/parent::td/parent::tr/td/div/div/a[@title='Plus']")));
	    increaseBtn.click();

	    // Get individual price
	    String priceText = driver.findElement(By.xpath(
	    		"//a[contains(text(),'"+productNameLower+"')]/parent::strong/parent::div/parent::td/parent::tr/parent::tbody/tr/td[@class='col subtotal']/span/span/span[@class='price']")).getText();
	    int price = Integer.parseInt(priceText.replaceAll("[^0-9]", ""));
	    System.out.println("Price: " + price);
	    String subtotalText = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//span[@data-bind='text: getValue()']"))).getText();
	    int actualSubtotal = Integer.parseInt(subtotalText.replaceAll("[^0-9]", ""));
	    System.out.println("Actual Subtotal: " + actualSubtotal);

	    // Validation
	    if (price == actualSubtotal) {
	        System.out.println("Quantity Increased Successfully");
	    } else {
	        throw new AssertionError("Subtotal mismatch! Expected: " 
	                + price + " but got: " + actualSubtotal);
	    }
	}
	public static void decreaseQuantityCartPage(String productName) throws InterruptedException
	{
		Thread.sleep(4000);
		String productNameLower = productName.toLowerCase();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		 WebElement decreaseBtn = wait.until(ExpectedConditions.elementToBeClickable(
		            By.xpath("//a[contains(text(),'"+productNameLower+"')]/parent::strong/parent::div/parent::td/parent::tr/td/div/div/a[@title='Minus']")));
		    decreaseBtn.click();

		    // Get individual price
		    String priceText = driver.findElement(By.xpath(
		    		"//a[contains(text(),'"+productNameLower+"')]/parent::strong/parent::div/parent::td/parent::tr/parent::tbody/tr/td[@class='col subtotal']/span/span/span[@class='price']")).getText();
		    int price = Integer.parseInt(priceText.replaceAll("[^0-9]", ""));
		    System.out.println("Price: " + price);
		    String subtotalText = wait.until(ExpectedConditions.visibilityOfElementLocated(
		            By.xpath("//span[@data-bind='text: getValue()']"))).getText();
		    int actualSubtotal = Integer.parseInt(subtotalText.replaceAll("[^0-9]", ""));
		    System.out.println("Actual Subtotal: " + actualSubtotal);

		    // Validation
		    if (price == actualSubtotal) {
		        System.out.println("Quantity Decreased Successfully");
		    } else {
		        throw new AssertionError("Subtotal mismatch! Expected: " 
		                + price + " but got: " + actualSubtotal);
		    }		
	}
	public static void moveProductToWishList(String productName) throws InterruptedException
	{
		Thread.sleep(4000);
		String productNameLower = productName.toLowerCase();
		driver.findElement(By.xpath("//a[contains(text(),'"+productNameLower+"')]/parent::strong/parent::div/parent::td/parent::tr/parent::tbody/tr/td/div/a[@class='use-ajax action towishlist action-towishlist']")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		 wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@data-bind='html: $parent.prepareMessageForHtml(message.text)']")));
		 WebElement success = driver.findElement(By.xpath("//div[@data-bind='html: $parent.prepareMessageForHtml(message.text)']"));
		 String successmsg = success.getText();
		 String ExpectedsuccessMsg = productNameLower+"has been moved to your wish list.";
		 if(successmsg.equalsIgnoreCase(ExpectedsuccessMsg))
		 {
			 System.out.println("Product Moved to Wish list Successfully");
		 }
		 
	}
	public static void deleteProductFromCartPage(String productName) throws InterruptedException
	{
		Thread.sleep(4000);
		String productNameLower = productName.toLowerCase();
		driver.findElement(By.xpath("//a[contains(text(),'"+productNameLower+"')]/parent::strong/parent::div/parent::td/parent::tr/parent::tbody/tr/td/div/a[@title='Remove']")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		 wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//p[contains(text(),'You have no items in your shopping cart.')]")));
		 WebElement success = driver.findElement(By.xpath("//p[contains(text(),'You have no items in your shopping cart.')]"));
		 String successmsg = success.getText();
		 String ExpectedsuccessMsg = "You have no items in your shopping cart.";
		 if(successmsg.equalsIgnoreCase(ExpectedsuccessMsg))
		 {
			 System.out.println("Product Removed From Cart Successfully");
		 }
		}
	public static void applyCoupon(String Coupon) throws InterruptedException
	{
		Thread.sleep(4000);
		driver.findElement(By.xpath("//input[@id='coupon_code']")).sendKeys(Coupon);
		driver.findElement(By.xpath("//button[@value='Apply']")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		 wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@data-bind='html: $parent.prepareMessageForHtml(message.text)']")));
		 WebElement success = driver.findElement(By.xpath("//div[@data-bind='html: $parent.prepareMessageForHtml(message.text)']"));
		 String successmsg = success.getText();
		 System.out.println(successmsg);
		 String ExpectedsuccessMsg = "You used coupon code "+Coupon+".";
		 System.out.println(ExpectedsuccessMsg);
		 if(successmsg.equalsIgnoreCase(ExpectedsuccessMsg))
		 {
			 System.out.println("Coupon Code Applied Successfully");
		 }
		
	}
	public static void removeCoupon() throws InterruptedException
	{
		Thread.sleep(4000);
		driver.findElement(By.xpath("//button[@class='action cancel primary']")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		 wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@data-bind='html: $parent.prepareMessageForHtml(message.text)']")));
		 WebElement success = driver.findElement(By.xpath("//div[@data-bind='html: $parent.prepareMessageForHtml(message.text)']"));
		 String successmsg = success.getText();
		 String ExpectedsuccessMsg = "You canceled the coupon code.";
		 if(successmsg.equalsIgnoreCase(ExpectedsuccessMsg))
		 {
			 System.out.println("Coupon Code Removed Successfully");
		 }
		
	}


	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		setup();
		//	String PLPproductinformation = Seedsman seeds//Autoflowering#Alaskan Diesel Auto!3 Seeds;
			//String PLPproductinformation = "Men//Running#";
		login();
			String PLPproductinformation = "Men//Slides & Flip Flops#Classic Mega Crush Unisex Sandal - Bone!2!US M8W10";
			String product = categorySelection(PLPproductinformation);
			addToCart(product);
					String Product = ProductName(PLPproductinformation);
					cartPageSetup();
					increaseQuantityCartPage(Product);
					decreaseQuantityCartPage(Product);
					String coupon = "TESTCOUPON";
					applyCoupon(coupon);
					removeCoupon();
					moveProductToWishList(Product);				
					//String PLPproductinformation2 = "Men//Slides & Flip Flops#Hoka Hopara Unisex Walking Shoes - Black/Castlerock!2!US 8";
					String PLPproductinformation2 = "Men//Slides & Flip Flops#Classic Mega Crush Unisex Sandal - Bone!2!US M8W10";
					String product2 = categorySelection(PLPproductinformation2);
					addToCart(product2);
					String Product2 = ProductName(PLPproductinformation2);
					cartPageSetup();
					deleteProductFromCartPage(Product2);
					

	}

}
//a[contains(text(),'crocs spongebob classic unisex clog - banana')]/parent::strong/parent::div/parent::td/parent::tr/td/div/div/a[@title='Plus']
//a[contains(text(),'crocs spongebob classic unisex clog - banana')]/parent::strong/parent::div/parent::td/parent::tr/td/div/div/a[@title='Minus']
//a[contains(text(),'crocs spongebob classic unisex clog - banana')]/parent::strong/parent::div/parent::td/parent::tr/parent::tbody/tr/td/div/a[@title='Remove']
//a[contains(text(),'crocs spongebob classic unisex clog - banana')]/parent::strong/parent::div/parent::td/parent::tr/parent::tbody/tr/td/div/a[@class='use-ajax action towishlist action-towishlist']
//a[contains(text(),'crocs spongebob classic unisex clog - banana')]/parent::strong/parent::div/parent::td/parent::tr/parent::tbody/tr/td[@class='col subtotal']/span/span/span[@class='price']
//span[@data-bind='text: getValue()']
//div[@data-bind='html: $parent.prepareMessageForHtml(message.text)']