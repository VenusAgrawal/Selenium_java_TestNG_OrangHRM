package Tests;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import PageObjects.DashBoardPage;
import PageObjects.LoginPage;

public class LoginTest {
	
	public String baseUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	public WebDriver driver;
	
	@BeforeTest
	public void setUp()
	{
		System.out.println("Before Test executed");
		// TODO Auto-generated method stub
		driver=new ChromeDriver();

		//maximise windows
		driver.manage().window().maximize();

		//open url
		driver.get(baseUrl);

		//wait for element to appear
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60)); //60 seconds
	}
	
	@Test (priority =1, enabled = true)
	public void loginWithInvalidCredentials() throws InterruptedException
	{
		LoginPage lp = new LoginPage(driver);
		//enter username
		lp.setUserName("Admin");
		
		//enter wrong password
		lp.setPassword("admin");
		
		//click login button
		lp.clickLoginBtn();
		
		String expected_message = "Invalid credentials";
		
		//getting invalid credentials message
		String actual_message = lp.getInvalidTxt(); 
		
		Assert.assertEquals(expected_message, actual_message);
		Thread.sleep(2000);
	}
	
	@Test (priority =2, enabled = true )
	public void loginTestWithValidCredentials()
	{
		
		LoginPage lp = new LoginPage(driver);
		
		DashBoardPage dp = new DashBoardPage(driver);
		
		//enter username
		lp.setUserName("Admin");
		
		//enter wrong password
		lp.setPassword("admin123");
		
		//click login button
		lp.clickLoginBtn();
		
		//Verify if the login is successful by checking page title
		String PageTitle = dp.getPageTitle();

		if (PageTitle.equals("OrangeHRM")) {
			System.out.print("Login successful");
		} else {
			System.out.print("Login failed");
		}

		//logOut();
		Assert.assertEquals("OrangeHRM", PageTitle);

	}
	
	@AfterTest
	public void tearDown() throws InterruptedException
	{
		Thread.sleep(6000); //wait for 6 seconds before quitting
		//logOut();
		driver.close();
		driver.quit();
	}

}
