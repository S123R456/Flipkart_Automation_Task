package org.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	public static WebDriver driver;
	
	public void launchBrowser() {
		WebDriverManager.chromedriver().setup();
		
		ChromeOptions option = new ChromeOptions();
		
		option.addArguments("--start-maximized");
		option.addArguments("--disable-notifications");
		
		DesiredCapabilities capabilities = new DesiredCapabilities();
		capabilities.setCapability(ChromeOptions.CAPABILITY, option);
		
		option.merge(capabilities);
		
		driver = new ChromeDriver(option);
		
        driver.manage().timeouts()
        .implicitlyWait(Duration.ofSeconds(10));
	}
    public void closeBrowser() {
        driver.quit();


}
    }
