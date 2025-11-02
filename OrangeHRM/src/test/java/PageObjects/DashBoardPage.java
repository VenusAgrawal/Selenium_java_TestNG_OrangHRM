package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class DashBoardPage {
	
	//Object of Webdriver created
	WebDriver d;
	
	//Constructor
	public DashBoardPage(WebDriver driver) 
	{
		d=driver;
		PageFactory.initElements(d, this);
	}
	
	public String getPageTitle()
	{
		return (d.getTitle());
	}
}
