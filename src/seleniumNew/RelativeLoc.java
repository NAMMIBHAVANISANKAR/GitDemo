package seleniumNew;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.openqa.selenium.support.locators.RelativeLocator.*;

import org.openqa.selenium.By;

public class RelativeLoc {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		WebElement editBox = driver.findElement(By.cssSelector("[name='name']"));
		System.out.println(driver.findElement(with(By.tagName("label")).above(editBox)).getText());
//		WebElement nameEditBox =driver.findElement(By.cssSelector("[name='name']"));
//		System.out.println(driver.findElement(with(By.tagName("label")).above(nameEditBox)).getText());
		WebElement belowBox = driver.findElement(By.cssSelector("[for='dateofBirth']"));
		driver.findElement(with(By.tagName("input")).below(belowBox)).click();
		
		WebElement toLeft = driver.findElement(By.xpath("//label[text()='Check me out if you Love IceCreams!']"));
         driver.findElement(with(By.tagName("input")).toLeftOf(toLeft)).click();
         
        WebElement toRight = driver.findElement(By.id("inlineRadio1"));
        System.out.println(driver.findElement(with(By.tagName("label")).toRightOf(toRight)).getText());
        driver.close();
	}

}
