package com.tests;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;

import com.pages.HomePage;
import com.pages.ProductCataloguePage;
import com.pages.ProductDetailsPage;
import com.pages.ShopNowPage;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	protected WebDriver driver;
	HomePage homepage;
	ShopNowPage shopnow;
	ProductCataloguePage productCataloguePage;
	ProductDetailsPage productDetailsPage;
	Properties prop;

	@BeforeMethod(groups="required")
	//@Parameters("browserName")
	
	public HomePage initT(@Optional("chrome")String browserName) 
	{
	System.out.println("inside before suite-BaseTest");

	WebDriverManager.edgedriver().setup();
	driver= new EdgeDriver();

	driver.get("https://www.asianpaints.com/");
	driver.manage().window().maximize();
	homepage= new HomePage(driver);
	return homepage;
	}

	@AfterMethod
	public void tearDown() throws InterruptedException {
		Thread.sleep(4000);
		driver.quit();
		System.out.println("After suite========>");
	}
}
