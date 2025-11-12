package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {

	public MyAccountPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath="//h2[text()='My Orders']")
	WebElement titlePage;

	public boolean ismyAccountPageExist() {
		try {
			System.out.println(titlePage.getText());
			return (titlePage.isDisplayed());
		} catch (Exception e) {
			return false;
		}
	}

	

}
