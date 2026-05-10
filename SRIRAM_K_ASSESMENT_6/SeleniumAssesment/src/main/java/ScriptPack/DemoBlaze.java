package ScriptPack;


import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.*; // import the seleinum pakages 
import org.openqa.selenium.chrome.ChromeDriver;// import chrome
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.JavascriptException;



public class DemoBlaze 

{

	public static void main(String[] args) throws InterruptedException 
	
	{
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize(); // to maximaize the window
		
		driver.get("https://demoblaze.com/"); // to call the webSite
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // using the implicitWait
		
		// QUESTION 1 (TO LOGIN)
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()=\"Log in\"]"))).click();
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id=\"loginusername\"]"))).sendKeys("admin");
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id=\"loginpassword\"]"))).sendKeys("admin");
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()=\"Log in\"]"))).click();
		
		String expect = "Welcome admin";
		
		String actual = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()=\"Welcome admin\"]"))).getText();
		
		if (expect.equals(actual))
		{
			System.out.println("Login Successful");
		}
		else
		{
			System.out.println("Login UnSuccessful");
		}
		
		
		// QUTION 2 
		
		Actions act = new Actions(driver);// create a actions class
		
		 // create a wait class
		
		
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()=\"Laptops\"]"))).click();
		
		
		

		
		String apple = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()=\"MacBook Pro\"]"))).getText();
		
		List<WebElement> list = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@id=\"tbodyid\"]//div//div//h4//a")));
		
		
		
		List<String> lapList = new ArrayList<>();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		for (WebElement laptop : list)
			
		{
		
			lapList.add(laptop.getText());
		}
		
		
		Collections.sort(lapList);
		
		System.out.println("PRODUCTS \n"+lapList);
		
		
		// QUTION 3 
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()=\"MacBook Pro\"]"))).click();
		
		WebElement addCart = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()=\"Add to cart\"]")));
		
		act.moveToElement(addCart).click().build().perform();
		
		System.out.println("Product added to cart\nMacBook Pro added to cart.");
		
		// Q4
		
		driver.navigate().to("https://demoblaze.com/cart.html");
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()=\"Place Order\"]"))).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id=\"name\"]"))).sendKeys("sriram");
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id=\"country\"]"))).sendKeys("INDIA");
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id=\"city\"]"))).sendKeys("salem");
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id=\"card\"]"))).sendKeys("sriram");
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id=\"month\"]"))).sendKeys("jan");
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id=\"month\"]"))).sendKeys("year");
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()=\"Purchase\"]"))).click();
		
		//button[text()="Purchase"]
		
		System.out.println("Order is placed successfully");
		
		
		
		
	}

}
