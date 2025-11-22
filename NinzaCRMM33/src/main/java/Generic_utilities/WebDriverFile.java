package Generic_utilities;

import java.io.File;
import java.time.Duration;
import java.util.Set;
import java.util.logging.FileHandler;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverFile {
	public void maximise (WebDriver driver) {
		driver.manage().window().maximize();
	}
	public void implicityWait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	public void explicitWait(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	public void moveToElement(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.moveToElement(element).perform();
	}
	public void ClickOnElement(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.moveToElement(element).click().perform();
	}
	public void DoubleClickOnElement(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.doubleClick().perform();
	}
	public void ContextClickonElement(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.contextClick().perform();
	}
	public void selectByIndex(WebElement element, int index) {
		Select sel = new Select(element);
		sel.selectByIndex(index);
	}
	public void selectByValue(WebElement element, String value) {
		Select sel = new Select(element);
		sel.selectByValue(value);
	}
	public void selectByVisibleText(WebElement element, String text) {
		Select sel = new Select(element);
		sel.selectByVisibleText(text);

	}
	public void RightClickOnWebElement(WebDriver driver, WebElement element) {
		Actions act = new Actions(driver);
		act.contextClick(element).perform();
	}
		public void passInput(WebDriver driver,WebElement element,String text) { 
				Actions act = new Actions(driver); 
				act.click(element).sendKeys(text).perform(); 
	
	}
	public void switchtoframe(int index, WebDriver driver) {
		driver.switchTo().frame(index);
	}
	public void switchtoframe(String name, WebDriver driver) {
		driver.switchTo().frame(name);
	}
	public void switchtoframe(WebElement frameelement, WebDriver driver) {
		driver.switchTo().frame(frameelement);
	}
	public void alertAndaccept(WebDriver driver) {
		driver.switchTo().alert().accept();
	}
	public void alertAndDismiss(WebDriver driver) {
		driver.switchTo().alert().dismiss();
	}
	public void alertAndSendkeys(WebDriver driver, String text) {
		driver.switchTo().alert().sendKeys(text);
	}
	public String alertAndgetText(WebDriver driver) {
		String text = driver.switchTo().alert().getText();
		return text;
	}
	public void switchToWindow(WebDriver driver) {
	String parent = driver.getWindowHandle();
	Set<String> child = driver.getWindowHandles();
	child.remove(parent);
	for(String id: child) {
		driver.switchTo().window(id);
	}
		
	}

}
