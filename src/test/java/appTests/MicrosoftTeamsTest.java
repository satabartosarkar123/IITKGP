package appTests;

import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;

import java.io.IOException;
import java.net.URL;

import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.MobileBy;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;

public class MicrosoftTeamsTest extends BaseTestClass {
	
	@BeforeClass
	public void sendPing() {
		JSONObject pingData = capturePingData("teams.microsoft.com");
		testResults.put("pingData", pingData);
		cap.setCapability("appPackage", "com.microsoft.teams");
		cap.setCapability("appActivity", "com.microsoft.skype.teams.Launcher");
		try {
		    // Run the rm command without the -f flag
		    ProcessBuilder processBuilder = new ProcessBuilder("adb", "shell", "rm", "/storage/emulated/0/Download/JaJa.pdf");
		    Process process = processBuilder.start();

		    // Capture the exit code
		    int exitCode = process.waitFor();

		    // Check for non-zero exit code, indicating an error (e.g., file not found)
		    if (exitCode != 0) {
		        System.out.println("File does not exist or could not be deleted.");
		    } else {
		        System.out.println("File deleted successfully.");
		    }
		} catch (IOException | InterruptedException e) {
		    System.out.println("An error occurred while trying to delete the file.");
		    e.printStackTrace();
		}
	}
	
	@AfterClass
	public void quitDriver() {
		try {
			terminateApp("com.microsoft.teams");
			saveResultsToFile("MicrosoftTeamsTestResults", testResults);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	

	@Test(priority = 0)
	public void launchMicrosoftTeams() throws Exception {
		JSONObject launchData = new JSONObject();
		try {
			URL url = new URL("http://127.0.0.1:4723");
			driver = new AndroidDriver<MobileElement>(url, cap);
			wait = new WebDriverWait(driver, 180);
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.TextView[@resource-id=\"com.microsoft.teams:id/bb_bottom_bar_title\" and @text=\"Teams\"]")));
			launchData.put("status", "success");
		} catch (Exception e) {
			launchData.put("status", "failed");
			launchData.put("error", e.getMessage());
			testResults.put("launchData", launchData);
			System.out.println("Error in launching MS Teams: " + e.getMessage());
			throw e;
		}
		endTime = System.currentTimeMillis();
		long totalTime = endTime - curTime;
		launchData.put("responseTime", totalTime);
		testResults.put("launchData", launchData);
		System.out.println("Time taken to launch the MS Teams: " + totalTime + " milliseconds");
	}

	@Test(priority = 1, dependsOnMethods = { "launchMicrosoftTeams" })
	public void openTeam() throws Exception {
		JSONObject openTeamData = new JSONObject();
		try {
			driver.findElement(By.xpath("//android.widget.TextView[@resource-id=\"com.microsoft.teams:id/bb_bottom_bar_title\" and @text=\"Teams\"]")).click();
			String ui = "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().className(\"android.widget.TextView\").text(\"Appium test team\"));";
			curTime = System.currentTimeMillis();
			wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui))).click();
			wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//android.widget.TextView[@resource-id=\"com.microsoft.teams:id/teams_channel_text\"]"))).isDisplayed();
			openTeamData.put("status", "success");
		} catch (Exception e) {
			openTeamData.put("status", "failed");
			openTeamData.put("error", e.getMessage());
			testResults.put("openTeamData", openTeamData);
			System.out.println("Error in opening a team: " + e.getMessage());
			throw e;
		}
		endTime = System.currentTimeMillis();
		long totalTime = endTime - curTime;
		openTeamData.put("responseTime", totalTime);
		testResults.put("openTeamData", openTeamData);
		System.out.println("Time taken to open a team: " + totalTime + " milliseconds");
	}

	@Test(priority = 2, dependsOnMethods = { "openTeam" })
	public void openChannel() throws Exception {
		JSONObject openChannelData = new JSONObject();
		curTime = System.currentTimeMillis();
		try {
			wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//android.widget.TextView[@resource-id=\"com.microsoft.teams:id/teams_channel_text\"]"))).click();
			wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//android.widget.TextView[@text=\"POSTS\"]"))).isDisplayed();
			openChannelData.put("status", "success");
		} catch (Exception e) {
			openChannelData.put("status", "failed");
			openChannelData.put("error", e.getMessage());
			testResults.put("openChannelData", openChannelData);
			System.out.println("Error in opening a channel: " + e.getMessage());
			throw e;
			}
		endTime = System.currentTimeMillis();
		long totalTime = endTime - curTime;
		openChannelData.put("responseTime", totalTime);
		testResults.put("openChannelData", openChannelData);
		System.out.println("Time taken to open a channel: " + totalTime + " milliseconds");
		}
	
	@Test(priority = 3, dependsOnMethods = { "openChannel" })
	public void openFiles() throws Exception {
		JSONObject openFilesData = new JSONObject();
		curTime = System.currentTimeMillis();
		try {
			wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//android.widget.TextView[@text=\"FILES\"]"))).click();
			String ui = "new UiSelector().textContains(\"Screenshot\");";
			wait.until(ExpectedConditions.visibilityOfElementLocated(MobileBy.AndroidUIAutomator(ui))).isDisplayed();
			openFilesData.put("status", "success");
		} catch (Exception e) {
			openFilesData.put("status", "failed");
			openFilesData.put("error", e.getMessage());
			testResults.put("openFilesData", openFilesData);
			System.out.println("Error in opening files: " + e.getMessage());
			throw e;
		}
		endTime = System.currentTimeMillis();
		long totalTime = endTime - curTime;
		openFilesData.put("responseTime", totalTime);
		testResults.put("openFilesData", openFilesData);
		System.out.println("Time taken to open files: " + totalTime + " milliseconds");

	}
	
	@Test(priority = 4, dependsOnMethods = { "openFiles" })
	public void downloadFile() throws Exception{
		JSONObject downloadFileData = new JSONObject();
		curTime = System.currentTimeMillis();
		try {
			wait.until(ExpectedConditions.presenceOfElementLocated(
					By.xpath("//android.widget.Button[@content-desc=\"JaJa.pdf file options\"]"))).click();
			
			wait.until(ExpectedConditions.presenceOfElementLocated(
					By.xpath("//android.widget.Button[@text=\"Download\"]"))).click();
			wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//android.widget.TextView[@resource-id=\"com.microsoft.teams:id/snackbar_text\"]")));
			downloadFileData.put("status", "success");
		} catch (Exception e) {
			downloadFileData.put("status", "failed");
			downloadFileData.put("error", e.getMessage());
			testResults.put("downloadFileData", downloadFileData);
			System.out.println("Error in downloading file: " + e.getMessage());
			throw e;
		}
		endTime = System.currentTimeMillis();
		long totalTime = endTime - curTime;
		downloadFileData.put("responseTime", totalTime);
		downloadFileData.put("fileSize", "13.44 MB");
		testResults.put("downloadFileData", downloadFileData);
		System.out.println("Time taken to download file: " + totalTime + " milliseconds");
	}
}
