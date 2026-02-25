package Appium_2025;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class BaseTest {
	
	public AndroidDriver driver;
	
	@BeforeClass
	public void configureAppium() throws MalformedURLException, URISyntaxException {
		
			//		AppiumDriverLocalService service =new AppiumServiceBuilder().withAppiumJS(new File "C:\\Users\\Arjun\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js")
			//		.withIPAdress("127.0.0.1").usingPort(4723).build();
		
		
		
		
	}
	
	@AfterClass
	public void tearDown() {
		
		//	driver.quit();
		//	service.stop();
	}

}
