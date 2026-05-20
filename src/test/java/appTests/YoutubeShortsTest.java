package appTests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import java.net.URL;
import java.time.Duration;
import java.util.Collections;

import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;

public class YoutubeShortsTest extends BaseTestClass {

	@BeforeClass
	public void sendPing() {
		JSONObject pingData = capturePingData("youtube.com");
		testResults.put("pingData", pingData);
		cap.setCapability("appPackage", "com.google.android.youtube");
		cap.setCapability("appActivity", "com.google.android.youtube.HomeActivity");
	}
	
	@AfterClass
	public void quitDriver() {
		try {
			terminateApp("com.google.android.youtube");
			saveResultsToFile("YoutubeShortsTestResults", testResults);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	

	@Test(priority = 0)
	public void launchYoutube() throws Exception {
		JSONObject launchData = new JSONObject();
		try {
			URL url = new URL("http://127.0.0.1:4723");
			driver = new AndroidDriver<MobileElement>(url, cap);
			wait = new WebDriverWait(driver, 60);
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.google.android.youtube:id/menu_item_1")));
			launchData.put("status", "success");
		} catch (Exception e) {
			launchData.put("status", "failed");
			launchData.put("error", e.getMessage());
			testResults.put("launchData", launchData);
			System.out.println("Error in launching Youtube: " + e.getMessage());
			throw e;
		}
		endTime = System.currentTimeMillis();
		long totalTime = endTime - curTime;
		launchData.put("responseTime", totalTime);
		testResults.put("launchData", launchData);
		System.out.println("Time taken to launch the youtube: " + totalTime + " milliseconds");
		curTime = System.currentTimeMillis();
	}
	
	@Test(priority = 1, dependsOnMethods = {"launchYoutube"})
	public void openShorts() throws Exception {
		JSONObject openShortsData = new JSONObject();
		try {
			driver.findElement(By.xpath("//android.widget.Button[@content-desc=\"Shorts\"]")).click();
			wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("//android.widget.ImageView[@content-desc=\"More\"]")));
			openShortsData.put("status", "success");
		} catch (Exception e) {
			openShortsData.put("status", "failed");
			openShortsData.put("error", e.getMessage());
			testResults.put("openShortsData", openShortsData);
			System.out.println("Error in opening shorts: " + e.getMessage());
			throw e;
		}
		endTime = System.currentTimeMillis();
		long totalTime = endTime - curTime;
		openShortsData.put("responseTime", totalTime);
		testResults.put("openShortsData", openShortsData);
		System.out.println("Time taken to open shorts: " + totalTime + " milliseconds");
		curTime = System.currentTimeMillis();
	}


	
	@Test(priority = 2, dependsOnMethods = {"openShorts"})
	public void getStats() throws Exception {
		JSONObject statsData = new JSONObject();
		try {
			wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("//android.widget.ImageView[@content-desc=\"More\"]")))
					.click();
			wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//android.widget.TextView[@resource-id=\"com.google.android.youtube:id/list_item_text\" and @text=\"Stats for nerds\"]"))).click();
			wait.until(ExpectedConditions
					.presenceOfElementLocated(By.id("com.google.android.youtube:id/copy_debug_info_button")));
			MobileElement copyInfoButton = driver
					.findElement(By.id("com.google.android.youtube:id/copy_debug_info_button"));
			statsData.put("status", "success");
			StringBuilder statsContent = new StringBuilder();
//				Do a swipe up
			PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
			Sequence swipeUp = new Sequence(finger, 2);
			swipeUp.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 500, 1750));
			swipeUp.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
			swipeUp.addAction(finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), 500, 500));
			swipeUp.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
			for (int i = 0; i < 6; i+=2) {
				copyInfoButton.click();
				JSONObject stats = new JSONObject();
				String debugInfo = "debugInfo" + i;
				stats.put("stats", driver.getClipboardText());
				stats.put("extraStats", collectExtraStats());
				statsData.put(debugInfo, stats);
//				System.out.println("Printing Stats" + driver.getClipboardText() + "\n");
//				Thread.sleep(5000);
				driver.perform(Collections.singletonList(swipeUp));
				copyInfoButton.click();
				stats = new JSONObject();
				debugInfo = "debugInfo" + (i+1);
				stats.put("stats", driver.getClipboardText());
				stats.put("extraStats", collectExtraStats());
				statsData.put(debugInfo, stats);
//				System.out.println("Printing Stats" + driver.getClipboardText() + "\n");
				Thread.sleep(5000);
			}
			statsData.put("stats", statsContent.toString());
//			System.out.println("Printing Stats" + driver.getClipboardText());

		} catch (Exception e) {
			statsData.put("status", "failed");
			statsData.put("error", e.getMessage());
			testResults.put("statsData", statsData);
			System.out.println("Error in getting stats: " + e.getMessage());
			throw e;
		}
		testResults.put("statsData", statsData);

	}
	
	public JSONObject collectExtraStats() {
		JSONObject additionalData = new JSONObject();
        try {
            String bandwidth = driver.findElement(By.xpath("//android.widget.TextView[@resource-id=\"com.google.android.youtube:id/bandwidth_estimate\"]")).getText();
            additionalData.put("bandwidth", bandwidth);
            String readahead = driver.findElement(By.xpath("//android.widget.TextView[@resource-id=\"com.google.android.youtube:id/readahead\"]")).getText();
            additionalData.put("readahead", readahead);
            String droppedFrames = driver.findElement(By.xpath("//android.widget.TextView[@resource-id=\"com.google.android.youtube:id/dropped_frames\"]")).getText();
            additionalData.put("droppedFrames", droppedFrames);
            additionalData.put("status", "success");
            
        } catch (Exception e) {
        	additionalData.put("status", "failed");
        	additionalData.put("error", e.getMessage());
            e.printStackTrace();
        }
        return additionalData;
    }


}
