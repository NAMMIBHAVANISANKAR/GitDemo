import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screenshort {

	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
//          driver.manage().window().maximize();
//          driver.manage().deleteAllCookies();
//          driver.manage().deleteCookieNamed("exampleNameOfCookie");
		driver.get("https://www.google.com/");
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File("C:\\Users\\nagas\\OneDrive\\Pictures\\Screenshots.png"));
		driver.close();
	}

}
