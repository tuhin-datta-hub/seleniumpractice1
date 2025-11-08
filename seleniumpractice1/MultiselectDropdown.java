package seleniumpractice1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiselectDropdown {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
WebElement color=driver.findElement(By.id("colors"));
Select s=new Select(color);
List<WebElement> allcolors=s.getOptions();

for(WebElement colour:allcolors) {
	String colorname=colour.getText();
	System.out.println(colorname);
	
	if (colorname.equals("Red") || colorname.equals("Blue")) {
		colour.click();
		
	}
	
}

	}

}
