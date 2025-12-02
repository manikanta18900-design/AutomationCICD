package rahulshettyacademy.AbstractComponent;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import rahulshettyacademy.pageobjects.OrderPage;
import rahulshettyacademy.pageobjects.cartPage;

public class AbstractComponent
{
	WebDriver driver;
	
	@FindBy(css="[routerlink*='cart']")
	WebElement cartHeader;
	
	@FindBy(css="[routerlink*='myorders']")
	WebElement ordertHeader;
	public AbstractComponent(WebDriver driver2) 
	{
		this.driver=driver2;
		PageFactory.initElements(driver2, this);
	}
	public void WaitfortheProductsToAppear(By FindBy)
	{
	WebDriverWait Wait=new WebDriverWait(driver,Duration.ofSeconds(5));
	Wait.until(ExpectedConditions.visibilityOfElementLocated(FindBy));	
	}
	public void WaitfortheWebElementToAppear(WebElement FindBy)
	{
		WebDriverWait Wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		Wait.until(ExpectedConditions.visibilityOf(FindBy));	
	}
	public cartPage goToCartPage()
	{
		cartHeader.click();
		cartPage CartPage=new cartPage(driver);
		return CartPage;
	}
	public OrderPage goToorderPage()
	{
		ordertHeader.click();
		OrderPage orderPage=new OrderPage(driver);
		return orderPage;
	}
	public void WaitfortheProductsToDisAppear(WebElement invisible) throws InterruptedException
	{
		Thread.sleep(1000);
		//WebDriverWait Wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		//Wait.until(ExpectedConditions.invisibilityOf(invisible));
	}
}
