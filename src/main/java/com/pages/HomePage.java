package com.pages;

import java.awt.AWTException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{
	
	//-------------------------- Object Repository-----------------------------//
	
	@FindBy(xpath="//div/button[@data-target=\"#cartModal\"]")
	WebElement cartIcon;
	
	@FindBy(className="ctaText") 
	WebElement startShopping;
	
	@FindBy(xpath="//button[@aria-label='Close']") 
	WebElement clickCookies;
	
	@FindBy(xpath="//a[@class=\"iconLinks iconLinks__close close_btn closeExitPopup\"]")
	WebElement bookAppointmentCloseButtonEle;
	
	public HomePage(WebDriver driver) {
		super(driver);
		
	}
	
	 //-------------------------- Close the cookies -----------------------------//
    public void clickCookie() {
    	waitForVisibilityOfByObj(clickCookies);
    	clickCookies.click();
    }
    
    //-------------------------- Close the pop up appearing after 30 sec -----------------------------//
    
    public void closeBookAnAppintment() throws AWTException, InterruptedException
   	{
//    	
//   		Robot robot= new Robot();
//   		robot.delay(30000);
//   		robot.mouseMove(815,235);
//   		robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
//   		robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
    	
    	Actions actions = new Actions(driver);
		Thread.sleep(30000);
		actions.moveToElement(bookAppointmentCloseButtonEle).click().perform();

   	}
	
	//-------------------------- Click on Shopping cart icon -----------------------------//
	
    public void clickCartIcon(){
    	waitForVisibilityOfByObj(cartIcon);
    	cartIcon.click();
    }
    
   //-------------------------- Click on Start shopping -----------------------------//
    
    public ShopNowPage clickStartShopping(){
    	waitForVisibilityOfByObj(startShopping);
    	startShopping.click();
    	return new ShopNowPage(driver);
    }
    
 

}
