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
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.appium.java_client.MobileBy;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class InstagramTest extends BaseTestClass {

		@BeforeClass
		public void sendPing() {
			JSONObject pingData = capturePingData("instagram.com");
			testResults.put("pingData", pingData);
			cap.setCapability("appPackage", "com.instagram.android");
			cap.setCapability("appActivity", "com.instagram.mainactivity.LauncherActivity");
		}
		
		@AfterClass
		public void quitDriver() {
			try {
				terminateApp("com.instagram.android");
				saveResultsToFile("InstagramResults", testResults);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		

		@Test(priority = 0)
		public void launchInstagram() throws Exception {
			JSONObject launchData = new JSONObject();
			try {
				URL url = new URL("http://127.0.0.1:4723");
				driver = new AndroidDriver<MobileElement>(url, cap);
				wait = new WebDriverWait(driver, 300);
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.instagram.android:id/clips_tab")));
				launchData.put("status", "success");
			} catch (Exception e) {
				launchData.put("status", "failed");
				launchData.put("error", e.getMessage());
				System.out.println("Error in launching Instagram: " + e.getMessage());
				throw e;
			}
			endTime = System.currentTimeMillis();
			long totalTime = endTime - curTime;
			launchData.put("responseTime", totalTime);
			testResults.put("launchData", launchData);
			System.out.println("Time taken to launch the instagram: " + totalTime + " milliseconds");
			curTime = System.currentTimeMillis();
		}
		
		@Test(priority = 1, dependsOnMethods = {"launchInstagram"})
		public void openReels() throws Exception {
			JSONObject openShortsData = new JSONObject();
			try {
				driver.findElement(By.id("com.instagram.android:id/clips_tab")).click();
				wait.until(ExpectedConditions
						.presenceOfElementLocated(By.id("com.instagram.android:id/like_button")));
				openShortsData.put("status", "success");
			} catch (Exception e) {
				openShortsData.put("status", "failed");
				openShortsData.put("error", e.getMessage());
				System.out.println("Error in opening shorts: " + e.getMessage());
				throw e;
			}
			endTime = System.currentTimeMillis();
			long totalTime = endTime - curTime;
			openShortsData.put("responseTime", totalTime);
			testResults.put("openShortsData", openShortsData);
			System.out.println("Time taken to open reels: " + totalTime + " milliseconds");
			curTime = System.currentTimeMillis();
		}


		
		@Test(priority = 2, dependsOnMethods = {"openReels"})
		public void ScrollReels() throws Exception {
			JSONObject statsData = new JSONObject();
			try {
				PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
				Sequence swipeUp = new Sequence(finger, 2);
				swipeUp.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 500, 1750));
				swipeUp.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
				swipeUp.addAction(finger.createPointerMove(Duration.ofMillis(1000), PointerInput.Origin.viewport(), 500, 500));
				swipeUp.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
				for (int i = 0; i < 6; i+=2) {
					driver.perform(Collections.singletonList(swipeUp));
					Thread.sleep(1000);
				}

			} catch (Exception e) {
				statsData.put("status", "failed");
				statsData.put("error", e.getMessage());
				System.out.println("Error in getting stats: " + e.getMessage());
				throw e;
			}
			testResults.put("statsData", statsData);
			System.out.println("Application Started...");

		}


}

