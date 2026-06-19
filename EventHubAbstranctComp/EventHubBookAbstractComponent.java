package EventHubAbstranctComp;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EventHubBookAbstractComponent {
	
	WebDriver driver;
	
	public EventHubBookAbstractComponent(WebDriver driver)
	{		
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public void Waitforelementappear(By findBy)
	{
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(findBy));
	}
	
	public void scrollBy(int x, int y) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(" + x + "," + y + ")");
    }
}
