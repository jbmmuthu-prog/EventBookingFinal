package EventHubPageObj;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import EventHubAbstranctComp.EventHubBookAbstractComponent;

public class Validation extends EventHubBookAbstractComponent  {

	WebDriver driver;
	
	public Validation(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	//String seats = driver.findElement(By.xpath("/html/body/main/div/div[3]/article[1]/div[2]/div[2]/div/span")).getText();
	@FindBy (xpath="/html/body/main/div/div[3]/article[1]/div[2]/div[2]/div/span")
	WebElement seats;
	
	//driver.findElement(By.id("customerName"))
	@FindBy (id="customerName")
	WebElement custname1;
	
	//driver.findElement(By.id("customer-email"))
	@FindBy (id="customer-email")
	WebElement custmail;
	
	//driver.findElement(By.id("phone"))
	@FindBy (id="phone")
	WebElement phone;
	
	//WebElement submitbt =  driver.findElement(By.xpath("//button[@type='submit']"));
	@FindBy (xpath="//button[@type='submit']")
	WebElement submitbt;
	
	// WebElement verifybook = driver.findElement(By.xpath("/html/body/main/div/div/div[2]/div/div[2]/div[3]/a[1]/button"));
	@FindBy (xpath="/html/body/main/div/div/div[2]/div/div[2]/div[3]/a[1]/button")
	WebElement verifybook;
	
	//driver.findElement(By.id("nav-home")).click();
	@FindBy (id="nav-home")
	WebElement homebt;
	
	//WebElement book = driver.findElement(By.xpath("/html/body/main/div/div[3]/article[1]/div[2]/div[2]/a"));
	@FindBy (xpath="/html/body/main/div/div[3]/article[1]/div[2]/div[2]/a")
	WebElement book;
	
	//String count = driver.findElement(By.xpath("/html/body/main/div/section/div[2]/article[1]/div[2]/div[2]/div/span")).getText();
	@FindBy (xpath="/html/body/main/div/section/div[2]/article[1]/div[2]/div[2]/div/span")
	WebElement count;
	
	@FindBy(xpath="//h3[text()='Dilli Diwali Mela']")
    WebElement festivalNameElement;
	
	//String confirmbtn = driver.findElement(By.xpath("//h3[@class='text-xl font-bold text-gray-900 mb-1']")).getText();
	
//	By wait = By.cssSelector("button[type='submit']");
	String arg = "window.scrollBy(0,700)";
	
	public void validate(String custname,String name,String festivalNameElement,String mailid,String phno,String wrongevent) throws InterruptedException
	{
		 String actualFestival = getFestivalName();
		 if (actualFestival.equalsIgnoreCase(name))
		 {
		 scrollBy(0,700);	
		 Thread.sleep(1000);
		 book.click();
		 Thread.sleep(1000);
		 custname1.sendKeys(custname);
		 custmail.sendKeys(mailid);
		 phone.sendKeys(phno);
		 scrollBy(0,700);	
		 Thread.sleep(1000);	
		 submitbt.click();
		 Thread.sleep(1000);		
		 verifybook.click();
		 Thread.sleep(1000); 
		 homebt.click();
		 Thread.sleep(1000);	
		 }
		 else
		 {
			 System.out.println(wrongevent); 
		 }
		 
		 

	}

	
	public String getFestivalName() {
        return festivalNameElement.getText();
    }

    public int getTotalSeats() {
        return Integer.parseInt(seats.getText().split(" ")[0]);
    }

    public int getRemainingSeats() {
        return Integer.parseInt(count.getText().split(" ")[0]);
    }
	public int calculateTicketsBooked(int before, int after) {
        return before - after;
    }

}

