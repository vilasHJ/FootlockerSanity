package Footlocker;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;

public class wishList extends checkout{
	public static void searchFunctionality(String searchText)
	{
		WebElement searchBox = driver.findElement(By.xpath("//input[@id='search']"));
		searchBox.click();
		searchBox.sendKeys(searchText);
		searchBox.sendKeys(Keys.ENTER);
	}
	public static String  categorySelectionWishList(String productInfo) throws InterruptedException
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
	/*public static String GetProductName(String requiredproductname) throws InterruptedException 
	{
		String productinformation[] = requiredproductname.split("#");
		String category = productinformation[0];
	String product = productinformation[1];
		 String products[] = product.split("!");
	      String  productname = products[0];
		return productname;
		
	}*/
/*	public static void AddProductToProductWishlist(String requiredproductname) throws InterruptedException {

	    String productname = requiredproductname;
	    JavascriptExecutor jse = (JavascriptExecutor) driver;
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    while (true) {

	        Thread.sleep(2000);
	        jse.executeScript("window.scrollBy(0,1500)");

	        wait.until(ExpectedConditions.presenceOfElementLocated(
	                By.xpath("//a[@class='product-item-link']")));

	        List<WebElement> Products = driver.findElements(
	                By.xpath("//a[@class='product-item-link']"));

	        for (int i = 0; i < Products.size(); i++) {

	            try {
	                // 🔥 Re-fetch to avoid stale
	                List<WebElement> freshList = driver.findElements(
	                        By.xpath("//a[@class='product-item-link']"));

	                String productname1 = freshList.get(i).getText();

	                if (productname1.equalsIgnoreCase(productname)) {

	                	WebElement wishlistBtn =	driver.findElement(By.xpath("//a[normalize-space()=\"" + productname + "\"]/parent::h3/parent::div/parent::div/div[@class='product_image']/div/div/a[@data-action='add-to-wishlist']"));

	                    wishlistBtn.click();

	                    wait.until(ExpectedConditions.visibilityOfElementLocated(
	                            By.xpath("//div[contains(@class,'message-success')]")));

	                    String successMsg = driver.findElement(
	                            By.xpath("//div[contains(@class,'message-success')]")).getText();

	                    System.out.println(successMsg);

	                    String expectedSuccessMsg = productname + " has been added to your Wish List.";

	                    if (successMsg.equalsIgnoreCase(expectedSuccessMsg)) {
	                        System.out.println("✅ Product added to wishlist successfully");
	                        return; // 🔥 EXIT ENTIRE METHOD (FIX)
	                    }
	                }

	            } catch (StaleElementReferenceException e) {
	                i--; // retry same index
	            }
	        }

	        // pagination
	        try {
	            WebElement next = driver.findElement(By.xpath("//a[@class='action next']"));

	            if (next.isDisplayed() && next.isEnabled()) {
	                next.click();
	                Thread.sleep(3000);
	            } else {
	                break;
	            }
	        } catch (Exception e) {
	            break;
	        }
	    }

	    System.out.println("❌ Product not found in any page");
	}*/

	public static void removeProductFromWishlist(String requiredproductname) throws InterruptedException {
		driver.navigate().refresh();
		Thread.sleep(4000);
	//	JavascriptExecutor jse = (JavascriptExecutor) driver;
//		jse.executeScript("window.scrollBy(0,400)");
	//	Thread.sleep(2000);
	    String productname = requiredproductname;
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    String xpath ="//a[normalize-space()=\"" + productname + "\"]/parent::h3/parent::div/parent::div/div[@class='product_image']/div/div/a[@data-action='add-to-wishlist']";

	    // 🔍 Wait until element is present in DOM
	    WebElement wishlistBtn = wait.until(
	            ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));

	    // 📜 Scroll to element (FIXED)
	    ((JavascriptExecutor) driver).executeScript(
	            "arguments[0].scrollIntoView({block: 'center'});",
	            wishlistBtn);

	    // ⏳ Wait until clickable
	    wait.until(ExpectedConditions.elementToBeClickable(wishlistBtn));

	    // 👆 Click
	    wishlistBtn.click();

