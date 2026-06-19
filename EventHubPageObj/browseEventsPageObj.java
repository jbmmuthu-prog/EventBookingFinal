package EventHubPageObj;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import EventHubAbstranctComp.EventHubBookAbstractComponent;

public class browseEventsPageObj extends EventHubBookAbstractComponent {
WebDriver driver;
	
	public browseEventsPageObj(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}	
	// driver.findElement(By.xpath("/html/body/main/div/div[2]/div[2]/a/button")).click();
	@FindBy (xpath="/html/body/main/div/div[2]/div[2]/a/button")
	WebElement browsebtn;
	

	public selectDropdownPageObj browseEventbtn()
	{	
		
		browsebtn.click();		
		selectDropdownPageObj dropdown = new selectDropdownPageObj(driver);
		return dropdown;

	}
}
