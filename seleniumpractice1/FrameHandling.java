package seleniumpractice1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameHandling {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://ui.vision/demo/webtest/frames/");
		WebElement frame=driver.findElement(By.xpath("//frame[@src='frame_5.html']"));
		driver.switchTo().frame(frame);
		driver.findElement(By.xpath("//input[@name='mytext5']")).sendKeys("Hello");
		driver.findElement(By.tagName("a")).click();
		WebElement logo= driver.findElement(By.xpath("//div[@class='span2']"));
		
		if (logo.isDisplayed()) {
			System.out.println("logo is present");
			
		}
		else {
			System.out.println("logo missing");
		}
	}

}
