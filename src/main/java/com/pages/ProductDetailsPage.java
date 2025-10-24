package com.pages;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.InputEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;



public class ProductDetailsPage extends ProductCataloguePage {
	
	//-------------------------- Object Repository-----------------------------//
	
	By pinNo = By.xpath("//input[@id='productPincode']");
	By check = By.xpath("//div[@class='google-map-icon pincode-service-check']//a[@href='javascript:;']");
	
	@FindBy(id="responseMessage") 
	WebElement message;
	
	@FindBy(xpath="//a[@href=\"javascript:void(0)\"][@id=\"checkout\"]") 
	WebElement addToCart;
	
	@FindBy(xpath="//a[@id=\"checkout\"]") 
	WebElement buyNow;
	
	@FindBy(xpath="//div[@id='addToCartMessage']") 
	WebElement cartMessage ;
	
	public ProductDetailsPage(WebDriver driver) {
		super(driver);
	}

	//-------------------------- Check Page Title -----------------------------//
	
	public void checkProductDetailsTitle() {
		String expected = "Trucare SwitchTip 527";
		String actual = driver.getTitle();
		Assert.assertEquals(actual,expected);
	    System.out.println(actual);
    }
	
	//-------------------------- Enter the pin code -----------------------------//
	
	public void enterPincode(String pinCode){
		
		driver.findElement(pinNo).sendKeys(pinCode);
	}
	
	//-------------------------- Click on check button -----------------------------//
	
	public void clickCheck(){
		driver.findElement(check).click();
	}
	
	//-------------------------- Message Print -----------------------------//
	
	public void printMessage() {
			String actual = message.getText();
			System.out.println(actual);
		}
	
	//-------------------------- Cart Message -----------------------------//
	
	public void cartMessage() {
		String actual = cartMessage.getText();
		System.out.println(actual);
		
	}
	
	//-------------------------- Scroll up -----------------------------//
	
	public void scrollUp() throws AWTException{
//		Robot robot= new Robot();
//		 robot.mouseWheel(3);//scroll up
//		 robot.delay(2000); 
		
		JavascriptExecutor js =  (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,260)");
	}
	
	//-------------------------- Click on add to cart -----------------------------//
	
	public void clickCart() throws AWTException {
		waitForVisibilityOfByObj(addToCart);
		addToCart.click();
	}
	
	//-------------------------- Closing the pop up -----------------------------//
	
	public void popClick() throws AWTException{
		
//		Actions actions = new Actions(driver);
//		actions.moveByOffset(890,170).click().perform();
		
		Robot robot= new Robot();
		robot.delay(5000);
		robot.mouseMove(890,170);
		robot.delay(3000);
		robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
		robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
	}

	//-------------------------- Enter pin code -----------------------------//
	
	public void buyNowCode(String pin) {
		waitForVisibilityOfByObj(pinNo);
		driver.findElement(pinNo).sendKeys(pin);
	}
	
	//-------------------------- Click on Buy Now -----------------------------//
	
	public void clickBuyNow() throws AWTException, InterruptedException{
//		Actions actions = new Actions(driver);
//		Thread.sleep(2000);
//		actions.moveToElement(buyNow).click().perform();
		
		Robot robot= new Robot();
		robot.mouseMove(1000,430);
		robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
		robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
		
		
	}
}
