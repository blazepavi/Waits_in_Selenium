package WaitsinSelenium;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import utility.helper;

public class Explicit_Wait {
	

	
		public WebDriver driver;

		@Test
		public void demoEXplicit() throws Exception {
			driver = helper.startBrowser("Chrome");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get("https://www.easycalculation.com/");
			
			
			driver.findElement(By.name("q")).sendKeys("Banglore" + Keys.ENTER);
			
			//driver.findElement(By.xpath("//span[@class='KlpaXd z1asCe MZy1Rb']//*[name()='svg']//*[name()='path' and contains(@d,'M15.5 14h-')]"));
			
			WebDriverWait  wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			
			WebElement mylink = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='#']")));
			mylink.click();
			
			driver.quit();
			
			
		}


}