	    // ✅ Wait for success message
	    WebElement successElement = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//div[contains(@class,'message-success')]")));

	    String successMsg = successElement.getText();
	    System.out.println(successMsg);

	    String expectedSuccessMsg = productname + " has been deleted from your Wish List.";

	    if (successMsg.equalsIgnoreCase(expectedSuccessMsg)) {
	        System.out.println("✅ Product removed from wishlist successfully");
	    }
	}
	public static void addProductToWishListFromPDP(String productName) throws InterruptedException {

	    JavascriptExecutor jse = (JavascriptExecutor) driver;
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    boolean isAdded = false;

	    while (!isAdded) {

	        Thread.sleep(2000);
	        jse.executeScript("window.scrollBy(0,1500)");

	        List<WebElement> products =
	                driver.findElements(By.xpath("//a[@class='product-item-link']"));

	        for (WebElement product : products) {

	            if (product.getText().equalsIgnoreCase(productName)) {

	                Actions actions = new Actions(driver);
	                actions.keyDown(Keys.CONTROL).click(product).keyUp(Keys.CONTROL).build().perform();

	                Set<String> windows = driver.getWindowHandles();
	                Iterator<String> it = windows.iterator();
	                String parentId = it.next();

	                driver.switchTo().window(it.next());
	                Thread.sleep(3000);

	                driver.findElement(By.xpath("//div[@class='clearfix wishlist-icon']/div/a[@data-action='add-to-wishlist']")).click();

	                WebElement success = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//div[@class='message-success success message']")));

	                String successMsg = success.getText();

	                if (successMsg.toLowerCase().contains("added to your wish list")) {
	                    System.out.println("✅ Product added successfully");
	                    isAdded = true; 
                        driver.close();
	                    driver.switchTo().window(parentId);
	                    driver.navigate().refresh();
	                    
	                }

	                break; // exit product loop
	            }
	        }

	        // 🔥 STOP PAGINATION IF PRODUCT FOUND
	        if (isAdded) {
	            break;
	        }

	        // pagination
	        try {
	            WebElement next = driver.findElement(By.xpath("//a[@class='action next']"));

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
	public static void AddProductToProductWishlist(String requiredproductname) {

	    String productname = requiredproductname;
	    JavascriptExecutor jse = (JavascriptExecutor) driver;
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    int maxPages = 10;
	    int currentPage = 0;
	    boolean productFound = false;

	    while (currentPage < maxPages) {
	        currentPage++;

	        // Wait for products to load
	        wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//a[@class='product-item-link']")));

	        List<WebElement> products = driver.findElements(
	                By.xpath("//a[@class='product-item-link']"));

	        for (int i = 0; i < products.size(); i++) {

	            try {
	                // Re-fetch elements to avoid stale reference
	                List<WebElement> freshList = driver.findElements(
	                        By.xpath("//a[@class='product-item-link']"));

	                WebElement product = freshList.get(i);
	                String productText = product.getText().trim();

	                if (productText.equalsIgnoreCase(productname)) {

	                    // Get parent product container
	                    WebElement parent = product.findElement(
	                            By.xpath("./ancestor::div[contains(@class,'product-item')]"));

	                    // Find wishlist button within same product
	                    WebElement wishlistBtn = parent.findElement(
	                            By.xpath(".//a[@data-action='add-to-wishlist']"));

	                    // Scroll element into center view (avoids header overlap)
	                    jse.executeScript(
	                            "arguments[0].scrollIntoView({block: 'center'});",
	                            wishlistBtn);

	                    // Wait until clickable
	                    wait.until(ExpectedConditions.elementToBeClickable(wishlistBtn));

	                    // Try normal click, fallback to JS click
	                    try {
	                        wishlistBtn.click();
	                    } catch (ElementClickInterceptedException e) {
	                        jse.executeScript("arguments[0].click();", wishlistBtn);
	                    }

	                    // Wait for success message
	                    WebElement successElement = wait.until(
	                            ExpectedConditions.visibilityOfElementLocated(
	                                    By.xpath("//div[contains(@class,'message-success')]")));

	                    String successMsg = successElement.getText();
	                    System.out.println(successMsg);

	                    String expectedMsg = productname + " has been added to your Wish List.";

	                    if (successMsg.equalsIgnoreCase(expectedMsg)) {
	                        System.out.println("✅ Product added to wishlist successfully");
	                        productFound = true;
	                        return;
	                    }

	                }

	            } catch (StaleElementReferenceException e) {
	                i--; // retry same index
	            }
	        }

	        // Pagination - go to next page
	        try {
	            WebElement nextBtn = wait.until(
	                    ExpectedConditions.presenceOfElementLocated(
	                            By.xpath("//a[contains(@class,'action next')]")));

	            if (nextBtn.isDisplayed() && nextBtn.isEnabled()) {

	                jse.executeScript("arguments[0].scrollIntoView(true);", nextBtn);

	                try {
	                    nextBtn.click();
	                } catch (ElementClickInterceptedException e) {
	                    jse.executeScript("arguments[0].click();", nextBtn);
	                }

	                // Wait for page refresh
	                wait.until(ExpectedConditions.stalenessOf(products.get(0)));

	            } else {
	                break;
	            }

	        } catch (Exception e) {
	            break;
	        }
	    }

	    if (!productFound) {
	        System.out.println("❌ Product not found in any page");
	    }
	}
	public static void removeProductToWishListFromPDP(String productname) throws InterruptedException {
		Thread.sleep(4000);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	   WebElement reqProduct =   driver.findElement(By.xpath("//a[contains(normalize-space(),\"" + productname + "\")]"));
	                Actions actions = new Actions(driver);
	                actions.keyDown(Keys.CONTROL).click(reqProduct).keyUp(Keys.CONTROL).build().perform();

	                Set<String> windows = driver.getWindowHandles();
	                Iterator<String> it = windows.iterator();
	                String parentId = it.next();

	                driver.switchTo().window(it.next());
	                Thread.sleep(3000);

	                driver.findElement(By.xpath("//div[@class='clearfix wishlist-icon']/div/a")).click();

	                WebElement success = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//div[@class='message-success success message']")));

	                String successMsg = success.getText();
	                System.out.println(successMsg);

	                if (successMsg.equalsIgnoreCase("You have successfully removed the item from wishlist.")) {
	                    System.out.println("✅ Product removed from wishlist successfully");
                      driver.close();
	                    driver.switchTo().window(parentId);
	                    driver.navigate().refresh();
	                }      
	    }
	
		   
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		    setup();
		    login();
			String PLPproductinformation = "Men//Slides & Flip Flops#Classic Mega Crush Unisex Sandal - Bone";
			String product =categorySelectionWishList(PLPproductinformation);
			AddProductToProductWishlist(product);
			removeProductFromWishlist(product);
		    String search = "Shoes";
		    searchFunctionality(search);
		    Thread.sleep(2000);
		    String productInformation = "Calm Women's Sandal - Black/Black";
		    AddProductToProductWishlist(productInformation);
			removeProductFromWishlist(productInformation);
			String PLPproductinformation1 = "Men//Slides & Flip Flops#Unisex Classic Clog - Black";
			categorySelectionWishList(PLPproductinformation1);
			String product1 = categorySelectionWishList(PLPproductinformation1);
			addProductToWishListFromPDP(product1);
			removeProductToWishListFromPDP(product1);

	}

}
//a[@class='product-item-link']/parent::h3/parent::div/parent::div/div[@class='product_image']/div/div/a[@data-action='add-to-wishlist']
//a[normalize-space()='Classic Unisex Clog - ATMosphere']/parent::h3/parent::div/parent::div/div[@class='product_image']/div/div/a[@data-action='add-to-wishlist']
//div[@class='message-success success message show']
//https://aws-staging.footlocker.id/crocs-classic-mega-crush-unisex-sandal-bone-18.html
//a[normalize-space()='Classic Mega Crush Unisex Sandal - Bone']/parent::h3/parent::div/parent::div/div[@class='product_image']//a[@data-action='add-to-wishlist']
//div[@class='clearfix wishlist-icon']/div/a[@data-action='add-to-wishlist']
//div[@class='message-success success message']
//classic unisex clog - atmosphere has been added to your Wish List. Click here to continue shopping.