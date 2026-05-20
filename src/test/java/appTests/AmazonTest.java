package appTests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import java.net.URL;

import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;

import io.appium.java_client.MobileBy;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class AmazonTest extends BaseTestClass {

	@BeforeClass
	public void sendPing() {
		JSONObject pingData = capturePingData("amazon.in");
		testResults.put("pingData", pingData);
		cap.setCapability("appPackage", "in.amazon.mShop.android.shopping");
		cap.setCapability("appActivity", "com.amazon.mShop.android.home.HomeActivity");
	}
	
	@AfterClass
	public void quitDriver() {
		try {
			terminateApp("in.amazon.mShop.android.shopping");
			saveResultsToFile("AmazonTestResults", testResults);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	@Test(priority = 0)
	public void launchAmazon() throws Exception {
		JSONObject launchData = new JSONObject();
		try {
			URL url = new URL("http://127.0.0.1:4723");
			driver = new AndroidDriver<MobileElement>(url, cap);
			wait = new WebDriverWait(driver, 90);
			wait.until(ExpectedConditions
					.visibilityOfElementLocated(By.id("in.amazon.mShop.android.shopping:id/chrome_search_hint_view")));
			launchData.put("status", "success");
		} catch (Exception e) {
			launchData.put("status", "failed");
			launchData.put("errror", e.getMessage());
			testResults.put("launchData", launchData);
			System.out.println("Error in launching Amazon: " + e.getMessage());
			throw e;
		}
		endTime = System.currentTimeMillis();
		long totalTime = endTime - curTime;
		launchData.put("responseTime", totalTime);
		testResults.put("launchData", launchData);
		System.out.println("Time taken to launch the Amazon: " + totalTime + " milliseconds");
		
	}


	@Test(priority = 1, dependsOnMethods = { "launchAmazon" })
	public void searchProduct() throws Exception {
		JSONObject searchData = new JSONObject();
		try {
			wait.until(ExpectedConditions
					.visibilityOfElementLocated(By.id("in.amazon.mShop.android.shopping:id/chrome_search_hint_view")))
					.click();

			String ui = "in.amazon.mShop.android.shopping:id/rs_search_src_text";
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(ui))).sendKeys("sony wh 1000xm5");
			curTime = System.currentTimeMillis();
			searchData.put("metadata", getGeoTime());
			driver.pressKey(new KeyEvent(AndroidKey.ENTER));

			ui = "new UiSelector().textContains(\"Prime\");";
			wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui)));
			searchData.put("status", "success");
		} catch (Exception e) {
			searchData.put("status", "failed");
			searchData.put("error", e.getMessage());
			testResults.put("searchData", searchData);
			System.out.println("Error in searching a product: " + e.getMessage());
			throw e;
		}
		endTime = System.currentTimeMillis();
		long totalTime = endTime - curTime;
		searchData.put("responseTime", totalTime);
		testResults.put("searchData", searchData);
		System.out.println("Time taken to search a product: " + totalTime + " milliseconds");
		
	}

	@Test(priority = 2, dependsOnMethods = { "searchProduct" })
	public void selectProduct() throws Exception {
		JSONObject selectProductData = new JSONObject();
		try {
			String ui = "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().descriptionContains(\"out of 5 stars\"))";
			curTime = System.currentTimeMillis();
			selectProductData.put("metadata", getGeoTime());
			wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui))).click();

			ui = "new UiSelector().descriptionContains(\"out of 5 stars\");";
			wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui)));
			selectProductData.put("status", "success");
        } catch (Exception e) {
            selectProductData.put("status", "failed");
            selectProductData.put("error", e.getMessage());
            testResults.put("selectProductData", selectProductData);
            System.out.println("Error in selecting a product: " + e.getMessage());
            throw e;
        }
        endTime = System.currentTimeMillis();
        long totalTime = endTime - curTime;
        selectProductData.put("responseTime", totalTime);
        testResults.put("selectProductData", selectProductData);
        System.out.println("Time taken to select a product: " + totalTime + " milliseconds");
        
    }
	
	@Test(priority = 3, dependsOnMethods = { "selectProduct" })
	public void addToCart() throws Exception {
		JSONObject addToCartData = new JSONObject();
		try {
			String ui = "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().textContains(\"Add to Cart\"));";
			wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui)));
			curTime = System.currentTimeMillis();
			wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui))).click();
			ui = "new UiSelector().textContains(\"Added to Cart\");";
			wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui)));
			addToCartData.put("status", "success");
		} catch (Exception e) {
			addToCartData.put("status", "failed");
			addToCartData.put("error", e.getMessage());
			testResults.put("addToCartData", addToCartData);
			System.out.println("Error in adding a product to cart: " + e.getMessage());
			throw e;
		}
		endTime = System.currentTimeMillis();
		long totalTime = endTime - curTime;
		addToCartData.put("responseTime", totalTime);
		testResults.put("addToCartData", addToCartData);
		System.out.println("Time taken to add a product to cart: " + totalTime + " milliseconds");
		
	}
	
	@Test(priority = 4, dependsOnMethods = { "addToCart" })
	public void openCart() throws Exception {
		JSONObject openCartData = new JSONObject();
		try {
			Thread.sleep(5000);
			String ui = "new UiSelector().text(\"DONE\");";
			if (driver.findElements(MobileBy.AndroidUIAutomator(ui)).size() > 0) {
				wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui))).click();
			}
			curTime = System.currentTimeMillis();
			ui = "in.amazon.mShop.android.shopping:id/cart_count";
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(ui))).click();
			ui = "new UiSelector().textContains(\"Proceed to Buy\")";
			wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui)));
			openCartData.put("status", "success");
		} catch (Exception e) {
			openCartData.put("status", "failed");
			openCartData.put("error", e.getMessage());
			testResults.put("openCartData", openCartData);
			System.out.println("Error in opening cart: " + e.getMessage());
			throw e;
		}
		endTime = System.currentTimeMillis();
		long totalTime = endTime - curTime;
		openCartData.put("responseTime", totalTime);
		testResults.put("openCartData", openCartData);
		System.out.println("Time taken to open cart: " + totalTime + " milliseconds");
		
	}
	
	@Test(priority = 5, dependsOnMethods = { "openCart" })
	public void removeProduct() throws Exception {
		JSONObject removeProductData = new JSONObject();
		try {
			
			String ui = "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().className(\"android.widget.Button\").textContains(\"Delete\"));";
			wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui)));
			curTime = System.currentTimeMillis();
			wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui))).click();
//			wait for delete button to disappear
			ui = "new UiSelector().className(\"android.widget.Button\").textContains(\"Delete\");";
			wait.until(ExpectedConditions.invisibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui)));
//			Scroll to the top of the page
			ui = "new UiScrollable(new UiSelector().scrollable(true)).scrollToBeginning(1)";
			wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui)));
			ui = "new UiSelector().textContains(\"was removed from Shopping Cart\");";
			wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui)));
			removeProductData.put("status", "success");
		
		} catch (Exception e) {
			removeProductData.put("status", "failed");
			removeProductData.put("error", e.getMessage());
			testResults.put("removeProductData", removeProductData);
			System.out.println("Error in removing a product from cart: " + e.getMessage());
			throw e;
		}
		endTime = System.currentTimeMillis();
		long totalTime = endTime - curTime;
		removeProductData.put("responseTime", totalTime);
		testResults.put("removeProductData", removeProductData);
		System.out.println("Time taken to remove a product from cart: " + totalTime + " milliseconds");
		curTime = System.currentTimeMillis();
	}

}
