package appTests;

import java.net.URL;

import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.appium.java_client.MobileBy;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class WhatsAppTest extends BaseTestClass {

	@BeforeClass
	public void sendPing() {
		JSONObject pingData = capturePingData("whatsapp.com");
		testResults.put("pingData", pingData);
		cap.setCapability("appPackage", "com.whatsapp");
		cap.setCapability("appActivity", "com.whatsapp.Main");
	}
	
	@AfterClass
	public void quitDriver() {
		try {
			terminateApp("com.whatsapp");
			saveResultsToFile("WhatsAppResults", testResults);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	

	@Test(priority = 0)
	public void launchWhatsApp() throws Exception {
		JSONObject launchData = new JSONObject();
		try {
			URL url = new URL("http://127.0.0.1:4723");
			driver = new AndroidDriver<MobileElement>(url, cap);
			wait = new WebDriverWait(driver, 60);
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.FrameLayout[@content-desc=\"Chats\"]")));
			launchData.put("status", "success");
		} catch (Exception e) {
			launchData.put("status", "failed");
			launchData.put("error", e.getMessage());
			testResults.put("launchData", launchData);
			System.out.println("Error in launching WhatsApp: " + e.getMessage());
			throw e;
		}
		endTime = System.currentTimeMillis();
		long totalTime = endTime - curTime;
		launchData.put("responseTime", totalTime);
		testResults.put("launchData", launchData);
		System.out.println("Time taken to launch the WhatsApp: " + totalTime + " milliseconds");
		curTime = System.currentTimeMillis();
	}
	
	@Test(priority = 1, dependsOnMethods = "launchWhatsApp")
	public void searchContact() throws Exception {
        JSONObject searchContactData = new JSONObject();
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.TextView[@resource-id=\"com.whatsapp:id/search_text\"]"))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.whatsapp:id/search_input")));
            driver.findElement(By.id("com.whatsapp:id/search_input")).sendKeys("Divyansh");
            driver.pressKey(new KeyEvent(AndroidKey.ENTER));
            String ui = "new UiSelector().resourceId(\"com.whatsapp:id/conversations_row_content\").instance(1);";
            wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui))).click();
            searchContactData.put("status", "success");
        } catch (Exception e) {
            searchContactData.put("status", "failed");
            searchContactData.put("error", e.getMessage());
            testResults.put("searchContactData", searchContactData);
            System.out.println("Error in searching contact: " + e.getMessage());
            throw e;
        }
        endTime = System.currentTimeMillis();
        long totalTime = endTime - curTime;
        searchContactData.put("responseTime", totalTime);
        testResults.put("searchContactData", searchContactData);
        System.out.println("Time taken to search contact: " + totalTime + " milliseconds");
    }
	
	@Test(priority = 2, dependsOnMethods = "searchContact")
	public void sendMessage() throws Exception {
        JSONObject sendMessageData = new JSONObject();
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.whatsapp:id/entry"))).sendKeys("Hi, this is an automated text");
            curTime = System.currentTimeMillis();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.whatsapp:id/send"))).click();
            wait.until(ExpectedConditions.or(ExpectedConditions.visibilityOfElementLocated(MobileBy.AccessibilityId("Sent")), ExpectedConditions.visibilityOfElementLocated(MobileBy.AccessibilityId("Delivered"))));
            sendMessageData.put("status", "success");
        } catch (Exception e) {
            sendMessageData.put("status", "failed");
            sendMessageData.put("error", e.getMessage());
            testResults.put("sendMessageData", sendMessageData);
            System.out.println("Error in sending message: " + e.getMessage());
            throw e;
        }
        endTime = System.currentTimeMillis();
        long totalTime = endTime - curTime;
        sendMessageData.put("responseTime", totalTime);
        testResults.put("sendMessageData", sendMessageData);
        System.out.println("Time taken to send message: " + totalTime + " milliseconds");
    }
}


