package com.assignments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class selIntro {

	public static void main(String[] args) {
		String name = "Royal enfield";
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		driver.get("https://www.google.com/?zx=1760424027242&no_sw_cr=1");
//		driver.findElement(By.id("APjFqb")).sendKeys(name);
//		driver.findElement(By.cssSelector(".gLFyf")).sendKeys(name);/
		driver.findElement(By.cssSelector("#APjFqb")).sendKeys(name);
//		System.out.println(driver.findElement(By.cssSelector("input.gNO89b ")).getText());
		System.out.println(driver.findElement(By.cssSelector("(input[name='btnI'])[2]")).getText());
//		driver.close();
	}

}
