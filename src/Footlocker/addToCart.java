package Footlocker;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class addToCart extends Registration {
	public static String categorySelection(String productInfo) throws InterruptedException
	{
		String productinformation[] = productInfo.split("#");
		String category = productinformation[0];
	    String product = productinformation[1];
		Thread.sleep(2000);
		try 
		{
		String categories[] = category.split("//") ;
		String Maincategory = categories[0];
		String Subcategory = categories[1];
		System.out.println(Maincategory);
		System.out.println(Subcategory);
		Actions actions = new Actions(driver);
		WebElement Level1category =driver.findElement(By.xpath("//span[contains(text(),'"+Maincategory+"')]"));
		actions.moveToElement(Level1category).perform();
		driver.findElement(By.xpath("//span[contains(text(),'"+Subcategory+"')]")).click();
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			driver.findElement(By.xpath("//span[contains(text(),'"+category+"')]")).click();
		}
		catch(NoSuchElementException e2)
		{
			System.out.println("Invalid category or subcategory");
		}
		return product;
	}
	public static String ProductName(String requiredproductname) throws InterruptedException 
	{
		String productinformation[] = requiredproductname.split("#");
		String category = productinformation[0];
	String product = productinformation[1];
		 String products[] = product.split("!");
	      String  productname = products[0];
		return productname;
		
	}
	public static void addToCart(String requiredproductname) throws InterruptedException {

	    String productname = null;
	    String quantity = null;
	    int Quantity1 = 0;
	    String configtype = null;

	    try {
	        String products[] = requiredproductname.split("!");
	        productname = products[0];
	        quantity = products[1];
	        Quantity1 = Integer.parseInt(quantity);
	        configtype = products.length > 2 ? products[2] : null;
	    } catch (Exception e) {
	        String products[] = requiredproductname.split("!");
	        productname = products[0];
	        quantity = products[1];
	        Quantity1 = Integer.parseInt(quantity);
	    }

	    JavascriptExecutor jse = (JavascriptExecutor) driver;
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    while (true) {

	        Thread.sleep(2000);
	        jse.executeScript("window.scrollBy(0,1500)");

	        wait.until(ExpectedConditions.presenceOfElementLocated(
	                By.xpath("//a[@class='product-item-link']")));

	        List<WebElement> productsList =
	                driver.findElements(By.xpath("//a[@class='product-item-link']"));

	        for (int i = 0; i < productsList.size(); i++) {

	            try {

	                // 🔥 RE-FETCH to avoid stale element
	                List<WebElement> freshList =
	                        driver.findElements(By.xpath("//a[@class='product-item-link']"));

	                WebElement productElement = freshList.get(i);

	                String productname1 = productElement.getText().trim();

	                if (productname1.equalsIgnoreCase(productname)) {

	                    String parentId = driver.getWindowHandle();

	                    new Actions(driver)
	                            .keyDown(Keys.CONTROL)
	                            .click(productElement)
	                            .keyUp(Keys.CONTROL)
	                            .perform();

	                    // switch tab safely
	                    for (String win : driver.getWindowHandles()) {
	                        if (!win.equals(parentId)) {
	                            driver.switchTo().window(win);
	                            break;
	                        }
	                    }

	                    Thread.sleep(3000);

	                    // ================= CONFIG =================
	                    try {
	                        if (configtype != null) {

	                            List<WebElement> sizeList =
	                                    driver.findElements(By.xpath("//div[@option-label]"));

	                            for (WebElement size : sizeList) {
	                                if (size.getText().equalsIgnoreCase(configtype)) {
	                                    size.click();
	                                    break;
	                                }
	                            }
	                        }
	                    } catch (Exception e) {
	                        System.out.println("Config not available");
	                    }

	                    // ================= QUANTITY =================
	                    try {
	                        jse.executeScript("window.scrollBy(0,500)");

	                        WebElement qtyElement = driver.findElement(By.id("qty"));

	                        if (qtyElement.getTagName().equalsIgnoreCase("select")) {
	                            new Select(qtyElement)
	                                    .selectByValue(String.valueOf(Quantity1));
	                        } else {
	                            qtyElement.click();
	                            qtyElement.sendKeys(Keys.CONTROL + "a");
	                            qtyElement.sendKeys(Keys.DELETE);
	                            qtyElement.sendKeys(String.valueOf(Quantity1));
	                        }

	                    } catch (Exception e) {
	                        System.out.println("Quantity selection failed");
	                    }

	                    // ================= ADD TO CART =================
	                    String beforeCart = driver.findElement(
	                            By.xpath("//span[@class='counter-number']")).getText();

	                    driver.findElement(By.id("product-addtocart-button")).click();

	                    // wait cart update
	                    try {
	                        WebDriverWait waitCart = new WebDriverWait(driver, Duration.ofSeconds(10));

	                        boolean updated = waitCart.until(d -> {
	                            String after = d.findElement(
	                                    By.xpath("//span[@class='counter-number']")).getText();
	                            return !after.equals(beforeCart);
	                        });

	                        if (updated) {
	                            System.out.println("✅ Product added successfully");

	                            driver.close();
	                            driver.switchTo().window(parentId);

	                            driver.navigate().refresh();
	                            return;
	                        }

	                    } catch (Exception e) {
	                        System.out.println("Cart update failed");
	                    }

	                    // fallback success message
	                    try {
	                        wait.until(ExpectedConditions.visibilityOfElementLocated(
	                                By.xpath("//div[contains(@class,'message-success')]")));

	                        System.out.println("✅ Product added (message detected)");

	                        driver.close();
	                        driver.switchTo().window(parentId);

	                        return;

	                    } catch (Exception e) {
	                        System.out.println("No success message");
	                    }

	                    driver.close();
	                    driver.switchTo().window(parentId);

	                    return;
	                }

	            } catch (StaleElementReferenceException e) {
	                i--; // retry same index
	            }
	        }

	        // ================= PAGINATION =================
	        try {
	            WebElement next = driver.findElement(
	                    By.xpath("//a[@class='action next']"));

	            if (next.isDisplayed() && next.isEnabled()) {
	                next.click();
	                Thread.sleep(5000);
	            } else {
	                break;
	            }

	        } catch (Exception e) {
	            break;
	        }
	    }
	}
	public static void buyNow(String requiredproductname) throws InterruptedException
	{
		String productname = null;
	    String quantity = null;
	    int Quantity1 = 0;
	    String configtype = null;

	    try {
	        String products[] = requiredproductname.split("!");
	        productname = products[0];
	        quantity = products[1];
	        Quantity1 = Integer.parseInt(quantity);
	        configtype = products.length > 2 ? products[2] : null;
	    } catch (Exception e) {
	        String products[] = requiredproductname.split("!");
	        productname = products[0];
	        quantity = products[1];
	        Quantity1 = Integer.parseInt(quantity);
	    }

	    JavascriptExecutor jse = (JavascriptExecutor) driver;
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    while (true) {

	        Thread.sleep(2000);
	        jse.executeScript("window.scrollBy(0,1500)");

	        wait.until(ExpectedConditions.presenceOfElementLocated(
	                By.xpath("//a[@class='product-item-link']")));

	        List<WebElement> productsList =
	                driver.findElements(By.xpath("//a[@class='product-item-link']"));

	        for (int i = 0; i < productsList.size(); i++) {

	            try {

	                // 🔥 RE-FETCH to avoid stale element
	                List<WebElement> freshList =
	                        driver.findElements(By.xpath("//a[@class='product-item-link']"));

	                WebElement productElement = freshList.get(i);

	                String productname1 = productElement.getText().trim();

	                if (productname1.equalsIgnoreCase(productname)) {

	                    String parentId = driver.getWindowHandle();

	                    new Actions(driver)
	                            .keyDown(Keys.CONTROL)
	                            .click(productElement)
	                            .keyUp(Keys.CONTROL)
	                            .perform();

	                    // switch tab safely
	                    for (String win : driver.getWindowHandles()) {
	                        if (!win.equals(parentId)) {
	                            driver.switchTo().window(win);
	                            break;
	                        }
	                    }

	                    Thread.sleep(3000);

	                    // ================= CONFIG =================
	                    try {
	                        if (configtype != null) {

	                            List<WebElement> sizeList =
	                                    driver.findElements(By.xpath("//div[@option-label]"));

	                            for (WebElement size : sizeList) {
	                                if (size.getText().equalsIgnoreCase(configtype)) {
	                                    size.click();
	                                    break;
	                                }
	                            }
	                        }
	                    } catch (Exception e) {
	                        System.out.println("Config not available");
	                    }

	                    // ================= QUANTITY =================
	                    try {
	                        jse.executeScript("window.scrollBy(0,500)");
	                        Thread.sleep(2000);

	                        WebElement qtyElement = driver.findElement(By.id("qty"));

	                        if (qtyElement.getTagName().equalsIgnoreCase("select")) {
	                            new Select(qtyElement)
	                                    .selectByValue(String.valueOf(Quantity1));
	                        } else {
	                            qtyElement.click();
	                            qtyElement.sendKeys(Keys.CONTROL + "a");
	                            qtyElement.sendKeys(Keys.DELETE);
	                            qtyElement.sendKeys(String.valueOf(Quantity1));
	                        }

	                    } catch (Exception e) {
	                        System.out.println("Quantity selection failed");
	                    }

	                    driver.findElement(By.xpath("//button[@id='buy-now']")).click();
	                    System.out.println("aa");
	                    Thread.sleep(5000);
	                    
	                    try {
	                        wait.until(ExpectedConditions.presenceOfElementLocated(
	            	                By.xpath("//div[@class='secure-checkout right-side']")));
	                        System.out.println("ab");
	                        String CurrentURL = driver.getCurrentUrl();
	                        System.out.println(CurrentURL);
	                        
	                        if (CurrentURL.contains("checkout")) {
	                            System.out.println("✅ Product added successfully");

	                            driver.close();
	                            driver.switchTo().window(parentId);

	                            driver.navigate().refresh();
	                            return;
	                        }

	                    } catch (Exception e) {
	                        System.out.println("Cart update failed");
	                    }

	                    // fallback success message
	                    try {
	                        wait.until(ExpectedConditions.visibilityOfElementLocated(
	                                By.xpath("//div[contains(@class,'message-success')]")));
	                        System.out.println(driver.findElement(By.xpath("//div[contains(@class,'message-success')]")).getText());

	                        System.out.println("✅ Product added (message detected)");

	                        driver.close();
	                        driver.switchTo().window(parentId);

	                        return;

	                    } catch (Exception e) {
	                        System.out.println("No success message");
	                    }

	                    driver.close();
	                    driver.switchTo().window(parentId);

	                    return;
	                }

	            } catch (StaleElementReferenceException e) {
	                i--; // retry same index
	            }
	        }

	        // ================= PAGINATION =================
	        try {
	            WebElement next = driver.findElement(
	                    By.xpath("//a[@class='action next']"));

	            if (next.isDisplayed() && next.isEnabled()) {
	                next.click();
	                Thread.sleep(5000);
	            } else {
	                break;
	            }

	        } catch (Exception e) {
	            break;
	        }
	    }
	}
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		setup();
	//	String PLPproductinformation = Seedsman seeds//Autoflowering#Alaskan Diesel Auto!3 Seeds;
		//String PLPproductinformation = "Men//Running#";
		String PLPproductinformation = "Men//Slides & Flip Flops#Classic Mega Crush Unisex Sandal - Bone!2!US M8W10";
			String product = categorySelection(PLPproductinformation);
			addToCart(product);
			//buyNow(product);
	}
	
}
//a[contains(text(),'crocs spongebob classic unisex clog - banana')]/parent::strong/parent::div/div/div/span/span/span/span[@class='price']
//div[@class='subtotal']/div/span/span[@class='price']
//a[contains(text(),'crocs spongebob classic unisex clog - banana')]/parent::strong/parent::div/div/div/button[@class='more']
//a[contains(text(),'classic unisex clog - atmosphere')]/parent::strong/parent::div/div/div/button[@class='less']
//a[contains(text(),'classic unisex clog - atmosphere')]/parent::strong/parent::div/div/div/a[@title='Remove item']
//button[@class='action-primary action-accept']