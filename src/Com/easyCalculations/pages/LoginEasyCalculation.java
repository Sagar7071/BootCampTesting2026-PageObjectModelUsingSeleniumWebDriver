package Com.easyCalculations.pages;//Page Object Stored in Page Class

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginEasyCalculation {

	WebDriver driver;
	//create constructor
	public LoginEasyCalculation(WebDriver driver) {
		this.driver = driver;
	}
	
	@FindBy(id = "log_email")
	WebElement email;
	
	@FindBy(name = "log_password")
	WebElement password;
	
	@FindBy(xpath = "//input[@name='log_submit']")
	WebElement loginbtn;
	
	//create method
	public void login_easy_calculation(String uname, String pass) {
		email.sendKeys(uname);
		password.sendKeys(pass);
		loginbtn.click();
	}
	
}