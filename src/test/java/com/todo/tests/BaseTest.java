package com.todo.tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

		// TODO Auto-generated method stub
		WebDriver driver;
		@BeforeMethod
		public void setup() {
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts()
            .implicitlyWait(Duration.ofSeconds(10));

			driver.get("file:///Users/kirandilipwakchaure/eclipse-workspace/ToDoAutomationProject/TODO.html");
		}
		@AfterMethod
		public void tearDown() {
			driver.quit();
		}
		
		
	}

