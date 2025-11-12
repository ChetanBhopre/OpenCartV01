package testCases;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import testBase.BaseClass;

public class TC001_Account_RegisterFunctionality extends BaseClass {

	@Test
	public void accountRegister() {
		try {
			logger.info("****** starting: TC001_Account_RegisterFunctionality ************** ");
			HomePage hp = new HomePage(driver);
			hp.clinkAccount();
			hp.clickRegister();

			RegistrationPage regPage = new RegistrationPage(driver);
			regPage.setFname(ramdonString().toUpperCase());
			regPage.setLname(ramdonString().toUpperCase());
			String email = ramdonString() + "@gmail.com";
			regPage.setEmail(email);
			System.out.println(email);
			regPage.setTelephoneNum(randomNum());
			String password = random_password();
			regPage.setPassword(password);
			regPage.setConfirmPassword(password);
			System.out.println(password);
			regPage.setPrivacyPolicy();
			regPage.clickSubmit();

			String regmsg = regPage.getRegMsg();

			Assert.assertEquals(regmsg, "Your Account Has Been Created!");
		} catch (Exception e) {
			logger.error("failed");
			

		}
	}

//	public String ramdonString() {
//		String anyString = RandomStringUtils.randomAlphabetic(5);
//		return anyString;
//	}
//
//	public String randomNum() {
//
//		String generatedString1 = RandomStringUtils.randomNumeric(10);
//		return generatedString1;
//	}
//
//	public String random_password() {
//		String anyString = RandomStringUtils.randomAlphabetic(3);
//		String generatedString1 = RandomStringUtils.randomNumeric(3);
//
//		return (anyString+"@"+generatedString1);
//	}

}
