package rahulshettyacademy.Tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.pageobjects.LandingPage;

public class StandAloneTest {
	public static void main (String[]args )
	{
//new comments are added 
		String productName="ZARA COAT 3";
		WebDriverManager.chromedriver().setup();
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));		
		driver.get("https://rahulshettyacademy.com/client");
		LandingPage landingpage=new LandingPage(driver);
		driver.findElement(By.id("userEmail")).sendKeys("manikanta18900@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Mani@1357");
		driver.findElement(By.id("login")).click();
		WebDriverWait Wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		Wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		
		List<WebElement> products=driver.findElements(By.cssSelector(".mb-3"));
		
		WebElement produ=products.stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(productName
				)).findFirst().orElse(null);
		produ.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		
		Wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		
		Wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		
		List<WebElement>cartproducts=driver.findElements(By.cssSelector(".cartSection h3"));
		boolean match=cartproducts.stream().anyMatch(cartproduct->cartproduct.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(match);
		driver.findElement(By.cssSelector(".totalRow button")).click();
	
		driver.findElement(By.cssSelector(".form-group .text-validated")).sendKeys("India");
		Wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		driver.findElement(By.xpath("//button[2]")).click();
		driver.findElement(By.cssSelector(".actions  a")).click();
		String Text=driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(Text.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
	}
}