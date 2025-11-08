package seleniumpractice1;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class simpleDropdown {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/");
	WebElement cd=driver.findElement(By.id("country-list"));
	cd.click();
		Select s=new Select(cd);
	List<WebElement>	Coptions=s.getOptions();
	System.out.println(Coptions.size());
driver.findElement(By.xpath("//option[@value='4']")).click();
	
	WebElement sd=driver.findElement(By.id("state-list"));
	sd.click();
	Select ss=new Select(sd);
	ss.selectByValue("23");
List<WebElement>	states=ss.getOptions();
	System.out.println("-----Country present in dropdown------");
	for(WebElement cop:Coptions) {
	String	country=cop.getText();
	
	System.out.println(country);
	
	
	}
	System.out.println("----States are----");
for(WebElement state:states) {
		
		System.out.println(state.getText());
	}
	
		driver.close();
	}

}
