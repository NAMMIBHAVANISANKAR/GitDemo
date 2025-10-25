import java.util.Arrays;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SSLcheck {

	public static void main(String[] args) {
		ChromeOptions option = new ChromeOptions();// this cls is for Insecured webpages
		option.setAcceptInsecureCerts(true);
		option.setExperimentalOption("excludeSwitchs", Arrays.asList("disable-popup-blocking"));
		// the above line will block all the pop-ups like allow location....
		WebDriver driver = new ChromeDriver(option);
		driver.manage().window().maximize();
		driver.get("https://expired.badssl.com/");
		System.out.println(driver.getTitle());
//		driver.close();

	}

}
