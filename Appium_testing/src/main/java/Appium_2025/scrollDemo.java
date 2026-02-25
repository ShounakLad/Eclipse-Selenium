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

public class scrollDemo {
	
	@Test
	public void AppiumTest() throws MalformedURLException, URISyntaxException, InterruptedException
{
	
	
	UiAutomator2Options options =new UiAutomator2Options();
	options.setDeviceName("Shounak Pixel 7 API 36");
	options.setApp("C:\\Users\\Arjun\\AndroidStudioProjects\\APKFiles\\resources\\ApiDemos-debug.apk");
	AndroidDriver driver =new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));											// Global wait
	
	
	driver.findElement(AppiumBy.accessibilityId("Views")).click();
	// Scroll
	
//	driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"WebView\"));"));
	Thread.sleep(3000);
	

 // scroll by coordinates------------------------------------------
	
	boolean canScrollMore;
	do {canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
		    "left", 100, "top", 100, "width", 200, "height", 200,
		    "direction", "down",
		    "percent", 1.0
		));
	}while(canScrollMore);
	
	
	
	}		

}
