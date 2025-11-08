package seleniumpractice1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practicethree {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com/");
	
		
		//river.findElement(By.linkText("Continue shopping")).click();
	
		
		driver.findElement(By.name("q")).sendKeys("mobiles",Keys.ENTER);
		System.out.println(driver.getTitle());
		
		driver.close();
	}

}
