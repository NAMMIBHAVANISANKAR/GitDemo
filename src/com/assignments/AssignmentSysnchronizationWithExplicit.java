package com.assignments;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AssignmentSysnchronizationWithExplicit {

	public static void main(String[] args) {
		String userName = "rahulshettyacademy";
		String password = "learning";
		WebDriver driver = new ChromeDriver();
		WebDriverWait w = new WebDriverWait(driver,Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		driver.findElement(By.id("username")).sendKeys(userName);
		driver.findElement(By.id("password")).sendKeys(password);
		driver.findElement(By.xpath("(//span[@class='checkmark'])[2]")).click();
		w.until(ExpectedConditions.visibilityOfElementLocated(By.id("okayBtn")));
		driver.findElement(By.id("okayBtn")).click();
		Select dropDown = new Select(driver.findElement(By.cssSelector("select[data-style='btn-info']")));
		dropDown.selectByValue("consult");
		driver.findElement(By.id("terms")).click();
		driver.findElement(By.id("signInBtn")).click();
		w.until(ExpectedConditions.visibilityOfElementLocated(By.partialLinkText("Checkout")));
		
		List<WebElement> items = driver.findElements(By.cssSelector(".btn.btn-info"));
		driver.switchTo().alert().accept();
		for (int i = 0; i < items.size(); i++) {

		items.get(i).click();

		}
		w.until(ExpectedConditions.visibilityOfElementLocated(By.partialLinkText("Checkout")));
		driver.findElement(By.partialLinkText("Checkout")).click();
		
//		driver.switchTo().alert().dismiss();

	}

}
