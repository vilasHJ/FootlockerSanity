package Footlocker;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class miniCart extends addToCart {
	public static void miniCartSetup() throws InterruptedException
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		 wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@class='counter qty']")));
		driver.findElement(By.xpath("//span[@class='counter qty']")).click();
		Thread.sleep(2000);
	}
	public static void increaseQuantity(String ProductName) throws InterruptedException
	{
		String productNameLower = ProductName.toLowerCase();
		driver.findElement(By.xpath("//a[contains(text(),'"+productNameLower+"')]/parent::strong/parent::div/div/div/button[@class='more']")).click();
		Thread.sleep(3000);
	String individualPrice = driver.findElement(By.xpath("//a[contains(text(),'"+productNameLower+"')]/parent::strong/parent::div/div/div/span/span/span/span[@class='price']")).getText();
	System.out.println(individualPrice);
	int price = Integer.parseInt(individualPrice.replaceAll("[^0-9]", ""));
	System.out.println(price);
	WebElement qtyElement = driver.findElement(By.xpath("//input[contains(@class,'cart-item-qty')]"));

	String qtyText = qtyElement.getAttribute("value");
	int Realqt = Integer.parseInt(qtyText);
	System.out.println(Realqt);
	int expectedSubTotal = price * Realqt;
	System.out.println(expectedSubTotal);
	String SubTotal = driver.findElement(By.xpath("//div[@class='subtotal']/div/span/span[@class='price']")).getText();
	int Total = Integer.parseInt(SubTotal.replaceAll("[^0-9]", ""));
	System.out.println(Total);
	if(expectedSubTotal==Total)
	{
		System.out.println("Qunatity Increased Successfully");
	}
	}
	public static void decreaseQuantity(String ProductName) throws InterruptedException
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		String productNameLower = ProductName.toLowerCase();
		driver.findElement(By.xpath("//a[contains(text(),'"+productNameLower+"')]/parent::strong/parent::div/div/div/button[@class='less']")).click();
		Thread.sleep(3000);
	String individualPrice = driver.findElement(By.xpath("//a[contains(text(),'"+productNameLower+"')]/parent::strong/parent::div/div/div/span/span/span/span[@class='price']")).getText();
	System.out.println(individualPrice);
	int price = Integer.parseInt(individualPrice.replaceAll("[^0-9]", ""));
	System.out.println(price);
	WebElement qtyElement = driver.findElement(By.xpath("//input[contains(@class,'cart-item-qty')]"));

	String qtyText = qtyElement.getAttribute("value");
	int Realqt = Integer.parseInt(qtyText);
	System.out.println(Realqt);
	int expectedSubTotal = price * Realqt;
	System.out.println(expectedSubTotal);
	String SubTotal = driver.findElement(By.xpath("//div[@class='subtotal']/div/span/span[@class='price']")).getText();
	int Total = Integer.parseInt(SubTotal.replaceAll("[^0-9]", ""));
	System.out.println(Total);
	if(expectedSubTotal==Total)
	{
		System.out.println("Qunatity decreased Successfully");
	}		
	}
	public static void deleteProductMiniCart(String ProductName) throws InterruptedException
	{
		String productNameLower = ProductName.toLowerCase();
		driver.findElement(By.xpath("//a[contains(text(),'"+productNameLower+"')]/parent::strong/parent::div/div/div/a[@title='Remove item']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@class='action-primary action-accept']")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		 wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@class='counter qty']")));
		 String successmsg = driver.findElement(By.xpath("//span[@class='counter qty']")).getText();
		 if(successmsg.equalsIgnoreCase("REMOVED SUCCESSFULLY"));
		 {
			 System.out.println("Product Removed From Cart Successfully");
		 }
		}
	public static void buyNowFromMiniCart()
	{
		driver.findElement(By.xpath("//button[@id='top-cart-btn-checkout']")).click();
		 try {
			 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
             wait.until(ExpectedConditions.presenceOfElementLocated(
 	                By.xpath("//div[@class='secure-checkout right-side']")));
             System.out.println("ab");
             String CurrentURL = driver.getCurrentUrl();
             System.out.println(CurrentURL);
             
             if (CurrentURL.contains("checkout")) {
                 System.out.println("✅ Product added successfully");
             }

         } catch (Exception e) {
             System.out.println("Cart update failed");
         }

	}

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		setup();
		//	String PLPproductinformation = Seedsman seeds//Autoflowering#Alaskan Diesel Auto!3 Seeds;
			//String PLPproductinformation = "Men//Running#";
			String PLPproductinformation = "Men//Slides & Flip Flops#Crocs Spongebob Classic Unisex Clog - Banana!1!US M5W7";
			String product = categorySelection(PLPproductinformation);
			addToCart(product);
					String Product = ProductName(PLPproductinformation);
					miniCartSetup();
					buyNowFromMiniCart();
				//	increaseQuantity(Product);
				//	decreaseQuantity(Product);
				//	deleteProductMiniCart(Product);
					

	}

}
