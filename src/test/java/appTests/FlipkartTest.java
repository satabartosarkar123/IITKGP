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

public class FlipkartTest extends BaseTestClass {

	@BeforeClass
	public void sendPing() {
		JSONObject pingData = capturePingData("flipkart.com");
		testResults.put("pingData", pingData);
		cap.setCapability("appPackage", "com.flipkart.android");
		cap.setCapability("appActivity", "com.flipkart.android.SplashActivity");
	}
	
	@AfterClass
	public void quitDriver() {
		try {
			terminateApp("com.flipkart.android");
			saveResultsToFile("FlipkartTestResults", testResults);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	@Test(priority = 0)
	public void launchFlipkart() throws Exception {
		JSONObject launchData = new JSONObject();
		try {
			URL url = new URL("http://127.0.0.1:4723");
			driver = new AndroidDriver<MobileElement>(url, cap);
			wait = new WebDriverWait(driver, 60);
//			String ui = "new UiSelector().className(\"android.view.ViewGroup\").instance(112)";
//			wait.until(ExpectedConditions
//					.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui)));
			launchData.put("status", "success");
		} catch (Exception e) {
			launchData.put("status", "failed");
			launchData.put("errror", e.getMessage());
			testResults.put("launchData", launchData);
			System.out.println("Error in launching Flipkart: " + e.getMessage());
			throw e;
		}
		endTime = System.currentTimeMillis();
		long totalTime = endTime - curTime;
		launchData.put("responseTime", totalTime);
		testResults.put("launchData", launchData);
		System.out.println("Time taken to launch the Flipkart: " + totalTime + " milliseconds");
		
	}


	@Test(priority = 1, dependsOnMethods = { "launchFlipkart" })
	public void searchProduct() throws Exception {
		JSONObject searchData = new JSONObject();
		try {
			String ui = "new UiSelector().className(\"android.view.ViewGroup\").instance(5)";
			wait.until(ExpectedConditions
					.visibilityOfElementLocated(By.xpath("(//android.widget.FrameLayout[@resource-id=\"com.flipkart.android:id/main_content\"])[1]/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[4]/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]")))
					.click();

			ui = "android.widget.EditText";
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className(ui))).sendKeys("sony wh 1000xm5");
			curTime = System.currentTimeMillis();
//			searchData.put("metadata", getGeoTime());
			driver.pressKey(new KeyEvent(AndroidKey.ENTER));

			ui = "new UiSelector().description(\"Sort By\")";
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
			String ui = "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().descriptionContains(\"Free delivery\"))";
			curTime = System.currentTimeMillis();
//			selectProductData.put("metadata", getGeoTime());
			wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui))).click();

			ui = "new UiSelector().className(\"android.view.ViewGroup\").instance(15)";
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
			String ui = "//android.view.ViewGroup[@content-desc=\"Add to cart\"]";
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(ui)));
			curTime = System.currentTimeMillis();
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(ui))).click();
			ui = "new UiSelector().description(\"Go to cart\")";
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
			curTime = System.currentTimeMillis();
			String ui = "//android.view.ViewGroup[@content-desc=\"Go to cart\"]";
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(ui))).click();
			ui = "new UiSelector().description(\"Place Order \")";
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
			
			MobileElement cartContainer = driver.findElement(By.xpath("//android.view.ViewGroup[contains(@content-desc, 'Cart')]"));
			// Then find the TextView within it
			MobileElement cartCountElement = cartContainer.findElement(By.className("android.widget.TextView"));
			int itemsPrev = Integer.parseInt(cartCountElement.getText());
			String ui = "new UiSelector().description(\"Remove\")";
			wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui)));
			curTime = System.currentTimeMillis();
			wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui))).click();
			int itemsNow = itemsPrev;
			System.out.println(itemsNow);
			while(itemsNow == itemsPrev) {
				cartContainer = driver.findElement(By.xpath("//android.view.ViewGroup[contains(@content-desc, 'Cart')]"));
				// Then find the TextView within it
				cartCountElement = cartContainer.findElement(By.className("android.widget.TextView"));
				try {
					itemsNow = Integer.parseInt(cartCountElement.getText());					
				} catch (Exception e){
					break;
				}
				System.out.println(itemsNow);
			}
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
