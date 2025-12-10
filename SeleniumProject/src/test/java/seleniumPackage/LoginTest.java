package seleniumPackage;

import org.testng.annotations.Test;

public class LoginTest {
	
	@Test
	public void Logintest() throws Exception {
		
		//Creating object of LoginTest
		LoginPage login = new LoginPage();
		
		login.clickEmail();
		login.EnterDataInEmail();
		Thread.sleep(2000);
		login.clickpass();
		login.EnterDataInPass();
		Thread.sleep(2000);
		login.LoginButton();
		
	}

}
