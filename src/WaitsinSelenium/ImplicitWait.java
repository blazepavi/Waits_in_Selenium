package WaitsinSelenium;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import utility.helper;
public class ImplicitWait {
	public WebDriver driver;
	@Test
	public void setUp() throws Exception
        {
		driver= helper.startBrowser("Chrome");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.google.com/");
		driver.findElement(By.name("q")).sendKeys("easemytrip" +Keys.ENTER);
		Thread.sleep(5000);
	}
}