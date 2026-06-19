package EventHubPageObj;

import static org.openqa.selenium.support.locators.RelativeLocator.with;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import EventHubAbstranctComp.EventHubBookAbstractComponent;

public class LoginPage extends EventHubBookAbstractComponent{
	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	//driver.findElement(By.id("email"))
	@FindBy (id="email")
	WebElement mailidq;
	
	//WebElement pwdfield = driver.findElement(By.id("password"));
	@FindBy (id="password")
	WebElement pwdfield;

	//driver.findElement(By.cssSelector("button[type='submit']")).click();
	@FindBy (id="login-btn")
	WebElement submitbutton;
	
//	By wait = By.cssSelector("button[type='submit']");
	String arg = "window.scrollBy(0,700)";
	
	public myBookingpageObj login(String url,String mailid,String pwd)
	{	
	driver.navigate().to(url);
	mailidq.sendKeys(mailid);	
	pwdfield.sendKeys(pwd);
	scrollBy(0,700);
	submitbutton.click();
	myBookingpageObj clearbook = new myBookingpageObj(driver);
    return clearbook;
	}


}
