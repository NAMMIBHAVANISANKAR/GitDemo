import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class StreamsLiveDemo {

	public static void main(String[] args) {
		String iteamName = "Rice";
		WebDriver driver = new ChromeDriver();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.findElement(By.xpath("//tr/th[1]")).click();
//		driver.findElement(By.cssSelector("th[aria-label='Veg/fruit name: activate to sort column descending']")).click();
//		capture all webElement into list
		List<WebElement> elementsList = driver.findElements(By.xpath("//tr/td[1]"));
//		collect(Collectors.toList() = capture all webElements into new(original) list
        List<String> originalList = elementsList.stream().map(s -> s.getText()).collect(Collectors.toList());
        List<String> sortedList = originalList.stream().sorted().collect(Collectors.toList());
        Assert.assertTrue(originalList.equals(sortedList));
        List<String> price;
        do {
        	List<WebElement> rows = driver.findElements(By.xpath("//tr/td[1]"));
        price = rows.stream().filter(s -> s.getText().contains(iteamName)).map( s -> getPrice(s)).collect(Collectors.toList());
        price.forEach(a -> System.out.println(a));
        if(price.size() < 1) {
        	    driver.findElement(By.cssSelector("a[aria-label='Next']")).click();
        }
        }while(price.size() < 1);
	}

	private  static String getPrice(WebElement s) {
		String priceValue = s.findElement(By.xpath("following-sibling::td[1]")).getText();
		return priceValue;
	}

}
