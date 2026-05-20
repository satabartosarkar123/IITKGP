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

import io.appium.java_client.MobileBy;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;

public class NetMonitorLogs extends BaseTestClass {
	@BeforeClass
	public void setAppCapabilites() {
		cap.setCapability("appPackage", "com.parizene.netmonitor");
		cap.setCapability("appActivity", "com.parizene.netmonitor.ui.main.MainActivity");
	}
	
	@AfterClass
	public void quitDriver() {
		try {
			terminateApp("com.parizene.netmonitor");
			Process process = Runtime.getRuntime().exec("/usr/local/sbin/move_clf");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	

	@Test(priority = 0)
	public void launchNetworkCellInfoLite() throws Exception {
//		cap.setCapability("appium:forceAppLaunch", false);
		JSONObject launchData = new JSONObject();
		URL url = new URL("http://127.0.0.1:4723");
		driver = new AndroidDriver<MobileElement>(url, cap);
		wait = new WebDriverWait(driver, 120);
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.parizene.netmonitor:id/loggingSessionButton")));
			launchData.put("status", "success");
		} catch (Exception e) {
			launchData.put("status", "failed");
			launchData.put("error", e.getMessage());
			testResults.put("launchData", launchData);
			System.out.println("Error in launching Net Monitor: " + e.getMessage());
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
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.parizene.netmonitor:id/loggingSessionButton"))).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.parizene.netmonitor:id/loggingSessionButton"))).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.ImageView[@content-desc=\"More options\"]"))).click();	
			String ui = "new UiSelector().text(\"Manage DB\");";
			wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui))).click();
			ui = "new UiSelector().text(\"View and export sessions\");";
			wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui))).click();
			ui = "new UiSelector().text(\"CLF\");";
			wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui))).click();
			ui = "new UiSelector().text(\"DBM\");";
			wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui))).click();
			ui = "new UiSelector().className(\"android.view.View\").instance(7);";
			if (driver.findElements(MobileBy.AndroidUIAutomator(ui)).size() > 0) {
				wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui))).click();
				ui = "new UiSelector().text(\"0\");";
				wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui))).click();
				ui = "new UiSelector().text(\"EXPORT\");";
				wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui))).click();
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("android:id/button1"))).click();
				
				ui = "new UiSelector().text(\"CLF\");";
				wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui))).click();
				ui = "new UiSelector().text(\"DBM\");";
				wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui))).click();
				ui = "new UiSelector().className(\"android.view.View\").instance(7);";
				wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui))).click();
				ui = "new UiSelector().text(\"1\");";
				wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui))).click();
			}
			ui = "new UiSelector().text(\"EXPORT\");";
			wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui))).click();
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("android:id/button1"))).click();
			
			ui = "new UiSelector().className(\"android.widget.Button\").instance(3);";
			wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui))).click();
			
			
		} catch (Exception e) {
			System.out.println("Error in saving previous logs: " + e.getMessage());
			throw e;
		}
	}
}
