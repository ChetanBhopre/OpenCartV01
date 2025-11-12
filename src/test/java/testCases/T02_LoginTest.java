package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class T02_LoginTest extends BaseClass {

	@Test
	public void Login() {
		try {
			logger.info("****Starting: Login verification Test****");
			HomePage hp = new HomePage(driver);

			hp.clinkAccount();
			hp.clickLogin();

			logger.info("*******entre user name and passowrd in login page***********");
			LoginPage lp = new LoginPage(driver);
			lp.setEmail(p.getProperty("email"));
			lp.setPassword(p.getProperty("password"));
			lp.clickLogin();

			logger.info("*******verify MyAccount page*******");
			MyAccountPage ap = new MyAccountPage(driver);
			boolean targetPage = ap.ismyAccountPageExist();
			Assert.assertEquals(targetPage, true);

		} catch (Exception e) {
			logger.error("fail");

		}

	}

}
