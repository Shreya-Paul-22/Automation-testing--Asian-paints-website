package com.stepdef;

import java.awt.AWTException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import com.pages.HomePage;
import com.pages.ProductCataloguePage;
import com.pages.ProductDetailsPage;
import com.pages.ShopNowPage;
import com.parameters.PinCodeExcelReader;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ShoppingCartStepDef {
	WebDriver driver;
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
		
		
	@Before
	public void init(){
		
		WebDriverManager.edgedriver().setup();
		driver= new EdgeDriver();
		prop=new Properties();
		try {
			prop.load(new FileInputStream("src/test/resources/config.properties"));
		} catch (FileNotFoundException e) {
			System.out.println(e);
		} catch (IOException e) {
			System.out.println(e);
		}
		String urlVal= prop.getProperty("url");
		driver.get(urlVal);
		//driver.get("https://www.asianpaints.com/");
		driver.manage().window().maximize();
		
	}
	
	//======================== Scenario - 1 ===========================//
	
	@Given("User needs to be on the home page of asian paints")
	public void user_needs_to_be_on_the_home_page_of_asian_paints(){
	System.out.println("First Scenario");
	    homepage =new HomePage(driver);
	}
	
	@When("User clicks on the cart button on the right corner of the home page")
	public void user_clicks_on_the_cart_button_on_the_right_corner_of_the_home_page() throws InterruptedException{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		homepage.clickCookie();
		try {
			homepage.closeBookAnAppintment();
		} catch (AWTException e) {
			System.out.println(e);
		}
		homepage.clickCartIcon();
	}
	
	@When("User clicked on Start Shopping hyperLink")
	public void user_clicked_on_start_shopping_hyper_link() {
	    homepage.clickStartShopping();
	}
	
	@When("User will navigate to the Shopping page")
	public void user_will_navigate_to_the_shopping_page(){
	     shopNowPage = new ShopNowPage(driver); 
	     shopNowPage.checkTitle();
	}
	
	@When("User will click on the Shop now button")
	public void user_will_click_on_the_shop_now_button(){	
	    shopNowPage.clickShopNow();
	}
	
	@Then("User navigated to the product catalogue page")
	public void user_navigated_to_the_product_catalogue_page() {
	   System.out.println("Navigated to Product Catalogue Page");
	   productDetailsPage= new ProductDetailsPage(driver);
		try {
			productDetailsPage.popClick();
		} catch (AWTException e) {
			System.out.println(e);
		}
	   
	}
	
	//--------Scenario 1--------//
	/*
	 * Created by: Kumari Shreya Paul
	 * Reviewed by: Bhavana Kulkarni
	 * Motive: User should navigate to the product catalogue page from the home page
	 */
	
	

	//======================== Scenario - 2 ===========================//
	
	@Given("User needs to be on the product catalogue page")
	public void user_needs_to_be_on_the_product_catalogue_page(){
		//driver.get("https://www.asianpaints.com/online-shop/Buy-Mech-Tools.html");
		prop=new Properties();
		try {
			prop.load(new FileInputStream("src/test/resources/config.properties"));
		} catch (FileNotFoundException e) {
			System.out.println(e);
		} catch (IOException e) {
			System.out.println(e);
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
	public void user_clicks_on_the_product_image(){
		try {
			productCataloguePage.clickOnProductPicture();
		} catch (AWTException e) {
			System.out.println(e);
		}
	}
	
	@Then("User navigated to the product details page")
	public void user_navigated_to_the_product_details_page(){
		productDetailsPage= new ProductDetailsPage(driver);
		try {
			productDetailsPage.popClick();
		} catch (AWTException e) {
			System.out.println(e);
		}	
	}
	
	//--------Scenario 2--------//
	/*
	 * Created by: Kumari Shreya Paul
	 * Reviewed by: Bhavana Kulkarni
	 * Motive: User should navigate to the product details page 
	 */
	
	
	

	//======================== Scenario - 3 ===========================//
	
	@Given("User needs to be on the product details page")
	public void user_needs_to_be_on_the_product_details_page(){
		//driver.get("https://www.asianpaints.com/online-shop/Buy-Mech-Tools/trucare-switchtip-527.html");
		prop=new Properties();
		try {
			prop.load(new FileInputStream("src/test/resources/config.properties"));
		} catch (FileNotFoundException e) {
			System.out.println(e);
		} catch (IOException e) {
			System.out.println(e);
		}
		String urlVal= prop.getProperty("urlProductDetails");
		driver.get(urlVal);
		driver.manage().window().maximize();
		homepage =new HomePage(driver);
		homepage.clickCookie();
	}
	
	@When("User needs to enter {int} and {int}")
	public void user_needs_to_enter_and(int sheetNo, int rowNo) throws IOException{
		
		productDetailsPage= new ProductDetailsPage(driver);
		productDetailsPage.checkProductDetailsTitle();
		String[] data=new PinCodeExcelReader().getCredentialsFromExcel(sheetNo,rowNo);
		productDetailsPage.enterPincode(data[0]);
		try {
			productDetailsPage.popClick();
		} catch (AWTException e) {
			System.out.println(e);
		}
		
	}
	
	@When("User clicked on the CHECK button")
	public void user_clicked_on_the_check_button(){
		productDetailsPage.clickCheck();
		try {
			productDetailsPage.scrollUp();
		} catch (AWTException e) {
			System.out.println(e);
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
	

	//======================== Scenario - 4 ===========================//
	
	@When("User scrolls up and howers on the add to cart button")
	public void user_scrolls_up_and_howers_on_the_add_to_cart_button()  {
		productDetailsPage= new ProductDetailsPage(driver);
		try {
			productDetailsPage.popClick();
		} catch (AWTException e) {
			System.out.println(e);
		}
		try {
			productDetailsPage.scrollUp();
		} catch (AWTException e) {
			System.out.println(e);
		}
	}
	
	@When("User will able to see the color change of the button")
	public void user_will_able_to_see_the_color_change_of_the_button() {
	   System.out.println("On hovers the color is filled in the button");
	}
	
	@When("User filled the {string}")
	public void user_filled_the(String string){
		productDetailsPage.buyNowCode(string);
	}
	
	@When("User clicked on the add to cart button")
	public void user_clicked_on_the_add_to_cart_button(){
		try {
			productDetailsPage.clickCart();
			productDetailsPage.printMessage();
		} catch (AWTException e) {
			System.out.println(e);
		}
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
	

	//======================== Scenario - 5 ===========================//
	
    @When("User scrolls up and filled the {string}")
    public void user_scrolls_up_and_filled_the(String string) {
	    productDetailsPage= new ProductDetailsPage(driver);
	    try {
		productDetailsPage.popClick();
	    } 
	    catch (AWTException e) {
		System.out.println(e);
	     }
	    productDetailsPage.buyNowCode(string);
	    try {
		productDetailsPage.scrollUp();
	    } catch (AWTException e) {
		System.out.println(e);
	    }
      }
    
    
     @When("User howers and clicked on the buy now button")
     public void user_howers_and_clicked_on_the_buy_now_button() throws InterruptedException {
	      try {
		   productDetailsPage.clickBuyNow();
	      } catch (AWTException e) {
		    System.out.println(e);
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
@After
public void tearDown(Scenario scenario)
{

		final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
		scenario.attach(screenshot, "image/png", "image");
		//driver.manage().timeouts().implicitlyWait(100,TimeUnit.SECONDS);
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			System.out.println(e);
		}


	   driver.quit();
}


}
