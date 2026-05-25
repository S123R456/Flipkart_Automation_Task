package org.page;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class FlipkartPage {
	WebDriver driver;
	
	public FlipkartPage(WebDriver driver) {
		this.driver = driver;
	}
	
	By searchbox = By.xpath("(//input[contains(@class,'nw1UBF v1zwn25')])[1]");
	
	By mobilename = By.xpath("(//div[contains(@class,'RG5Slk')])[8]");
	By price = By.xpath("");
	
	public void searchMobile(String product) {
		
		driver.findElement(searchbox).sendKeys(product + Keys.ENTER);
		
	}
	public String getMobileName() {
		driver.findElement(mobilename).getText();
		return getMobileName();
	}

	public String getPrice() {
		driver.findElement(price).getText();
		return getPrice();
		}
}
