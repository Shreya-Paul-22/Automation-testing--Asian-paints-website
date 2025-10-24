package com.copy;

import java.awt.AWTException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import com.pages.HomePage;
import com.pages.ProductCataloguePage;
import com.pages.ProductDetailsPage;
import com.pages.ShopNowPage;
import com.parameters.PinCodeExcelReader;
import com.tests.BaseTest;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class CopyStepDef extends BaseTest{
	
	Properties prop ;
	HomePage homepage;
	ShopNowPage shopNowPage;
	ProductCataloguePage productCataloguePage;
	ProductDetailsPage productDetailsPage;
	
	//Background feature
		@Given("Background Feature")
		public void background_feature() {
		   System.out.println("Asian Paints Background feature");
		}
		
	
	@Given("User needs to be on the home page of asian paints")
	public void user_needs_to_be_on_the_home_page_of_asian_paints() throws AWTException {
	System.out.println("First Scenario");
	prop=new Properties();
	try 
	{
		prop.load(new FileInputStream("src/test/resources/config.properties"));
		homepage=initT(prop.getProperty("browser"));
	} 
	catch (FileNotFoundException e) 
	{
		e.printStackTrace();
	} 
	catch (IOException e) 
	{
		e.printStackTrace();
	}
	String urlVal=prop.getProperty("url");
	driver.get(urlVal);
	driver.manage().window().maximize();
	}
	@When("User clicks on the cart button on the right corner of the home page")
	public void user_clicks_on_the_cart_button_on_the_right_corner_of_the_home_page() throws InterruptedException {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		homepage=new HomePage(driver);
		homepage.clickCookie();
//		try {
//			homepage.closeBookAnAppintment();
//		} catch (AWTException e) {
//			e.printStackTrace();
//		}
		homepage.clickCartIcon();
	}
	@When("User clicked on Start Shopping hyperLink")
	public void user_clicked_on_start_shopping_hyper_link() throws InterruptedException {
		
	    homepage.clickStartShopping();
	}
	@When("User will navigate to the Shopping page")
	public void user_will_navigate_to_the_shopping_page() throws InterruptedException {
	     shopNowPage = new ShopNowPage(driver); 
	     shopNowPage.checkTitle();
	}
	@When("User will click on the Shop now button")
	public void user_will_click_on_the_shop_now_button() throws InterruptedException {
	    shopNowPage.clickShopNow();
	}
	@Then("User navigated to the product catalogue page")
	public void user_navigated_to_the_product_catalogue_page() {
	   System.out.println("Navigated to Product Catalogue Page");
	}
	
	//--------Scenario 1--------//
	/*
	 * Created by: Kumari Shreya Paul
	 * Reviewed by: Bhavana Kulkarni
	 * Motive: User should navigate to the product catalogue page from the home page
	 */
	
	
	@Given("User needs to be on the product catalogue page")
	public void user_needs_to_be_on_the_product_catalogue_page() throws InterruptedException {
		//driver.get("https://www.asianpaints.com/online-shop/Buy-Mech-Tools.html");
		prop=new Properties();
		try {
			prop.load(new FileInputStream("src/test/resources/config.properties"));
			homepage=initT(prop.getProperty("browser"));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		String urlVal= prop.getProperty("urlProductCatalogue");
		driver.get(urlVal);
		driver.manage().window().maximize();
		homepage =new HomePage(driver);
		productCataloguePage =new ProductCataloguePage(driver);
		productCataloguePage.checkProductTitle();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		homepage.clickCookie();
		
		
	}
	@When("User clicks on the product image")
	public void user_clicks_on_the_product_image() throws AWTException, InterruptedException {
		productCataloguePage.clickOnProductPicture();

		
	}
	@Then("User navigated to the product details page")
	public void user_navigated_to_the_product_details_page() throws InterruptedException {
		productDetailsPage= new ProductDetailsPage(driver);
		try {
			productDetailsPage.popClick();
		} catch (AWTException e) {
			e.printStackTrace();
		}
		
		
		
	}



	
	//--------Scenario 2--------//
	/*
	 * Created by: Kumari Shreya Paul
	 * Reviewed by: Bhavana Kulkarni
	 * Motive: User should navigate to the product details page 
	 */
	
	
	@Given("User needs to be on the product details page")
	public void user_needs_to_be_on_the_product_details_page() throws InterruptedException {
		//driver.get("https://www.asianpaints.com/online-shop/Buy-Mech-Tools/trucare-switchtip-527.html");
		prop=new Properties();
		try {
			prop.load(new FileInputStream("src/test/resources/config.properties"));
			homepage=initT(prop.getProperty("browser"));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		String urlVal= prop.getProperty("urlProductDetails");
		driver.get(urlVal);
		driver.manage().window().maximize();
		homepage =new HomePage(driver);
		homepage.clickCookie();
	}
	
	@When("User needs to enter {int} and {int}")
	public void user_needs_to_enter_and(int sheetNo, int rowNo) throws InterruptedException, IOException, AWTException {
		
		productDetailsPage= new ProductDetailsPage(driver);
		productDetailsPage.checkProductDetailsTitle();
		String[] data=new PinCodeExcelReader().getCredentialsFromExcel(sheetNo,rowNo);
		productDetailsPage.enterPincode(data[0]);
		productDetailsPage.popClick();
		
	}
	@When("User clicked on the CHECK button")
	public void user_clicked_on_the_check_button() throws InterruptedException {
		productDetailsPage.clickCheck();
		try {
			productDetailsPage.scrollUp();
		} catch (AWTException e) {
			e.printStackTrace();
		}
	}
	@Then("User will able to see the availability of the product")
	public void user_will_able_to_see_the_availability_of_the_product() {	
		productDetailsPage.printMessage();
	}

	//--------Scenario 3--------//
			/*
			 * Created by: Kumari Shreya Paul
			 * Reviewed by: Bhavana Kulkarni
			 * Motive: User should be able to check wheather the pincode is serviciable or not
			 */
	
	@When("User scrolls up and howers on the add to cart button")
	public void user_scrolls_up_and_howers_on_the_add_to_cart_button() throws AWTException, InterruptedException {
		productDetailsPage= new ProductDetailsPage(driver);
		productDetailsPage.popClick();
		productDetailsPage.scrollUp();
	}
	@When("User will able to see the color change of the button")
	public void user_will_able_to_see_the_color_change_of_the_button() {
	   System.out.println("On hovers the color is filled in the button");
	}
	@When("User filled the {string}")
	public void user_filled_the(String string) throws InterruptedException {
		productDetailsPage.buyNowCode(string);
	}
	@When("User clicked on the add to cart button")
	public void user_clicked_on_the_add_to_cart_button() throws AWTException, InterruptedException {
		productDetailsPage.clickCart();
	}
	@Then("User will able to see the added to cart message")
	public void user_will_able_to_see_the_added_to_cart_message() {
        System.out.println("Add to cart Message");
	}
	
	//--------Scenario 4--------//
	/*
	 * Created by: Kumari Shreya Paul
	 * Reviewed by: Mitali Raut
	 * Motive: User should able to check wheather the product is added to cart or not
	 */
	

@When("User scrolls up and filled the {string}")
public void user_scrolls_up_and_filled_the(String string) throws InterruptedException {
	productDetailsPage= new ProductDetailsPage(driver);
	try {
		productDetailsPage.popClick();
	} catch (AWTException e) {
		e.printStackTrace();
	}
	productDetailsPage.buyNowCode(string);
	try {
		productDetailsPage.scrollUp();
	} catch (AWTException e) {
		e.printStackTrace();
	}
}
@When("User howers and clicked on the buy now button")
public void user_howers_and_clicked_on_the_buy_now_button() throws InterruptedException {
	try {
		productDetailsPage.clickBuyNow();
	} catch (AWTException e) {
		
		e.printStackTrace();
	} 
}
@Then("User will navigate to the login page")
public void user_will_navigate_to_the_login_page() {
    System.out.println("Login page appeared");
}


//--------Scenario 5--------//
	/*
	 * Created by: Kumari Shreya Paul
	 * Reviewed by: Mitali Raut
	 * Motive: User should click on buy now option the user will be navigated to 
	   login page for further process
	 */
}
