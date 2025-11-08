package seleniumpractice1;

import java.awt.Checkbox;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckboxAndAlert {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		List<WebElement> cbox=driver.findElements(By.xpath("//table[@id='productTable']//input[@type='checkbox']"));
	System.out.println(cbox.size());	

	/*for(WebElement checkbox:cbox) {
		checkbox.click();
		
	}*/
	
	for(int i=2;i<cbox.size();i++)
	{
		cbox.get(i).click();
		
	}
	Thread.sleep(3000);
	for(int i=0;i<cbox.size();i++)
	{
		
	//	cbox.get(i).click();
		if (cbox.get(i).isSelected()) {
			cbox.get(i).click();
		}
		
	}
	driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
	driver.findElement(By.className("signin-btn")).click();
Alert	alert=driver.switchTo().alert();
System.out.println(alert);
alert.accept();
	
	}

}
