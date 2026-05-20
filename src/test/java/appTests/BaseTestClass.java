package appTests;

import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.json.JSONObject;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;

public class BaseTestClass {
	
	static AndroidDriver<MobileElement> driver;
	long startTime;
	long curTime;
	long endTime;
	DesiredCapabilities cap = new DesiredCapabilities();
	JSONObject testResults = new JSONObject();
	WebDriverWait wait;
	LocalDateTime now;
	
	@BeforeClass()
	public void initializeTest() {
		JSONObject metadata = new JSONObject();

        // Capture the current timestamp
        now = LocalDateTime.now();
        metadata.put("timestamp", now.toString());

        // Capture location (latitude, longitude)
        JSONObject locationData = getlocation();
        metadata.put("location", locationData);

        testResults.put("metadata", metadata);
        
		startTime = System.currentTimeMillis();
		curTime = System.currentTimeMillis();
		cap.setCapability("deviceName", "OnePlus 12R");
		cap.setCapability("udid", "d3f6c9de");
		cap.setCapability("platformVersion", "14");
		cap.setCapability("platformName", "Android");
		cap.setCapability("automationName", "UiAutomator2");
		cap.setCapability("noReset", true);
		cap.setCapability("fullReset", false);
		cap.setCapability("autoGrantPermissions", true);
		cap.setCapability("autoAcceptAlerts", true);
		cap.setCapability("appium:forceAppLaunch", true);
	}
	
	@AfterClass
	public void noteTime() {
		endTime = System.currentTimeMillis();
		long totalTime = endTime - startTime;
		System.out.println("Time taken for entire test: " + totalTime + " milliseconds");
//		I want to add end time in metadata json object inside the testResults json object
		JSONObject metadata = testResults.getJSONObject("metadata");
		metadata.put("end_time", LocalDateTime.now().toString());
		testResults.put("metadata", metadata);
//		System.out.println(testResults);
	}
	
	public static void terminateApp(String appPackage) {
		try {
			driver.terminateApp(appPackage);
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		driver.quit();
	}
	
	public static void saveResultsToFile(String appName, JSONObject results) {
        // Define the file path with the app name as the file name
        String filePath = "/home/jetson/5G_test_workspace/5GTestApp/AppTestLogs/" + appName + "_log.json";

        try (FileWriter file = new FileWriter(filePath, true)) { // Append mode set to true
            // Append the JSON data to the log file
            file.write(results.toString(4)); // Pretty-print with 4-space indentation
            file.write("\n"); // Add newline for each log entry
            System.out.println("Data logged for app: " + appName);

        } catch (IOException e) {
            System.err.println("Error writing log for app: " + appName);
            e.printStackTrace();
        }	    

	}
	
	public static JSONObject getGeoTime() {
		JSONObject geoTime = new JSONObject();
		geoTime.put("location", getlocation());
		geoTime.put("time", LocalDateTime.now().toString());
		return geoTime;
	}

	
	
	
	public static JSONObject capturePingData(String url) {
		JSONObject pingData = new JSONObject();
        try {
            // Execute the ping command
            Process process = Runtime.getRuntime().exec("adb shell ping -c 5 " + url);
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;

            // Pattern to match TTL and time for each ping response
            Pattern patternTTLTime = Pattern.compile("ttl=(\\d+)\\s+time=([\\d.]+)\\s+ms");
            // Pattern to match min/avg/max RTT from the final statistics line
            Pattern patternRTT = Pattern.compile("rtt min/avg/max/mdev = ([\\d.]+)/([\\d.]+)/([\\d.]+)");

            System.out.println("Pinging " + url + "...");

            // Initialize variables to store TTL and RTT data
            int ttlSum = 0;
            int ttlCount = 0;
            String minRTT = "", avgRTT = "", maxRTT = "";

            // Read each line from the ping command output
            double prev = 0, curr = 0, diffsum = 0;
            while ((line = reader.readLine()) != null) {
                System.out.println(line); // Print full line for debugging purposes

                // Match TTL and time in each ping response
                Matcher matcherTTLTime = patternTTLTime.matcher(line);
                if (matcherTTLTime.find()) {
                    String ttl = matcherTTLTime.group(1);
                    String time = matcherTTLTime.group(2);
                    System.out.println("TTL: " + ttl + " | Time: " + time + " ms");
                    prev = curr;
                    curr = Double.parseDouble(time);
                    if (prev != 0) {
						diffsum += Math.abs(curr - prev);
					}
                    // Accumulate TTL values
                    ttlSum += Integer.parseInt(ttl);
                    ttlCount++;
                }

                // Match RTT values in the final statistics line
                Matcher matcherRTT = patternRTT.matcher(line);
                if (matcherRTT.find()) {
                    minRTT = matcherRTT.group(1);
                    avgRTT = matcherRTT.group(2);
                    maxRTT = matcherRTT.group(3);
                }
            }
            double jitter = (double) diffsum / (ttlCount - 1);
            System.out.println("jitter: " + jitter);
            pingData.put("jitter", jitter);

            // Calculate the average TTL if we captured TTL values
            double avgTTL = ttlCount > 0 ? (double) ttlSum / ttlCount : 0;
            System.out.println("Average TTL: " + avgTTL);
            pingData.put("avgTTL", avgTTL);
            // Print RTT data
            System.out.println("RTT (min/avg/max): " + minRTT + "/" + avgRTT + "/" + maxRTT);
            pingData.put("minRTT", minRTT);
            pingData.put("avgRTT", avgRTT);
            pingData.put("maxRTT", maxRTT);
        } catch (IOException e) {
        	pingData.put("error", e);
            e.printStackTrace();
        }
        return pingData;
	}
	


	public static JSONObject getlocation() {
        JSONObject locationData = new JSONObject();
        String s = null;
        BufferedReader stdError = null;
		try {
			Process p = Runtime.getRuntime().exec(
					"adb shell am broadcast -a io.appium.settings.location -n io.appium.settings/.receivers.LocationInfoReceiver");
			BufferedReader stdInput = new BufferedReader(new InputStreamReader(p.getInputStream()));
			stdError = new BufferedReader(new InputStreamReader(p.getErrorStream()));
			
			StringBuilder st = new StringBuilder();
			while ((s = stdInput.readLine()) != null) {
				st.append(s);
				System.out.println(s.trim());
			}
			
	        /*The first value in the returned data string is the current latitude, the second is the longitude
	        and the last one is the altitude. An empty string is returned if the data cannot be retrieved
	        (more details on the failure cause can be found in the logcat output).*/
			String st1 = (st.toString());
			String latitude = st1.split(" ")[9];
			latitude = latitude.substring(6, latitude.length());
			String longitude = st1.split(" ")[10];
			String altitude = st1.split(" ")[11];
			altitude = altitude.substring(0, altitude.length() - 1);
			locationData.put("status", "success");
			locationData.put("latitude", latitude);
			locationData.put("longitude", longitude);
			locationData.put("altitude", altitude);
			System.out.println("Latitide : " + latitude + " Longitude : " + longitude + " Altitude : " + altitude);
			
		} catch (Exception e) {
			locationData.put("status", "failed");
			locationData.put("error", e.getMessage());
			try {
				while ((s = stdError.readLine()) != null) {
					System.out.println("Here is the standard error of the command (if any):\n");
					System.out.println(s.trim());
					locationData.put("std_err", s.trim());
				}
			} catch (IOException e1) {
                    e1.printStackTrace();
                
			}
			System.out.println("Error in getting location");
		}
		return locationData;
	}
}
