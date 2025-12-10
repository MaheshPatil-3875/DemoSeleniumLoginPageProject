package seleniumPackage;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoginPage extends CommanMethods{

	public LoginPage() throws Exception {
		super();
		// TODO Auto-generated constructor stub
	}
	//Define Logger instance
	private static final Logger log = LogManager.getLogger(LoginPage.class);
	
	//click on email
	public void clickEmail() {
		clickOnWebElement("EmailID");
		log.info("Clicked on email field");
	}
	
	//Enter data into email field
	public void EnterDataInEmail() {
		EnterData("EmailID", "testdata1");
		log.info("Email id entered into the field");
	}
	
	//Clear email filed
	public void ClearEmail() {
		clearData("EmailID");
		log.info("Email filed cleared");
	}
	
	//Click on password
	public void clickpass() {
		clickOnWebElement("Password");
		log.info("Clicked on password filed");
	}
	
	//Enter data into password filed
	public void EnterDataInPass() {
		EnterData("Password", "testdata2");
		log.info("Password entered into the pass field");
	}
	
	//Clear email filed
	public void ClearPass() {
		clearData("Password");
		log.info("Password filed cleared");
	}
	
	/*getting text on webpage
	public void gettext() {
		getTextWebElements("");
	}*/
	
	//Click on button
	public void LoginButton() {
		clickOnWebElement("Button");
		log.info("Clicked on login button");
	}

}
