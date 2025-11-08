package seleniumpractice1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PaginationHandle {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://testautomationpractice.blogspot.com/");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 2500);");

		int page_count = driver.findElements(By.xpath("//ul[@id='pagination']//li")).size();
		System.out.println(page_count);
		int row_count = driver.findElements(By.xpath("//table[@id='productTable']//tbody//tr")).size();

		for (int p = 1; p <= page_count; p++) {
			WebElement active_page = driver.findElement(By.xpath("//ul[@id='pagination']//li[" + p + "]"));
			active_page.click();
			for (int r = 1; r <= row_count; r++) {
				String money = driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr[" + r + "]//td[3]")).getText();
				double price = Double.parseDouble(money.replace("$", " "));
				// System.out.println(price);
				if (price < 10.0) {
					WebElement checkbox = driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr[" + r + "]//td[4]//input"));

					checkbox.click();
					String ProductName = driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr[" + r + "]//td[2]")).getText();
					String Price = driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr[" + r + "]//td[3]")).getText();
					System.out.println(ProductName + "-----> " + Price);

					// Thread.sleep(500);

				}
			}
		}
		driver.quit();
	}

}
