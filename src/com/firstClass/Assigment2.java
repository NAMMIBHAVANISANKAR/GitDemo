package com.firstClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assigment2 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.findElement(By.name("name")).sendKeys("Shankar");
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("nagashankar419@gmail.com");
		driver.findElement(By.id("exampleInputPassword1")).sendKeys("shankar@123");
		driver.findElement(By.id("exampleCheck1")).click();
		WebElement dropDown = driver.findElement(By.id("exampleFormControlSelect1"));
		Select abc  = new Select(dropDown);
		abc.selectByVisibleText("Male");
		driver.findElement(By.className("form-check-label")).click();
		driver.findElement(By.className("form-control")).sendKeys("17/09/2003");
		driver.findElement(By.cssSelector("input[type='submit']")).click();
		System.out.println(driver.findElement(By.cssSelector(".alert-success")).getText());
	}

}
