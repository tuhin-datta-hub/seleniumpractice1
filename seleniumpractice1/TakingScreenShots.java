package seleniumpractice1;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class TakingScreenShots {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com/");
		
		TakesScreenshot ts=(TakesScreenshot) driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File trg=new File("./ScreenShots/hoepage.png");
		src.renameTo(trg);
		
		
		WebElement img=driver.findElement(By.xpath("//a[@aria-label='Mobiles & Tablets']"));
		
		File img_src=img.getScreenshotAs(OutputType.FILE);
		File img_trg=new File("./ScreenShots/mobile&tab.png");
		FileHandler.copy(img_src, img_trg);
		
		
		
		driver.quit();

	}

}
