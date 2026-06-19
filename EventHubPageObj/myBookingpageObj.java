package EventHubPageObj;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import EventHubAbstranctComp.EventHubBookAbstractComponent;

public class myBookingpageObj extends EventHubBookAbstractComponent {
WebDriver driver;
	
	public myBookingpageObj(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}	

	//driver.findElement(By.xpath("//a/button")).click();
	@FindBy (xpath="//a/button")
	WebElement mybookingbtn;
	
	//driver.findElement(By.xpath("/html/body/main/div/div[1]/div[2]/button")).click();
	@FindBy (xpath="/html/body/main/div/div[1]/div[2]/button")
	WebElement clearbooklink;
	
	public browseEventsPageObj clearexistbooking()
	{	
		
		mybookingbtn.click();
		clearbooklink.click();
		browseEventsPageObj browseevent = new browseEventsPageObj(driver);
		return browseevent;

	}
}
