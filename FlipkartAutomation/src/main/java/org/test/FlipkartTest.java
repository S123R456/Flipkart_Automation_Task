package org.test;

import org.base.BaseClass;
import org.page.FlipkartPage;
import org.utilities.ConfigReader;
import org.utilities.ExcelWriter;

public class FlipkartTest  extends BaseClass{
	
	public static void main(String[] args) {
	BaseClass base = new BaseClass();
	
	base.launchBrowser();
	
	ConfigReader config = new ConfigReader();
	
	driver.get(config.getProperty("url"));
	
    FlipkartPage page =
            new FlipkartPage(driver);
    page.searchMobile(
            config.getProperty("searchProduct"));
    
    try {
        Thread.sleep(3000);
    } catch (Exception e) {

    }
    String mobileName =
            page.getMobileName();

    String price =
            page.getPrice();

    String storage = "128 GB";
    String battery = "6000 mAh";

    ExcelWriter.writeData(
            mobileName,
            price,
            storage,
            battery);

    printTable(
            mobileName,
            price,
            storage,
            battery);

    base.closeBrowser();
	}
    public static void printTable(String name,
            String price,
            String storage,
            String battery) {

System.out.println(
"------------------------------------------------------------");

System.out.printf(
"%-30s %-15s %-12s %-12s%n",
"Mobile Name",
"Price",
"Storage",
"Battery");

System.out.println(
"------------------------------------------------------------");

System.out.printf(
"%-30s %-15s %-12s %-12s%n",
name,
price,
storage,
battery);

System.out.println(
"------------------------------------------------------------");

}
    
}
