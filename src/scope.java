import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class scope {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		WebElement footerSection = driver.findElement(By.id("gf-BIG"));// Limiting webDriver Scope
		System.out.println(footerSection.findElements(By.tagName("a")).size());
		WebElement choosenElement = footerSection.findElement(By.xpath("//table/tbody/tr/td/ul"));
		System.out.println(choosenElement.findElements(By.tagName("a")).size());

		for (int i = 1; i < choosenElement.findElements(By.tagName("a")).size(); i++) {
			String clickLinkTap = Keys.chord(Keys.CONTROL, Keys.ENTER);// this step click on control+enter which we do
																		// manualy so that we can open each link in new
																		// tab
			choosenElement.findElements(By.tagName("a")).get(i).sendKeys(clickLinkTap);
			Thread.sleep(5000L);
		}
		Set<String> abc = driver.getWindowHandles();
		Iterator<String> it = abc.iterator();

		while (it.hasNext()) { // hasNext says next index is present or not
			driver.switchTo().window(it.next()); // next says it should move to next index
			System.out.println(driver.getTitle());
		}
	}

}
