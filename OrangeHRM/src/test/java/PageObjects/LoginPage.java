package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

//By using Page factory
public class LoginPage {
	
	//Object of Webdriver created
	WebDriver d;
	
	//find all the web elements of login page
	@FindBy(name = "username")
	WebElement username;
	
	@FindBy(name = "password")
	WebElement password;
	
	@FindBy(xpath = "//button[@type = 'submit']")
	WebElement loginBtn;
	
	@FindBy(xpath = "//p[@class='oxd-text oxd-text--p oxd-alert-content-text']")
	WebElement invalidMssg;
	
	//creating parameterised constructor to initialise web elements
	
	public LoginPage(WebDriver driver) 
	{
		d=driver;
		PageFactory.initElements(d, this);
	}
	
	//methods for operations
	public void setUserName(String name)
	{
		username.sendKeys(name);
	}
	
	public void setPassword(String pwd)
	{
		password.sendKeys(pwd);
	}
	
	public void clickLoginBtn()
	{
		loginBtn.submit();
	}
	
	public String getInvalidTxt()
	{
		return (invalidMssg.getText());
	}
	

}
