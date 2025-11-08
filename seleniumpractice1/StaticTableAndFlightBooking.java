package seleniumpractice1;

import java.awt.Window;
import java.sql.Array;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.support.ui.Select;

public class StaticTableAndFlightBooking {

	public static void main(String[] args) {
		

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://blazedemo.com/");
	WebElement	From=driver.findElement(By.xpath("//select[@name='fromPort']"));
	From.click();
	Select s1=new Select(From);
	s1.selectByIndex(3);
	driver.findElement(By.xpath("//select[@name='toPort']")).click();
	driver.findElement(By.xpath("//option[@value='London']")).click();
	driver.findElement(By.xpath("//input[@value='Find Flights']")).click();
	List<WebElement> row=driver.findElements(By.xpath("//table[@class='table']/tbody/tr"));
	List<WebElement> col=driver.findElements(By.xpath("//table[@class='table']//th"));

	ArrayList<String> ar=new ArrayList();
	for(int r=2;r<=row.size();r++)
	{
	String	price=driver.findElement(By.xpath("//table[@class='table']//tr["+r+"]/td[6]")).getText();
	
ar.add(price);

	}
	System.out.println(ar);
	Collections.sort(ar);
	System.out.println(ar);
	String lowest_price=ar.get(0);
	for(int r=2;r<=row.size();r++) {
		String	price=driver.findElement(By.xpath("//table[@class='table']//tr["+r+"]/td[6]")).getText();
		
		
		if (price.equals(lowest_price)) {
			WebElement chooseflight=driver.findElement(By.xpath("//table[@class='table']//tr["+r+"]//td[1]"));
			chooseflight.click();
			break;
		}
	}
	// Scroll down (if needed)
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0, 600);");

			// Click purchase button
			driver.findElement(By.xpath("//input[@type='submit']")).click();

			// Confirm purchase header
			String confirmationText = driver.findElement(By.xpath("//h1[contains(text(),'purchase')]")).getText();
			System.out.println("Confirmation: " + confirmationText);

			driver.quit();
	}
}

