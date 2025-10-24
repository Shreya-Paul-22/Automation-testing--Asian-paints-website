package com.pages;

import java.awt.AWTException;
import java.awt.Robot;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class ProductCataloguePage extends ShopNowPage {
	
	//-------------------------- Object Repository-----------------------------//
	
	@FindBy(xpath="//img[@src='/content/dam/asianpaints/ecomm-pdts/MechanizedTools/6781ZW11122%20(1).JPG.image.384.384.medium.jpg']")
	WebElement productPicture;
	
	
	public ProductCataloguePage(WebDriver driver) {
		super(driver);
	}
	
	//-------------------------- Check page title -----------------------------//
	public void checkProductTitle() {
		
		String expected = "Latest Painting Tools for Your Home - Online Shop - Asian Paints";
		String actual = driver.getTitle();
		Assert.assertEquals(actual,expected);
	    System.out.println(actual);
		

    }
	
	//-------------------------- click on product picture -----------------------------//
	
	public ProductDetailsPage clickOnProductPicture() throws AWTException{
		
//		JavascriptExecutor js =  (JavascriptExecutor) driver;
//		js.executeScript("window.scrollBy(0,8)");
		waitForVisibilityOfByObj(productPicture);
		productPicture.click();
		return new ProductDetailsPage(driver);
	}
	
	
}
