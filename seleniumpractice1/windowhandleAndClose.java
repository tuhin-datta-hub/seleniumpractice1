package seleniumpractice1;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowhandleAndClose {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://testautomationpractice.blogspot.com/");

		driver.findElement(By.id("Wikipedia1_wikipedia-search-input")).sendKeys("selenium", Keys.ENTER);

		List<WebElement> links = driver.findElements(By.xpath("//div[@id=\"Wikipedia1_wikipedia-search-results\"]//a | //a[text()='More »']"));
		int totallink = links.size();
		System.out.println(totallink);
		if (totallink == 6) {
			System.out.println("TC pass");
		} else {
			System.out.println("TC fail");
		}
		for (WebElement eachlink : links) 
		{
			eachlink.click();

		}

		Set<String> windowId = driver.getWindowHandles();
//List<String> winIDS=new ArrayList(windowId);
		System.out.println(windowId);

		for (String eachID : windowId) {

			String title = driver.switchTo().window(eachID).getTitle();
			System.out.println(title);
			System.out.println(driver.switchTo().window(eachID).getCurrentUrl());

			if (title.equals("Selenium (software) - Wikipedia") || title.equals("Selenium - Wikipedia")) {
				driver.close();

			}
		}

	}

}
