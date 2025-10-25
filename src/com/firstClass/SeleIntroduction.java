package com.firstClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleIntroduction{

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.udemy.com/course/selenium-real-time-examplesinterview-questions/learn/lecture/29096188#learning-tools");
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        driver.close();
	}

}
