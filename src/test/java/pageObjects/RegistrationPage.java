package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage {

	public RegistrationPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(id = "input-firstname")
	WebElement txtFname;

	@FindBy(id = "input-lastname")
	WebElement txtLName;

	@FindBy(id = "input-email")
	WebElement txtEMail;

	@FindBy(id = "input-telephone")
	WebElement txtTelephone;

	@FindBy(id = "input-password")
	WebElement txtPassword;

	@FindBy(id = "input-confirm")
	WebElement txtConfirmPassword;

	@FindBy(xpath = "//input[@type='checkbox']")
	WebElement policyChecckBox;

	@FindBy(xpath="//input[@value='Continue']") 
	WebElement regsSubmit;

	@FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement msgConfirmation;

	public void setFname(String fname) {
		txtFname.sendKeys(fname);
	}

	public void setLname(String lname) {
		txtLName.sendKeys(lname);
	}

	public void setEmail(String email) {
		txtEMail.sendKeys(email);
	}

	public void setTelephoneNum(String num) {
		txtTelephone.sendKeys(num);
	}

	public void setPassword(String pwd) {
		txtPassword.sendKeys(pwd);
	}

	public void setConfirmPassword(String pwd) {
		txtConfirmPassword.sendKeys(pwd);
	}

	public void setPrivacyPolicy() {
		policyChecckBox.click();
	}

	public void clickSubmit() {
		regsSubmit.click();
	}

	public String getRegMsg() {
		try {
			return (msgConfirmation.getText());
		} catch (Exception e) {
			return (e.getMessage());
		}
	}

}
