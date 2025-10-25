package com.firstClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentASHMONK {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
        WebDriver driver = new ChromeDriver();
        driver.get("https://ashmonk.com/?customer_posted=true#ContactFooter");
        driver.findElement(By.id("CardLink-template--19186430542021__featured_collection-8430875148485")).click();
        driver.findElement(By.xpath("//label[@for='template--19186430705861__main-1-2']")).click();
        driver.findElement(By.cssSelector("button[id='ProductSubmitButton-template--19186430705861__main'] span")).click();
        Thread.sleep(3000);
        driver.findElement(By.cssSelector(".link.button-label")).click();
	}

}
