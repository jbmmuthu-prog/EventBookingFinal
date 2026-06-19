package EventHubPageObj;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import EventHubAbstranctComp.EventHubBookAbstractComponent;

public class selectDropdownPageObj extends EventHubBookAbstractComponent {
	

	WebDriver driver;
	
	public selectDropdownPageObj(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
//	WebElement category = driver.findElement(By.xpath("/html/body/main/div/div/div/div[2]/select"));
	
	@FindBy (xpath="/html/body/main/div/div/div/div[2]/select")
	WebElement category;
	
//  WebElement city = driver.findElement(By.xpath("/html/body/main/div/div/div/div[3]/select"));	
	
	@FindBy (xpath="/html/body/main/div/div/div/div[3]/select")
	WebElement city;	
	
	
//	 String festname = driver.findElement(By.xpath("//h3[text()='Dilli Diwali Mela']")).getText();
		
	@FindBy (xpath="//h3[text()='Dilli Diwali Mela']")
	WebElement festname;
	
	public Validation eventdropdowns(String category1,String city1) throws InterruptedException
	{		
			 
		 Select select = new Select(category);		 
		 select.selectByValue(category1);
		 Thread.sleep(1000);		 		 	 
		 Select select1 = new Select(city);		 
		 select1.selectByValue(city1);
		 Thread.sleep(1000);	
		 Validation valid = new Validation(driver);
		 return valid;
		
	}
	
	public String festivalname() {
		 String festivalname = festname.getText();
		 return festivalname;
		 
	}

	
}
