package appTests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import java.net.URL;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import io.appium.java_client.MobileBy;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class YoutubeTest extends BaseTestClass {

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
            saveResultsToFile("YoutubeTestResultsNew", testResults);
            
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
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.Button[@content-desc=\"Home\"]"))).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.google.android.youtube:id/menu_item_1")));
			launchData.put("status", "success");
		} catch (Exception e) {
			launchData.put("status", "failure");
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
		
	}

	@Test(priority = 1, dependsOnMethods = { "launchYoutube" })
	public void searchVideo() throws Exception {
		JSONObject searchData = new JSONObject();
		try {
			driver.findElement(By.id("com.google.android.youtube:id/menu_item_1")).click();
			driver.findElement(By.id("com.google.android.youtube:id/search_edit_text")).sendKeys("sandeep maheshwari How To Make Your Life Simple");
			curTime = System.currentTimeMillis();
			searchData.put("metadata", getGeoTime());
			driver.pressKey(new KeyEvent(AndroidKey.ENTER));
			wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//android.widget.ProgressBar[@resource-id=\"com.google.android.youtube:id/load_progress\"]")));
//			wait.until(ExpectedConditions.presenceOfElementLocated(MobileBy.AndroidUIAutomator("new UiSelector().descriptionContains(\"How To Make Your Life\")"))).isDisplayed();
			searchData.put("status", "success");

		} catch (Exception e) {
			searchData.put("status", "failed");
			searchData.put("error", e.getMessage());
			testResults.put("searchData", searchData);
			System.out.println("Error in searching a video: " + e.getMessage());
			throw e;
		}
		endTime = System.currentTimeMillis();
		long totalTime = endTime - curTime;
		searchData.put("responseTime", totalTime);
		testResults.put("searchData", searchData);
		System.out.println("Time taken to search a video: " + totalTime + " milliseconds");
	
	}

	@Test(priority = 2, dependsOnMethods = { "searchVideo" })
	public void playVideo() throws Exception {
		JSONObject playData = new JSONObject();
		curTime = System.currentTimeMillis();
		try {
			String ui = "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().descriptionContains(\"How To Make Your Life\"));";
			wait.until(ExpectedConditions.presenceOfElementLocated(MobileBy.AndroidUIAutomator(ui))).isDisplayed();
			ui = "new UiSelector().descriptionContains(\"How To Make Your Life\")";
			driver.findElement(MobileBy.AndroidUIAutomator(ui)).click();
			playData.put("metadata", getGeoTime());
			// Wait for invisibility of loading spinner
			wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//android.widget.ProgressBar[@resource-id=\"com.google.android.youtube:id/player_loading_view_thin\"]")));
			playData.put("status", "success");
		} catch (Exception e) {
			playData.put("status", "failed");
			playData.put("error", e.getMessage());
			testResults.put("Play-Video", playData);
			System.out.println("Error in playing a video: " + e.getMessage());
			throw e;
		}
		endTime = System.currentTimeMillis();
		long totalTime = endTime - curTime;
		playData.put("responseTime", totalTime);
		testResults.put("Play-Video", playData);
		System.out.println("Time taken to play a video: " + totalTime + " milliseconds");
	}
	
	@Test(priority = 3, dependsOnMethods = { "playVideo" })
	public void getStats() throws Exception {
		JSONObject statsData = new JSONObject();
		curTime = System.currentTimeMillis();
		try {
			Thread.sleep(2000);

			// Define a tap action using W3C actions
			PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
			for(int i=0; i<3; i++) {
				try {
					Sequence tapScreen = new Sequence(finger, 0);
					
					// Tap at (500, 500) coordinates
					tapScreen.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 500, 500));
					tapScreen.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
					tapScreen.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
					
					// Perform the action
					driver.perform(Collections.singletonList(tapScreen));
					
					wait.until(ExpectedConditions
							.presenceOfElementLocated(By.xpath("//android.widget.ImageView[@content-desc=\"More options\"]")))
					.click();
					Thread.sleep(2000);
					break;
				} catch (WebDriverException e) {
					System.out.println("Exception: " + e.getMessage());
					if (i == 2) {
						throw e;
					}
					continue;
				}
				
			}
			wait.until(ExpectedConditions
					.presenceOfElementLocated(By.xpath("//android.view.ViewGroup[@content-desc=\"Additional settings \"]"))).click();
			Sequence tapAt500_2100 = new Sequence(finger, 1);

			// Tap at (500, 2100)
			tapAt500_2100.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 500, 2100));
			tapAt500_2100.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
			tapAt500_2100.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

			// Perform the second tap
			driver.perform(Collections.singletonList(tapAt500_2100));
			
			wait.until(ExpectedConditions
					.presenceOfElementLocated(By.id("com.google.android.youtube:id/copy_debug_info_button")));
			statsData.put("status", "success");
			MobileElement copyInfoButton = driver
					.findElement(By.id("com.google.android.youtube:id/copy_debug_info_button"));
			//Process process = Runtime.getRuntime().exec("/usr/local/sbin/capture_packets com.google.android.youtube 300 " + now);
			Future<JSONObject> futurePollData = startBufferingPolling();
			for (int i = 0; i < 30; i++) {
				copyInfoButton.click();
				JSONObject stats = new JSONObject();
//				JSONObject metadata = new JSONObject();
				String debugInfo = "debugInfo" + i;
//				metadata.put("time", LocalDateTime.now().toString());
//				metadata.put("location", getlocation());
				stats.put("stats", driver.getClipboardText());
				stats.put("extraStats", collectExtraStats());
				stats.put("metadata", getGeoTime());
//				System.out.println("Printing Stats" + driver.getClipboardText() + "\n");
				Future<JSONObject> pingData = asyncCapturePing();
				Thread.sleep(10000);
				stats.put("pingData", pingData.get());
				statsData.put(debugInfo, stats);
			}
			try {
				JSONObject pollData = futurePollData.get();
				statsData.put("stallData", pollData);
			} catch(Exception e) {
				throw e;
			}
