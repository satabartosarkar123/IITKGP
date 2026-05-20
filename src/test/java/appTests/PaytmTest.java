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

public class PaytmTest extends BaseTestClass {

	@BeforeClass
	public void sendPing() {
		JSONObject pingData = capturePingData("paytm.com");
		testResults.put("pingData", pingData);
		cap.setCapability("appPackage", "net.one97.paytm");
		cap.setCapability("appActivity", "net.one97.paytm.landingpage.activity.AJRMainActivity");
	}
	
	@AfterClass
	public void quitDriver() {
		try {
			terminateApp("net.one97.paytm");
			saveResultsToFile("PaytmResults", testResults);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	

	@Test(priority = 0)
	public void launchPaytm() throws Exception {
		JSONObject launchData = new JSONObject();
		try {
			URL url = new URL("http://127.0.0.1:4723");
			driver = new AndroidDriver<MobileElement>(url, cap);
			wait = new WebDriverWait(driver, 60);
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("net.one97.paytm:id/hero_item")));
			launchData.put("status", "success");
		} catch (Exception e) {
			launchData.put("status", "failed");
			launchData.put("error", e.getMessage());
			testResults.put("launchData", launchData);
			System.out.println("Error in launching Paytm: " + e.getMessage());
			throw e;
		}
		endTime = System.currentTimeMillis();
		long totalTime = endTime - curTime;
		launchData.put("responseTime", totalTime);
		testResults.put("launchData", launchData);
		System.out.println("Time taken to launch the Paytm: " + totalTime + " milliseconds");
		curTime = System.currentTimeMillis();
	}
	
	@Test(priority = 1, dependsOnMethods = "launchPaytm")
	public void makePayment() throws Exception {
        JSONObject paymentData = new JSONObject();
        try {
        	wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("net.one97.paytm:id/hero_item"))).click();
        	wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("net.one97.paytm:id/p2p_cp_search_ll"))).click();
        	wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("net.one97.paytm:id/ivKeyPad"))).click();
        	wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("net.one97.paytm:id/etSearchView"))).sendKeys("Divyansh");
        	String ui = "new UiSelector().resourceId(\"net.one97.paytm:id/item_title\").textContains(\"Divyansh\");";
        	wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui))).click();	
        	wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("android.widget.EditText"))).click();
        	driver.findElement(By.className("android.widget.EditText")).sendKeys("1");
        	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.TextView[@resource-id=\"net.one97.paytm:id/buttonText\" and @text=\"Pay\"]"))).click();
        	
            paymentData.put("status", "success");
        } catch (Exception e) {
            paymentData.put("status", "failed");
            paymentData.put("error", e.getMessage());
            testResults.put("paymentData", paymentData);
            System.out.println("Error in making payment: " + e.getMessage());
            throw e;
        }
        endTime = System.currentTimeMillis();
        long totalTime = endTime - curTime;
        paymentData.put("responseTime", totalTime);
        testResults.put("paymentData", paymentData);
        System.out.println("Time taken to make payment: " + totalTime + " milliseconds");
        curTime = System.currentTimeMillis();
    }
}












//        if (!driver.findElements(By.id("net.one97.paytm:id/bankImageCollapsedView")).isEmpty()) {
//            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("net.one97.paytm:id/selectedBankDownArrowTV"))).click();
//            commandsCompleted += "clickChangeModeDropdown:";
//
//            ui = "new UiSelector().text(\"Paytm Wallet\")";
//            wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui))).click();
//            commandsCompleted += "changeModeToWallet:";
//
//            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("net.one97.paytm:id/proceed"))).click();
//            commandsCompleted += "clickProceed:";
//        }
//        else {
//            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("net.one97.paytm:id/ll_uni_pay"))).click();
//            commandsCompleted += "clickPay:";
//        }
//
//        /* sending money time measurement starts */
//
////        List<MobileElement> elements = driver.findElements(By.id("net.one97.paytm:id/iv_close_icon"));
////        if (!elements.isEmpty()) {
////            elements.get(0).click();
////        }
//
//        ui2 = "net.one97.paytm:id/button_cross";
//        ui = "net.one97.paytm:id/tvRefNum";
//
//        wait.until(ExpectedConditions.or(
//                ExpectedConditions.visibilityOfElementLocated(By.id(ui)),
//                ExpectedConditions.visibilityOfElementLocated(By.id(ui2))));
//        commandsCompleted += "checkingTransactionIdOrButtonCross";
//
//        if (!driver.findElements(By.id(ui2)).isEmpty()) {
//            driver.findElement(By.id(ui2)).click();
//            commandsCompleted += "clickButtonCross";
//        }
//
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(ui))).isDisplayed();
//        commandsCompleted += "checkTransactionId:";
//        /* sending money time measurement stops */
//
//        if (driver.findElements(By.id("net.one97.paytm:id/lavSuccess")).isEmpty()) {
//            testStatusReason = "Payment failed";
//            commandsCompleted += "F";
//        } else {
//            testStatusReason = "Payment successful";
//            commandsCompleted += "P";
//        }
//    } catch (Exception e) {
//        testStatusReason = "Payment Failed\n" + e.toString();
//        throw e;
//    }

