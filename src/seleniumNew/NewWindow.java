package seleniumNew;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewWindow {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		// this is for open in new tab or can also new WINDOW
		driver.switchTo().newWindow(WindowType.TAB);
		Set<String> handels = driver.getWindowHandles();
		Iterator<String>it = handels.iterator();
		String parent = it.next();
		String child = it.next();
		driver.switchTo().window(child);
		driver.get("https://rahulshettyacademy.com/");
		String name = driver.findElements(By.cssSelector("a[href*='https://courses.rahulshettyacademy.com/p/']")).get(1).getText();
		driver.switchTo().window(parent);
	    WebElement courseName = driver.findElement(By.cssSelector("[name='name']"));
	    courseName.sendKeys(name);
//	    this is for ScreenShort
	    File src = courseName.getScreenshotAs(OutputType.FILE);
	    FileUtils.copyFile(src, new File("logo.png"));
	    driver.quit();
	}

}
