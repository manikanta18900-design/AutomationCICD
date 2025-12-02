package rahulshettyacademy.Tests;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.AssertJUnit;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.TestComponents.Retry;
import rahulshettyacademy.pageobjects.CheckOutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;
import rahulshettyacademy.pageobjects.cartPage;

public class ErrorValidationsTest extends BaseTest
{
	@Test(groups= {"ËrrorHandling"},retryAnalyzer=Retry.class)
	public void IncorrectCredtials() throws IOException, InterruptedException
	{
		landingpage.LoginApplication("manikanta1890@gmail.com", "Mani@1357");
		Assert.assertEquals("Incorrect email  password.", landingpage.getIncorrectMessage());		
	}
	@Test
	public void IncorrectProducrName() throws IOException, InterruptedException
	{
		String productName="ZARA COAT 3";
		ProductCatalogue productcatalogue=landingpage.LoginApplication("palurumanikanta8@gmail.com", "Mani@2244");
		
		List<WebElement>products=productcatalogue.getproductList();
		productcatalogue.addToCart(productName);
		cartPage Cartpage=productcatalogue.goToCartPage();
		
		Boolean match=Cartpage.VerifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);
		
	}
	
}
