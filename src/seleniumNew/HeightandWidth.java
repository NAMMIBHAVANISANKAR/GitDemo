package seleniumNew;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HeightandWidth {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		WebElement nameBox = driver.findElement(By.cssSelector("[name='name']"));
		System.out.println(nameBox.getRect().height);
		System.out.println(nameBox.getRect().width);
		driver.quit();

	}

}
