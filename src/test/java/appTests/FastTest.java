package appTests;

//import org.testng.annotations.AfterClass;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.Test;
//import java.net.URL;
//import java.util.concurrent.TimeUnit;
//
//import org.json.JSONObject;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.remote.DesiredCapabilities;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.annotations.AfterClass;
//import org.testng.annotations.BeforeTest;
//import org.testng.annotations.Test;
//
//import io.appium.java_client.AppiumDriver;
//import io.appium.java_client.MobileElement;
//import io.appium.java_client.android.AndroidDriver;
//import io.appium.java_client.remote.MobileCapabilityType;

public class FastTest extends BaseTestClass {

////	static AndroidDriver<MobileElement> driver;
//	WebDriverWait wait;
//
//	@BeforeClass
//	public void setAppCapabilites() {
//		System.out.println("Inside setAppCapabilites of FastTest");
//		cap.setCapability("appPackage", "com.netflix.Speedtest");
//		cap.setCapability("appActivity", "com.netflix.Speedtest.MainActivity");
//	}
//
//	@AfterClass
//	public void quitDriver() {
//		try {
//			terminateApp("com.netflix.Speedtest");
//			saveResultsToFile("FastTestResults", testResults);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}
//
//
//	@Test(priority = 0)
//	public void launchFast() throws Exception {
//		JSONObject launchData = new JSONObject();
//		System.out.println("Inside launchFast of FastTest");
//		try {
//
//			URL url = new URL("http://127.0.0.1:4723");
//			driver = new AndroidDriver<MobileElement>(url, cap);
//
//			wait = new WebDriverWait(driver, 300);
//			wait.until(ExpectedConditions
//					.visibilityOfElementLocated(By.xpath("//android.widget.TextView[@resource-id=\"speed-value\"]")));
//			launchData.put("status", "success");
//		} catch (Exception e) {
//			launchData.put("status", "failed");
//			launchData.put("error", e.getMessage());
//			throw e;
//		}
//		endTime = System.currentTimeMillis();
//		long totalTime = endTime - curTime;
//		launchData.put("responseTime", totalTime);
//		testResults.put("launchData", launchData);
//		System.out.println("Time taken to launch Fast: " + totalTime + " milliseconds");
//		curTime = System.currentTimeMillis();
//	}
//
//	@Test(priority = 1)
//	public void fetch_data_from_fast() {
//		JSONObject networkParameters = new JSONObject();
//		System.out.println("Inside fetch_data_from_fast of FastTest");
//
//
//		try {
//
//			WebElement moreInfoButton = wait.until(ExpectedConditions.visibilityOfElementLocated(
////					By.xpath("//android.view.View[@resource-id=\"show-more-details-link\"]")));
//					By.xpath("//android.view.View[@content-desc=\"Show more info\"]")));
//			WebElement speedElement = driver.findElement(By.xpath("//android.widget.TextView[@resource-id=\"speed-value\"]"));
//			String cur_speed = speedElement.getText();
//			System.out.println("Stable Internet Speed: " + cur_speed + " Mbps");
//			moreInfoButton.click();
//			WebElement unloadedLatencyElement = wait.until(ExpectedConditions
//					.visibilityOfElementLocated(By.xpath("//android.widget.TextView[@resource-id=\"latency-value\"]")));
//			WebElement loadedLatencyElement = wait.until(ExpectedConditions
//					.visibilityOfElementLocated(By.xpath("//android.widget.TextView[@resource-id=\"bufferbloat-value\"]")));
//			WebElement uploadSpeedElement = wait.until(ExpectedConditions
//					.visibilityOfElementLocated(By.xpath("//android.widget.TextView[@resource-id=\"upload-value\"]")));
//
//
////	      Poll the speed value every 2 seconds until it stabilizes
//			String lastSpeedValue = "";
//			String curUploadSpeed= "";
//			boolean isStable = false;
//			int stableCount = 0;
//
//			while (!isStable) {
//				// Get the current value of the speed
//				curUploadSpeed = uploadSpeedElement.getText();
//
//				// Check if the value is stable by comparing with the last value
//				if (curUploadSpeed.equals(lastSpeedValue)) {
//					stableCount++; // Increment the stable count if the value remains the same
//				} else {
//					stableCount = 0; // Reset the stable count if the value changes
//				}
//
//				// If the value remains stable for 3 consecutive checks, we consider it stable
//				if (stableCount >= 3) {
//					isStable = true;
//					System.out.println("Stable Upload Speed: " + curUploadSpeed + " Mbps");
//				}
//
//				// Update the last speed value
//				lastSpeedValue = curUploadSpeed;
//
//				// Sleep for 2 seconds before checking again
//				Thread.sleep(2000);
//			}
//			String unloadedLatency = unloadedLatencyElement.getText();
//			String loadedLatency = loadedLatencyElement.getText();
////	        String uploadSpeed = uploadSpeedElement.getText();
//
//			System.out.println("Latency Unloaded: " + unloadedLatency + " ms");
//			System.out.println("Latency Loaded: " + loadedLatency + " ms");
//
//			networkParameters.put("status", "success");
//			networkParameters.put("speed", cur_speed);
//			networkParameters.put("uploadSpeed", curUploadSpeed);
//			networkParameters.put("unloadedLatency", unloadedLatency);
//			networkParameters.put("loadedLatency", loadedLatency);
//			
//			// Fetch the units of the speed and latency values
//			WebElement downloadUnits = wait.until(ExpectedConditions.visibilityOfElementLocated(
//					By.xpath("//android.widget.TextView[@resource-id=\"speed-units\"]")));
//			WebElement loadedLatencyUnits = wait.until(ExpectedConditions.visibilityOfElementLocated(
//					By.xpath("//android.widget.TextView[@resource-id=\"bufferbloat-units\"]")));
//			WebElement unloadedLatencyUnits = wait.until(ExpectedConditions.visibilityOfElementLocated(
//					By.xpath("//android.widget.TextView[@resource-id=\"latency-units\"]")));
//			WebElement uploadUnits = wait.until(ExpectedConditions.visibilityOfElementLocated(
//					By.xpath("//android.widget.TextView[@resource-id=\"upload-units\"]")));
//			networkParameters.put("downloadSpeedUnits", downloadUnits.getText());
//			networkParameters.put("uploadSpeedUnits", uploadUnits.getText());
//			networkParameters.put("unloadedLatencyUnits", unloadedLatencyUnits.getText());
//			networkParameters.put("loadedLatencyUnits", loadedLatencyUnits.getText());
//			
//
//		}
//
//		catch (Exception exp) {
//			networkParameters.put("status", "failed");
//			networkParameters.put("error", exp.getMessage());
//			System.out.println("Cause is : " + exp.getCause());
//			System.out.println("Message is : " + exp.getMessage());
//			exp.printStackTrace();
//		}
//		testResults.put("networkParameters", networkParameters);
//
//	}
}
