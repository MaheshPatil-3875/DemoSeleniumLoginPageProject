package seleniumPackage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CommanMethods extends masterPage {

	public CommanMethods() throws Exception {
		super();
		// TODO Auto-generated constructor stub
	}
	
	//getting text of Webelement in web page
	public void getTextWebElements(String xpathkey)
	{
		String getTextOfElement = driver.findElement(By.xpath(locator.getProperty(xpathkey))).getText();
		System.out.println(getTextOfElement);
	}
	
	//click on webelement
	public void clickOnWebElement(String xpathkey) {
		driver.findElement(By.xpath(locator.getProperty(xpathkey))).click();
	}
	
	//clear the webelement
	public void clearData(String xpathkey) {
		driver.findElement(By.xpath(locator.getProperty(xpathkey))).clear();
	}
	
	//Enter data into the field
	public void EnterData(String xpathkey, String testdata) {
		driver.findElement(By.xpath(locator.getProperty(xpathkey))).sendKeys(td.getProperty(testdata));
	}
	
	//Mouse over on element
	public void MouseOver(String xpathkey) {
		//declaring Action class for handling mouse simulation
		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(By.xpath(locator.getProperty(xpathkey)))).build().perform();
	}
	
	//click list of webelement
	public void ClicklistOfWebElement(String xpathkey, String testdata) {
		
		List<WebElement> listOfWebElement = driver.findElements(By.xpath(locator.getProperty(xpathkey)));
		
		for(int i=0; i<listOfWebElement.size(); i++)
		{
			if(listOfWebElement.get(i).getText().equalsIgnoreCase(td.getProperty(testdata))) 
			{
				listOfWebElement.get(i).click();
			}
		}
		
	}
	
	//Select dropdown values by using visible text
	public void SelectDropdowmValue(String xpathkey, String testdata)
	{
		WebElement wb = driver.findElement(By.xpath(locator.getProperty(xpathkey)));
		
		Select select = new Select(wb);
		select.selectByVisibleText(td.getProperty(testdata));
	}
	
	//Handling Explicit waits- visibilityOFElementLocated
	public void HandlingExplicitWaits_visibilityOfElementLocated(String xpathkey, String testdata)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // ✅ Correct
		WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locator.getProperty(xpathkey))));
		element.sendKeys(td.getProperty(testdata));
	}
	
	//handling Explicit waits- ElementTobeclickable
	public void HandlingExplicitWaits_ElementToBeClickable(String xpathkey) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(locator.getProperty(xpathkey))));
		element.click();
	}

}
