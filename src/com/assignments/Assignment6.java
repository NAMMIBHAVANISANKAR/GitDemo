package com.assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment6 {

	public static void main(String[] args) {
           WebDriver driver = new ChromeDriver();
           driver.manage().window().maximize();
           driver.get("https://www.rahulshettyacademy.com/AutomationPractice/");
           driver.findElement(By.xpath("//*[@id='checkbox-example']/fieldset/label[2]/input")).click();
           String opt = driver.findElement(By.xpath("//*[@id='checkbox-example']/fieldset/label[2]")).getText();
           WebElement dropDrown = driver.findElement(By.name("dropdown-class-example"));
           Select s = new Select(dropDrown);
           s.selectByVisibleText(opt);
           driver.findElement(By.name("enter-name")).sendKeys(opt);
           driver.findElement(By.id("alertbtn")).click();
           String alretText = driver.switchTo().alert().getText();
           driver.switchTo().alert().accept();
           if(alretText.contains(opt))
        	       System.out.println("test case passed");
           else 
        	       System.out.println("test case failed");
           driver.close();
	}

}
