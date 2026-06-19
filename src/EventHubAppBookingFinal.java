import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import EventHubPageObj.LoginPage;
import EventHubPageObj.Validation;
import EventHubPageObj.browseEventsPageObj;
import EventHubPageObj.myBookingpageObj;
import EventHubPageObj.selectDropdownPageObj;


import org.openqa.selenium.Alert;

import static org.openqa.selenium.support.locators.RelativeLocator.with;
import static org.testng.Assert.assertEquals;

public class EventHubAppBookingFinal {

	public static void main(String[] args) throws InterruptedException, IOException {
		// TODO Auto-generated method stub
			
		 // Load properties file
		BaseTestUtility config = new BaseTestUtility("JavaSel/src.test.java/config.properties");

        // Read values
        String url = config.getProperty("url");
        String mailid = config.getProperty("mailid");
        String pwd = config.getProperty("pwd");
        String category1 = config.getProperty("category1");
        String city1 = config.getProperty("city1");
        String name = config.getProperty("name");
        String custname = config.getProperty("custname");
        String phno = config.getProperty("phno");
        String bookconfirm = config.getProperty("bookconfirm");
        String wrongevent = config.getProperty("wrongevent");
        String pass = config.getProperty("pass");
        
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));	
		
		LoginPage booklogin = new LoginPage(driver);
		myBookingpageObj clearbook = booklogin.login(url, mailid, pwd);		
		
		//myBookingpageObj clearbook = new myBookingpageObj(driver);
		browseEventsPageObj clearexistbooking = clearbook.clearexistbooking();
		
	// my booking		
		 Alert a  = driver.switchTo().alert();
		 System.out.println(a.getText());
		 a.accept();		 	 
		
		//browse events
	//	browseEventsPageObj browseevent = new browseEventsPageObj(driver);
		 selectDropdownPageObj browseEventbtn = clearexistbooking.browseEventbtn(); 
		 
		// selectDropdownPageObj dropdown = new selectDropdownPageObj(driver);
		 Validation validationPage  = browseEventbtn.eventdropdowns(category1, city1);
	 
		 
		 	String festivalname = validationPage .getFestivalName();
	        System.out.println("Festival name: " + festivalname);
	        Assert.assertEquals(festivalname, name);

	        int totalSeats = validationPage .getTotalSeats();
	        validationPage .validate(custname, festivalname, custname, mailid, phno, wrongevent);
	        int remainingSeats = validationPage .getRemainingSeats();

	        int ticketsBooked = validationPage .calculateTicketsBooked(totalSeats, remainingSeats);
	        System.out.println("Tickets booked: " + ticketsBooked);
	        driver.close();
		
	}

	
}
