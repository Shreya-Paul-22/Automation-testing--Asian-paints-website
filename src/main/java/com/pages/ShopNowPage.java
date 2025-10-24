package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class ShopNowPage extends HomePage {
	
	//-------------------------- Object Repository-----------------------------//
	
	@FindBy(xpath="//img[@fetchpriority='high'][@title='Web Banner 1']")
	WebElement shopNow;
	
	
	public ShopNowPage(WebDriver driver) {
		super(driver);
	}
	
	//-------------------------- Check the title -----------------------------//
	
	public void checkTitle(){
		
		String expected = "Buy Products from Asian Paints Online Shop - Asian Paints";
		String actual = driver.getTitle();
		Assert.assertEquals(actual,expected);
	    System.out.println(actual);

    }
	
	//-------------------------- Click on Shop Now -----------------------------//
	
	public ProductCataloguePage clickShopNow(){
		
		waitForVisibilityOfByObj(shopNow);
		shopNow.click();
		return new ProductCataloguePage(driver);
	}
}