//			System.out.println("Printing Stats" + driver.getClipboardText());

		} catch (Exception e) {
			statsData.put("status", "failed");
			statsData.put("error", e.getMessage());
			testResults.put("Stats-Data", statsData);
			System.out.println("Error in getting stats: " + e.getMessage());
			throw e;
		}
		testResults.put("Stats-Data", statsData);

		System.out.println("Application Ended...");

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
	
	
	public Future<JSONObject> startBufferingPolling() {
        ExecutorService executor = Executors.newSingleThreadExecutor();
        return executor.submit(() -> {
        	int pollingInterval= 1;
        	int testTime = 300;
        	boolean bufferingDetected = false;
        	int ctr = 0;
        	JSONObject videoStalls = new JSONObject();
        	
            for(int i = 0; i<testTime/pollingInterval; i++) {
            	boolean buffering = isBuffering();
            	if (buffering) {
            		if (!bufferingDetected) {
            			bufferingDetected = true;
            			startTime = System.currentTimeMillis();
            		} else {
            			ctr++;
            		}
            	} else {
            		if(bufferingDetected) {
            			ctr++;
            			videoStalls.put(Long.toString(startTime), ctr);
            			bufferingDetected = false;    
            			ctr = 0;
            		}
            		
            	}
                 
                try {
                    Thread.sleep(pollingInterval * 1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
            return videoStalls;
        });
    }
	
	public Future<JSONObject> asyncCapturePing(){
		ExecutorService executor = Executors.newSingleThreadExecutor();
		return executor.submit(() -> {
			JSONObject pingData = capturePingData("youtube.com");
			return pingData;
		});
	}
	
	
	public boolean isBuffering() {
        try {
            return driver.findElement(By.xpath("//android.widget.ProgressBar[@resource-id='com.google.android.youtube:id/player_loading_view_thin']")).isDisplayed();
        } catch (Exception e) {
            return false; // If element not found, assume no buffering
        }
    }
	
		
		
	
}
