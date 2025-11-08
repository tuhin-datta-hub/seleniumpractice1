package seleniumpractice1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class locator {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
	    driver.get("https://demoblaze.com/");
		List<WebElement> links=driver.findElements(By.tagName("a"));
		int totalLink=links.size();
		System.out.println("total no of links :"+totalLink);
		//System.out.println(links);
		ArrayList ar=new ArrayList();
		for(WebElement link:links) {
			ar.add(link.getAttribute("href"));
		}
		System.out.println(ar);
		if (totalLink==100) {
			System.out.println("True");
		
			
		}
		else {
			System.out.println("False");
		}
	 List<WebElement>   images= driver.findElements(By.tagName("img"));
	 System.out.println("total no of image present :"+images.size());
	 driver.findElement(By.linkText("Contact")).click();
	 Thread.sleep(2000);
	 driver.quit();
	}

}
