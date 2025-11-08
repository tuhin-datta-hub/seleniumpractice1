package seleniumpractice1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class praciceone {

	public static <webDriver> void main(String[] args) {
		
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://mvnrepository.com/");
	String title= driver.getTitle();
	System.out.println("test pass :" + title);
	System.out.println(driver.getCurrentUrl());
	//System.out.println(driver.getPageSource());
	driver.close();
	}

}
