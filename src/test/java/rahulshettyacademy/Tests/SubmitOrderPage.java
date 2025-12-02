package rahulshettyacademy.Tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CheckOutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.OrderPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;
import rahulshettyacademy.pageobjects.cartPage;

public class SubmitOrderPage extends BaseTest {

    String productName = "ZARA COAT 3";

    @Test(dataProvider = "getData", groups = {"purchase"})
    public void SubmitOrderPage(HashMap<String, String> input) throws IOException, InterruptedException {
        ProductCatalogue productcatalogue = landingpage.LoginApplication(input.get("email"), input.get("password"));
        List<WebElement> products = productcatalogue.getproductList();
        
        // Use "product" key from JSON
        productcatalogue.addToCart(input.get("product"));
        
        cartPage Cartpage = productcatalogue.goToCartPage();
        Boolean match = Cartpage.VerifyProductDisplay(input.get("product"));
        Assert.assertTrue(match);

        CheckOutPage checkoutPage = Cartpage.goTocheckOut();
        checkoutPage.selectCountry("India");
        ConfirmationPage confirmationPage = checkoutPage.submitOrder();

        String confirmationMessage = confirmationPage.getConfirmationMessage();
        Assert.assertTrue(confirmationMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
    }

    @Test(dependsOnMethods = {"SubmitOrderPage"})
    public void OrderHistoryTest() {
        ProductCatalogue productcatalogue = landingpage.LoginApplication("manikanta18900@gmail.com", "Mani@1357");
        OrderPage orderPage = productcatalogue.goToorderPage();
        
        // Use the same "product" key for assertion
        Assert.assertTrue(orderPage.VerifyOrderDisplay(productName));
    }

    @DataProvider
    public Object[][] getData() throws IOException {
        List<HashMap<String, String>> data = getJsonDataToMap(
                System.getProperty("user.dir") + "\\src\\test\\java\\rahulshettyacademy\\data\\purchaseOrder.json");
        return new Object[][]{{data.get(0)}, {data.get(1)}};
    }
}
































/*package rahulshettyacademy.Tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CheckOutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.OrderPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;
import rahulshettyacademy.pageobjects.cartPage;

public class SubmitOrderPage extends BaseTest
{
	String productName="ZARA COAT 3";
	@Test(dataProvider="getData",groups= {"purchase"})
	public void SubmitOrderPage(HashMap<String,String>input) throws IOException, InterruptedException
	{
		ProductCatalogue productcatalogue=landingpage.LoginApplication(input.get ("email"), input.get("password"));		
		List<WebElement>products=productcatalogue.getproductList();
		productcatalogue.addToCart(input.get("productName"));
		cartPage Cartpage=productcatalogue.goToCartPage();
		
		Boolean match=Cartpage.VerifyProductDisplay(input.get("productName"));
		Assert.assertTrue(match);
		CheckOutPage checkoutPage=Cartpage.goTocheckOut();
		checkoutPage.selectCountry("India");
		ConfirmationPage confirmationPage=checkoutPage.submitOrder();
		String confirmationMessage=confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmationMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		
		
	}
	
	@Test(dependsOnMethods= {"SubmitOrderPage"})
	public void OrderHistoryTest()
	{
		
		ProductCatalogue productcatalogue=landingpage.LoginApplication("manikanta18900@gmail.com", "Mani@1357");
		OrderPage orderPage=productcatalogue.goToorderPage();
		Assert.assertTrue(orderPage.VerifyOrderDisplay(productName));
	}
	
	
	
	@DataProvider
	public Object[][] getData() throws IOException
	{																					
		List<HashMap<String,String>>data =getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\rahulshettyacademy\\data\\purchaseOrder.json");
		return new Object[][] { {data.get(0)},{data.get(1) } }  ;
	}*/
	
		/*@DataProvider
		public Object[][] getData()
		{
			return new Object[][] { {"manikanta18900@gmail.com", "Mani@1357","ZARA COAT 3"},{"palurumanikanta8@gmail.com","Mani@2244","ADIDAS ORIGINAL"}} ;
		}*/
	//HashMap<String,String> map=new HashMap<String,String>();
			//map.put("email","manikanta18900@gmail.com");
			//map.put("password","Mani@1357");
			//map.put("productName","ZARA COAT 3");
			
			//HashMap<String,String> map1=new HashMap<String,String>();
			//map1.put("email","palurumanikanta8@gmail.com");
			//map1.put("password","Mani@2244");
			//map1.put("productName","ADIDAS ORIGINAL");
//}
