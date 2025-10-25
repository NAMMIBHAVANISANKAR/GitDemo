import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Filter {

	public static void main(String[] args) {
		String item = "Rice";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		driver.findElement(By.cssSelector("[href='#/offers']")).click();
		Set<String> windows = driver.getWindowHandles();
		Iterator<String> it = windows.iterator();
		String parent = it.next();
		String child = it.next();
		driver.switchTo().window(child);
		driver.findElement(By.id("search-field")).sendKeys(item);
		List<WebElement> veggies =  driver.findElements(By.xpath("//tr/td[1]"));
//		System.out.println(veggies);
		List<WebElement> vegItems = veggies.stream().filter(veg -> veg.getText().contains(item))
				.collect(Collectors.toList());
		Assert.assertEquals(veggies, vegItems);
		driver.close();
		driver.switchTo().window(parent);
		driver.close();

	}

}
