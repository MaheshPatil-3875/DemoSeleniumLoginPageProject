package seleniumPackage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class masterPage {
	
	public static WebDriver driver;
	public Properties prop;
	public Properties locator;
	public Properties td;
	WebDriverWait wait;
	
	public masterPage() throws Exception{
		
		//Config Properties file implementation
		FileInputStream config = new FileInputStream(".\\src\\main\\resources\\config.properties");
		prop = new Properties();
		prop.load(config);
		
		//Locators Properties file implementation
		FileInputStream loc = new FileInputStream(".\\src\\main\\resources\\locator.properties");
		locator = new Properties();
		locator.load(loc);
		
		//Locators Properties file implementation
		FileInputStream tdp = new FileInputStream(".\\src\\main\\resources\\testdata.properties");
		locator = new Properties();
		locator.load(tdp);
		
		//Launching browsers
		if(prop.getProperty("browser").equalsIgnoreCase("chrome"))
		{
			driver= new ChromeDriver();
		}
		else if(prop.getProperty("browser").equalsIgnoreCase("firefox"))
		{
			driver = new FirefoxDriver();
		}
		else if(prop.getProperty("browser").equalsIgnoreCase("edge"))
		{
			driver= new EdgeDriver();
		}
		else {
			System.out.println("No Browsers details found");
		}
		
		//Maximizing windows 
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.get(prop.getProperty("url"));
		
		
	}

}
