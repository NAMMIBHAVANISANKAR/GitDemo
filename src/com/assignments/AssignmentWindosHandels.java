package com.assignments;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentWindosHandels {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/");
		driver.findElement(By.linkText("Multiple Windows")).click();
		driver.findElement(By.linkText("Click Here")).click();
		Set<String> windos = driver.getWindowHandles();
		Iterator<String> it = windos.iterator();
		String parentWindo = it.next();
		String childWindo = it.next();
		driver.switchTo().window(childWindo);
		System.out.println(driver.findElement(By.xpath("//div[@class='example']/h3")).getText());
		driver.switchTo().window(parentWindo);
		System.out.println(driver.findElement(By.cssSelector("div[class='example'] h3")).getText());
		driver.close();
		driver.switchTo().window(childWindo).close();

	}

}
