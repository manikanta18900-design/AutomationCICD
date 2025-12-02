package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;

import rahulshettyacademy.AbstractComponent.AbstractComponent;

public class ProductCatalogue extends AbstractComponent
{
	WebDriver driver;
	
	public ProductCatalogue(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(css=".mb-3")
	List<WebElement> products;
	
	@FindBy(css=".ng-animating")
	WebElement invisible;
	
	By productsBy=By.cssSelector(".mb-3");
	By addToCart=By.cssSelector(".card-body button:last-of-type");
	By toastMessage=By.cssSelector("#toast-container");
	
	public List<WebElement> getproductList()
	{
		WaitfortheProductsToAppear(productsBy);
		return products;
	}
	public WebElement searchProductByName(String productName) 
	{
		WebElement produ=products.stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		return produ;
	}
	public void addToCart(String productName) throws InterruptedException
	{
		WebElement produ=searchProductByName(productName);
		produ.findElement(addToCart).click();
		WaitfortheProductsToAppear(toastMessage);
		WaitfortheProductsToDisAppear(invisible);
	}
	
	/*public WebElement searchProductByName(String productName) {
	    getproductList();  // ensure products are loaded

	    return products.stream()
	        .filter(product -> product.findElement(By.cssSelector("b"))
	        .getText()
	        .equalsIgnoreCase(productName))
	        .findFirst()
	        .orElse(null);
	}

	public void addToCart(String productName) throws InterruptedException {
	    WebElement produ = searchProductByName(productName);

	    if (produ == null) {
	        throw new RuntimeException("Product NOT FOUND: " + productName);
	    }

	    produ.findElement(addToCart).click();
	    WaitfortheProductsToAppear(toastMessage);
	    WaitfortheProductsToDisAppear(invisible);
	}*/
		
	
	
}
