package com.irctc.framework.BaseTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import config.configReader;
import constants.FrameworkConstands;
import io.github.bonigarcia.wdm.WebDriverManager;

public class baseClass {

	protected WebDriver driver;

		@BeforeClass
		public void setup() {
			WebDriverManager.chromedriver().setup();
			String url = FrameworkConstands.baseUrl;
			driver = new ChromeDriver();
			driver.get(url);
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		}

//		@AfterClass
//		public void teardown() {
//			
//			if(driver!=null) {
//				driver.quit();
//			}
//		}
	}

