package seleniumpractice1;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class locatorstwo {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoblaze.com/index.html");
		driver.findElement(By.cssSelector("a[data-target='#exampleModal']")).click();
		driver.findElement(By.cssSelector("#recipient-email")).sendKeys("td@gmail.com",Keys.TAB,"Tuhin");
	}

}
