package appTests;

import java.io.IOException;
import java.net.URL;

import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;

public class PhysicalLayerLogs extends BaseTestClass {
	@BeforeClass
	public void setAppCapabilites() {
		cap.setCapability("appPackage", "com.wilysis.cellinfo");
		cap.setCapability("appActivity", "com.wilysis.cellinfo.Arxikh");
	}
	
	@AfterClass
	public void quitDriver() {
		try {
			Process process = Runtime.getRuntime().exec("/usr/local/sbin/move_csv");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	

	@Test(priority = 0)
	public void launchNetworkCellInfoLite() throws Exception {
		cap.setCapability("appium:forceAppLaunch", false);
		JSONObject launchData = new JSONObject();
		URL url = new URL("http://127.0.0.1:4723");
		driver = new AndroidDriver<MobileElement>(url, cap);
		wait = new WebDriverWait(driver, 30);
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.TextView[@text=\"MAP\"]")));
		} catch (Exception e) {
			System.out.println("Error in launching Network Cell Info: " + e.getMessage());
			throw e;
		}
		endTime = System.currentTimeMillis();
		long totalTime = endTime - curTime;
		launchData.put("responseTime", totalTime);
		testResults.put("launchData", launchData);
		System.out.println("Time taken to launch the Network Cell Info Lite: " + totalTime + " milliseconds");
		curTime = System.currentTimeMillis();
	}
	
	@Test(priority = 1, dependsOnMethods = { "launchNetworkCellInfoLite" })
	public void savePreviousLogs() throws Exception {
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.wilysis.cellinfo:id/save_log_button"))).click();
			try {
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("android:id/button1"))).click();				
			} catch (Exception e) {
				System.out.println("No previous logs to save");
			}
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.wilysis.cellinfo:id/clear_button"))).click();
			MobileElement startStopButton = driver.findElement(By.id("com.wilysis.cellinfo:id/startstop_updates_button"));
			// Check the 'checked' attribute
			if (!Boolean.parseBoolean(startStopButton.getAttribute("checked"))) {
			    // If unchecked, click to check it
			    startStopButton.click();
			    System.out.println("Button was unchecked; now checked.");
			} else {
			    System.out.println("Button was already checked.");
			}
		} catch (Exception e) {
			System.out.println("Error in saving previous logs: " + e.getMessage());
			throw e;
		}
	}
	
	
}
