package appTests;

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

public class NetworkCellInfoLiteTest extends BaseTestClass {

	@BeforeClass
	public void setAppCapabilites() {
		cap.setCapability("appPackage", "com.wilysis.cellinfolite");
		cap.setCapability("appActivity", "com.wilysis.cellinfo.Arxikh");
	}
	
	@AfterClass
	public void quitDriver() {
		try {
			terminateApp("com.wilysis.cellinfolite");
			saveResultsToFile("PhysicalParametersTest", testResults);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	

	@Test(priority = 0)
	public void launchNetworkCellInfoLite() throws Exception {
		JSONObject launchData = new JSONObject();
		URL url = new URL("http://127.0.0.1:4723");
		driver = new AndroidDriver<MobileElement>(url, cap);
		wait = new WebDriverWait(driver, 120);
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.TextView[@text=\"GAUGE\"]")));
			launchData.put("status", "success");
		} catch (Exception e) {
			launchData.put("status", "failed");
			launchData.put("error", e.getMessage());
			testResults.put("launchData", launchData);
			System.out.println("Error in launching Network Cell Info Lite: " + e.getMessage());
			throw e;
		}
		endTime = System.currentTimeMillis();
		long totalTime = endTime - curTime;
		launchData.put("responseTime", totalTime);
		testResults.put("launchData", launchData);
		System.out.println("Time taken to launch the Network Cell Info Lite: " + totalTime + " milliseconds");
		curTime = System.currentTimeMillis();
	}
	
	@Test(priority = 2, dependsOnMethods = { "getPhysicalParameters" })
	public void getNetworkParameters() throws Exception {
        JSONObject networkParamsData = new JSONObject();
        try {
            driver.findElement(By.xpath("//android.widget.TextView[@text=\"SPEED\"]")).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.wilysis.cellinfolite:id/startTestButton"))).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("com.wilysis.cellinfolite:id/title_tv")));
            
			MobileElement downloadSpeed = driver.findElement(By.id("com.wilysis.cellinfolite:id/download_tv"));
			String speed_val = downloadSpeed.getText();
			System.out.println("Speed value: " + speed_val);
			networkParamsData.put("Download_Speed", speed_val);
			
			MobileElement uploadSpeed = driver.findElement(By.id("com.wilysis.cellinfolite:id/upload_tv"));
			String uploadSpeed_val = uploadSpeed.getText();
			System.out.println("Upload Speed value: " + uploadSpeed_val);
			networkParamsData.put("Upload_Speed", uploadSpeed_val);
			
			MobileElement ping = driver.findElement(By.id("com.wilysis.cellinfolite:id/ping_tv"));
			String ping_val = ping.getText();
			System.out.println("Ping value: " + ping_val);
			networkParamsData.put("Ping", ping_val);
			
			MobileElement jitter = driver.findElement(By.id("com.wilysis.cellinfolite:id/jitter_tv"));
			String jitter_val = jitter.getText();
			System.out.println("Jitter value: " + jitter_val);
			networkParamsData.put("Jitter", jitter_val);
			
			MobileElement type = driver.findElement(By.id("com.wilysis.cellinfolite:id/network_tv"));
			String type_val = type.getText();
			System.out.println("Network Type value: " + type_val);
			networkParamsData.put("Network_Type", type_val);
			
			networkParamsData.put("status", "success");
			
			driver.findElement(By.id("com.wilysis.cellinfolite:id/done_button")).click();
		} catch (Exception e) {
			networkParamsData.put("status", "failed");
			networkParamsData.put("error", e.getMessage());
			testResults.put("networkParamsData", networkParamsData);
			System.out.println("Error in getting network parameters: " + e.getMessage());
			throw e;
		}
        endTime = System.currentTimeMillis();
        long totalTime = endTime - curTime;
        networkParamsData.put("responseTime", totalTime);
        testResults.put("networkParamsData", networkParamsData);
        System.out.println("Time taken to get network parameters: " + totalTime + " milliseconds");
	}
	
	@Test(priority = 1, dependsOnMethods = { "launchNetworkCellInfoLite" })
	public void getPhysicalParameters() throws Exception {
		JSONObject testset = new JSONObject();
		try {
			driver.findElement(By.xpath("//android.widget.TextView[@text=\"RAW\"]")).click();
			Thread.sleep(1000);
			MobileElement networkOperator = driver.findElement(By.id("com.wilysis.cellinfolite:id/nw_operator"));
			String operatorValue = networkOperator.getText();
			System.out.println("Operator name: " + operatorValue);
			testset.put("OperatorName", operatorValue);
			for(int i=0;i<5;i++) {
				String test = "test_" + i;
				JSONObject physicalParamsData = new JSONObject();
				//RSRP
				try {
					MobileElement rsrp = driver.findElement(By.id("com.wilysis.cellinfolite:id/tv_dbm"));
					String rsrp_val = rsrp.getText();
					System.out.println("RSRP value: " + rsrp_val);
					physicalParamsData.put("RSRP", rsrp_val);
				} catch (Exception e) {
					
				}
				//ASU
				try {
					MobileElement asu = driver.findElement(By.id("com.wilysis.cellinfolite:id/tv_asu"));
					String asu_val = asu.getText();
					System.out.println("ASU value: " + asu_val);
					physicalParamsData.put("ASU", asu_val);
				} catch (Exception e) {
					
				}
                //Power
				try {
					MobileElement power = driver.findElement(By.id("com.wilysis.cellinfolite:id/tv_power"));
					String power_val = power.getText();
					System.out.println("power value: " + power_val);
					physicalParamsData.put("Power", power_val);
				} catch (Exception e) {
					
				}
				//RSRQ
				try {
					MobileElement rsrq = driver.findElement(By.id("com.wilysis.cellinfolite:id/tv_rsrq"));
					String rsrq_val = rsrq.getText();
					System.out.println("RSRQ value: " + rsrq_val);
					physicalParamsData.put("RSRQ", rsrq_val);
				} catch (Exception e) {
					
				}
				//RSSNR
				try {
					MobileElement rssnr = driver.findElement(By.id("com.wilysis.cellinfolite:id/tv_snr"));
					String rssnr_val = rssnr.getText();
					System.out.println("RSSNR value: " + rssnr_val);
					physicalParamsData.put("RSSNR", rssnr_val);
				} catch (Exception e) {
					
				}
				//Band
				try {
					MobileElement band = driver.findElement(By.id("com.wilysis.cellinfolite:id/tv_band"));
					String band_val = band.getText();
					System.out.println("Band value: " + band_val);
					physicalParamsData.put("Band", band_val);
				} catch (Exception e) {
					
				}
				//SS_RSRP
				try {
					MobileElement ss_rsrp = driver.findElement(By.id("com.wilysis.cellinfolite:id/tv_ss_rsrp"));
					String ss_rsrp_val = ss_rsrp.getText();
					System.out.println("SS_RSRP value: " + ss_rsrp_val);
					physicalParamsData.put("SS_RSRP", ss_rsrp_val);
				} catch (Exception e) {
					
				}
				//SS_RSRQ
				try {
					MobileElement ss_rsrq = driver.findElement(By.id("com.wilysis.cellinfolite:id/tv_ss_rsrq"));
					String ss_rsrq_val = ss_rsrq.getText();
					System.out.println("SS_RSRQ value: " + ss_rsrq_val);
					physicalParamsData.put("SS_RSRQ", ss_rsrq_val);
				} catch (Exception e) {
					
				}
				//SS_SINR
				try {
					MobileElement ss_sinr = driver.findElement(By.id("com.wilysis.cellinfolite:id/tv_ss_sinr"));
					String ss_sinr_val = ss_sinr.getText();
					System.out.println("SS_SINR value: " + ss_sinr_val);
					physicalParamsData.put("SS_SINR", ss_sinr_val);
				} catch (Exception e) {
					
				}
				testset.put(test, physicalParamsData);
				Thread.sleep(1000);
			}
			
			
		testset.put("status", "success");
		} catch (Exception e) {
			testset.put("status", "failed");
			testset.put("error", e.getMessage());
			testResults.put("physicalParamsData", testset);
			System.out.println("Error in getting physical parameters: " + e.getMessage());
			throw e;
		}
		testResults.put("physicalParamsData", testset);
	}
}
