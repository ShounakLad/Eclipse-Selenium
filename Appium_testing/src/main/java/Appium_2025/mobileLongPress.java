package Appium_2025;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class mobileLongPress {
	
	@Test
	public void AppiumTest() throws MalformedURLException, URISyntaxException, InterruptedException
{
	
	
	UiAutomator2Options options =new UiAutomator2Options();
	options.setDeviceName("Shounak Pixel 7 API 36");
	options.setApp("C:\\Users\\Arjun\\AndroidStudioProjects\\APKFiles\\resources\\ApiDemos-debug.apk");
	AndroidDriver driver =new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));											// Global wait
	
	//Views->Expandable lists ->1. Custom adapter -> People names (Long press)
	driver.findElement(AppiumBy.accessibilityId("Views")).click();
	
	driver.findElement(AppiumBy.xpath("//android.widget.TextView[@content-desc=\"Expandable Lists\"]")).click();

	driver.findElement(AppiumBy.accessibilityId("1. Custom Adapter")).click();
	
	//All the gesture are available at -->  https://github.com/appium/appium-uiautomator2-driver/blob/master/docs/android-mobile-gestures.md
	
	WebElement ele= driver.findElement(By.xpath("//android.widget.TextView[@text=\"People Names\"]"));
	
	((JavascriptExecutor) driver).executeScript("mobile: longClickGesture", ImmutableMap.of(
		    "elementId", ((RemoteWebElement) ele).getId(), "duration",2000
		));
	
	
	String alertName = driver.findElement(AppiumBy.xpath("//android.widget.TextView[@resource-id=\"android:id/title\" and @text=\"Sample menu\"]")).getText();
	Assert.assertEquals(alertName, "Sample menu");

	
	Assert.assertTrue(driver.findElement(AppiumBy.xpath("//android.widget.TextView[@resource-id=\"android:id/title\" and @text=\"Sample menu\"]")).isDisplayed());


	
	}		
}
