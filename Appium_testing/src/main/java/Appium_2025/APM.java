package Appium_2025;
import static org.testng.Assert.assertEquals;

import java.io.File;
		import java.net.MalformedURLException;
		import java.net.URI;
		import java.net.URISyntaxException;
		import java.net.URL;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
		import io.appium.java_client.android.options.UiAutomator2Options;
		import io.appium.java_client.service.local.AppiumDriverLocalService;
		import io.appium.java_client.service.local.AppiumServiceBuilder;



public class APM extends BaseTest {

	
			@Test
			public void AppiumTest() throws MalformedURLException, URISyntaxException, InterruptedException
			{
				UiAutomator2Options options =new UiAutomator2Options();
				options.setDeviceName("Shounak Pixel 7 API 36");
				options.setApp("C:\\Users\\Arjun\\AndroidStudioProjects\\APKFiles\\resources\\ApiDemos-debug.apk");
				AndroidDriver driver =new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
				
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));											// Global wait
				
				
				driver.findElement(AppiumBy.accessibilityId("Preference")).click();
				
				driver.findElement(AppiumBy.xpath("//android.widget.TextView[@content-desc=\"3. Preference dependencies\"]")).click();
				Thread.sleep(2000);
					
				driver.findElement(By.id("android:id/checkbox")).click();
				
				Thread.sleep(2000);
				driver.findElement(By.xpath("//android.widget.ListView[@resource-id='android:id/list']/android.widget.LinearLayout[2]/android.widget.RelativeLayout")).click();
				
				String alertName = driver.findElement(AppiumBy.id("android:id/alertTitle")).getText();
				Assert.assertEquals(alertName, "WiFi settings");
				Thread.sleep(2000);
				driver.findElement(AppiumBy.id("android:id/edit")).sendKeys("Shounak");
				
				Thread.sleep(2000);
				driver.findElement(AppiumBy.id("android:id/button1")).click();
				
				Thread.sleep(3000);
				
				}		
}
