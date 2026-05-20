package appTests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.net.URL;

import org.json.JSONObject;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.MobileBy;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;

public class CalculatorTest extends BaseTestClass {

	@AfterClass
	public void quitDriver() {
		try {
			terminateApp("com.oneplus.calculator");
			saveResultsToFile("CalculatorTestResults", testResults);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@BeforeClass
	public void setAppCapabilites() {
		cap.setCapability("appPackage", "com.oneplus.calculator");
		cap.setCapability("appActivity", "com.android.calculator2.Calculator");
	}

	@Test(priority = 0)
	public void launchCalculator() throws Exception {
		JSONObject launchData = new JSONObject();
		try {
			URL url = new URL("http://127.0.0.1:4723");
			driver = new AndroidDriver<MobileElement>(url, cap);
			wait = new WebDriverWait(driver, 60);
			wait.until(
					ExpectedConditions.visibilityOfElementLocated(MobileBy.id("com.oneplus.calculator:id/digit_1")));
			launchData.put("status", "success");
		} catch (Exception e) {
			launchData.put("status", "failed");
			launchData.put("error", e.getMessage());
			testResults.put("launchData", launchData);
			e.printStackTrace();
			throw e;
		}
		endTime = System.currentTimeMillis();
		long totalTime = endTime - curTime;
		launchData.put("responseTime", totalTime);
		testResults.put("launchData", launchData);
		System.out.println("Time taken to launch Calculator: " + totalTime + " milliseconds");
	}
}
