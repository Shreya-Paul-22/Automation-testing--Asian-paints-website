package com.tests;

import java.awt.AWTException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.pages.HomePage;
import com.pages.ProductCataloguePage;
import com.pages.ProductDetailsPage;
import com.pages.ShopNowPage;
import com.parameters.PinCodeExcelReader;

public class HomePageTest extends BaseTest {
	
	
//================================= Test Case - 1 ==============================//
	
@Test(priority=1,groups= {"sanity"})
public void homePageTestMethod() throws AWTException, InterruptedException {
	homepage=new HomePage(driver);
	homepage.clickCookie();
	//homepage.closeBookAnAppintment();
	homepage.clickCartIcon();
	homepage.clickStartShopping();
	shopnow=new ShopNowPage(driver);
	shopnow.clickShopNow();
	
//	productDetailsPage=new ProductDetailsPage (driver);
//	try {
//		productDetailsPage.popClick();
//	} catch (AWTException e) {
//		e.printStackTrace();
//	}
//	productCataloguePage= new ProductCataloguePage (driver);
//	productCataloguePage.clickOnProductPicture();
}


//========================= TestCase - 2 =================================//
@Test(priority=2)

public void goToProductDetailsPage() throws AWTException, InterruptedException {
	prop = new Properties();
    try 
    {
		prop.load(new FileInputStream("src/test/resources/config.properties"));
	} 
    catch (FileNotFoundException e) 
    {	
    	System.out.println(e);
	} 
    catch (IOException e) 
    {		
    	System.out.println(e);
	}
    String urlVal=prop.getProperty("urlProductCatalogue");
    driver.get(urlVal);
	driver.manage().window().maximize();
	homepage =new HomePage(driver);
	productCataloguePage =new ProductCataloguePage(driver);
	productCataloguePage.checkProductTitle();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	homepage.clickCookie();
	productDetailsPage=new ProductDetailsPage (driver);
	try {
		productDetailsPage.popClick();
	} catch (AWTException e) {
		e.printStackTrace();
	}
	productCataloguePage= new ProductCataloguePage (driver);
	productCataloguePage.clickOnProductPicture();
}

//================================= Test Case - 3 ==============================//
@Test(dataProvider="dp1",priority=3)

public void pinCodeCheck(String pinCode) throws AWTException, InterruptedException {
	prop = new Properties();
    try 
    {
		prop.load(new FileInputStream("src/test/resources/config.properties"));
	} 
    catch (FileNotFoundException e) 
    {	
		e.printStackTrace();
	} 
    catch (IOException e) 
    {		
		e.printStackTrace();
	}
    String urlVal=prop.getProperty("urlProductDetails");
    driver.get(urlVal);
	driver.manage().window().maximize();
	homepage =new HomePage(driver);
	homepage.clickCookie();
	productDetailsPage=new ProductDetailsPage (driver);
	//productDetailsPage.checkProductDetailsTitle();
	productDetailsPage.popClick();
	productDetailsPage.enterPincode(pinCode);
	
	productDetailsPage.clickCheck();
	try {
		productDetailsPage.scrollUp();
	} catch (AWTException e) {
		System.out.println(e);
	}
	
	productDetailsPage.printMessage();
}

@Test
@DataProvider(name="dp1")
public Object[] pinCodeReader() {
	Object[] data= {"828113","828114"};
	return data;
	
}

//================================= Test Case - 4 ==============================//

@Test(dataProvider="dp2",priority=4)
public void negativeScenario(String string) throws AWTException, InterruptedException {
	prop = new Properties();
    try 
    {
		prop.load(new FileInputStream("src/test/resources/config.properties"));
	} 
    catch (FileNotFoundException e) 
    {	
    	System.out.println(e);
	} 
    catch (IOException e) 
    {		
    	System.out.println(e);
	}
    String urlVal=prop.getProperty("urlProductDetails");
    driver.get(urlVal);
	driver.manage().window().maximize();
	homepage =new HomePage(driver);
	homepage.clickCookie();
	productDetailsPage= new ProductDetailsPage(driver);
	productDetailsPage.popClick();
	productDetailsPage.scrollUp();
	productDetailsPage.buyNowCode(string);
	productDetailsPage.clickCart();
}

@Test
@DataProvider(name="dp2")
public Object[] addToCartData() {
	Object[] data= {"AQWETFF"};
	return data;
	
}

//================================= Test Case - 5 ==============================//

@Test(dataProvider="dp3",priority=5)
public void butNowClick(String string) throws AWTException, InterruptedException {
	prop = new Properties();
    try 
    {
		prop.load(new FileInputStream("src/test/resources/config.properties"));
	} 
    catch (FileNotFoundException e) 
    {	
    	System.out.println(e);
	} 
    catch (IOException e) 
    {		
    	System.out.println(e);
	}
    String urlVal=prop.getProperty("urlProductDetails");
    driver.get(urlVal);
	driver.manage().window().maximize();
	homepage =new HomePage(driver);
	homepage.clickCookie();
	productDetailsPage= new ProductDetailsPage(driver);
	productDetailsPage.popClick();
	productDetailsPage.buyNowCode(string);
	productDetailsPage.scrollUp();
	productDetailsPage.clickBuyNow();
}

@Test
@DataProvider(name="dp3")
public Object[] buyNowData() {
	Object[] data= {"828115"};
	return data;
}

}
