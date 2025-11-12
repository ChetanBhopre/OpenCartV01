package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
	
	public HomePage(WebDriver driver){
		super(driver);
	}

	@FindBy(xpath= "//a[@title='My Account']//descendant::span[@class='caret']")
	WebElement Account;
	
	@FindBy(xpath="//a[@title='My Account']//following-sibling::ul//a[normalize-space()='Register']")
	WebElement Register;
	
	@FindBy(linkText="Login")
	WebElement txtLoginLink;
	
	public void clinkAccount() {
		Account.isDisplayed();
		Account.click();
	}
	
	public void clickRegister() {
		Register.click();
	}
	
	public void clickLogin() {
		txtLoginLink.click();
	}
	
}
