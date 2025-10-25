package com.assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AssignmentSuggessionBox {

	public static void main(String[] args) throws InterruptedException {
		  String ind = "India";
          WebDriver driver = new ChromeDriver();
          driver.manage().window().maximize();
          driver.get("https://rahulshettyacademy.com/AutomationPractice/");
          driver.findElement(By.id("autocomplete")).sendKeys("Ind");
          Thread.sleep(5000);
          List<WebElement> items = driver.findElements(By.cssSelector("#ui-id-1"));
          
          for(int i = 0; i < items.size();i++) {
        	      if(items.get(i).getText().contains(ind)) {
        	    	  Actions a = new Actions(driver);
        	    	  a.moveToElement(items.get(i)).click().build().perform();
        	      }
          }
          
         driver.close(); 
	}

}
