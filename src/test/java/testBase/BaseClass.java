package testBase;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager; //Log4j
import org.apache.logging.log4j.Logger; //Log4j
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

	public static WebDriver driver;
	public Logger logger;
	public Properties p;

	@BeforeClass
	@Parameters({ "os", "browser" })
	public void setUp(String os, String br) throws IOException {
		// Loding configue.properties file

		FileReader file = new FileReader("src/test/resources/configue.properties");
		p = new Properties();
		p.load(file);

		logger = LogManager.getLogger(this.getClass());

		switch (br.toLowerCase()) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "egde":
			driver = new ChromeDriver();
			break;
		default:
			System.out.println("invalide browser name");
			return;

		}

		driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(p.getProperty("appURl"));
		driver.manage().window().maximize();
	}

	@AfterClass
	public void tearDown() {
		driver.quit();
	}

	public String ramdonString() {
		String anyString = RandomStringUtils.randomAlphabetic(5);
		return anyString;
	}

	public String randomNum() {

		String generatedString1 = RandomStringUtils.randomNumeric(10);
		return generatedString1;
	}

	public String random_password() {
		String anyString = RandomStringUtils.randomAlphabetic(3);
		String generatedString1 = RandomStringUtils.randomNumeric(3);

		return (anyString + "@" + generatedString1);
	}
}
