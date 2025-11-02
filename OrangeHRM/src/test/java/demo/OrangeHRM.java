package demo;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import java.util.List;

import org.testng.Assert;

public class OrangeHRM {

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

	@Test (priority =1, enabled = false)
	public void loginWithInvalidCredentials() throws InterruptedException
	{
		//find username and enter valid username "Admin"
		driver.findElement(By.xpath("//input[@name = 'username']")).sendKeys("Admin");
		//find password and enter invalid password "123"
		driver.findElement(By.xpath("//input[@name = 'password']")).sendKeys("123");
		//click login
		driver.findElement(By.xpath("//button[@type = 'submit']")).submit();

		String expected_message = "Invalid credentials";
		String actual_message = driver.findElement(By.xpath("//p[@class='oxd-text oxd-text--p oxd-alert-content-text']")).getText();
		Assert.assertEquals(expected_message, actual_message);
		Thread.sleep(2000);
	}

	@Test (priority =2, enabled = false )
	public void loginTestWithValidCredentials()
	{
		logIn();

		//Verify if the login is successful by checking page title
		String PageTitle = driver.getTitle();

		if (PageTitle.equals("OrangeHRM")) {
			System.out.print("Login successful");
		} else {
			System.out.print("Login failed");
		}

		//logOut();
		Assert.assertEquals("OrangeHRM", PageTitle);

	}

	@Test (priority=3, enabled = false)
	public void addEmployee() throws IOException, InterruptedException
	{
		//login user
		logIn();

		// find PIM menu and click
		driver.findElement(By.xpath("//span[text()= 'PIM']")).click();

		//find Add Employee and click
		driver.findElement(By.xpath("//a[text()= 'Add Employee']")).click();		

		//Enter first name
		driver.findElement(By.xpath("//input[@name = 'firstName']")).sendKeys("Venus");

		//Enter last name
		driver.findElement(By.xpath("//input[@name = 'lastName']")).sendKeys("Agr");

		////////uploading user image by Autoit////////

		//click to the + button to add the image
		driver.findElement(By.xpath("//button[@class='oxd-icon-button oxd-icon-button--solid-main employee-image-action']")).click();

		Thread.sleep(5000);
		Runtime.getRuntime().exec("C://Users//Venus//Documents//Venus//projects//OrangeHRMProject//OrangeHRM//imageUpload.exe");

		Thread.sleep(5000);
		//click to save button
		driver.findElement(By.xpath("//button[normalize-space()='Save']")).click();

		//Verify employee is added by checking "personal details" tab
		driver.findElement(By.xpath("//a[text()= 'Personal Details']"));

		/* first method
		String expected_string = "Personal Details";
		String actual_string = driver.findElement(By.xpath("//h6[text() = \"Personal Details\"]")).getText();

		Assert.assertEquals(expected_string, actual_string);
		System.out.print("the employee is added");*/

		//another method
		String confirmationMessage = driver.findElement(By.xpath("//h6[text() = \"Personal Details\"]")).getText();

		if (confirmationMessage.contains("Personal Details")) {
			System.out.println("Employee is added successfully");
		}else {
			System.out.println("Failed: Employee is not added");
		}

		logOut();
		Assert.assertEquals("Personal Details", confirmationMessage);

	}

	@Test(priority=4, enabled = false)
	public void searchEmployeeByName() throws InterruptedException 
	{

		//logIn();

		// find PIM menu and click
		driver.findElement(By.xpath("//span[text()= 'PIM']")).click();

		//find Employee list tab and click
		//The normalize-space function strips leading and trailing white-space from a string, replaces sequences of whitespace characters by a single space, and returns the resulting string
		driver.findElement(By.xpath(" //a[normalize-space()='Employee List']")).click();

		//find the input field to enter employee name and enter name
		driver.findElements(By.tagName("input")).get(1).sendKeys("Venus");


		//click search button
		driver.findElement(By.xpath("//button[@type = 'submit']")).click();

		Thread.sleep(5000);
		//Verify that record is found
		List<WebElement> element = driver.findElements(By.xpath("//span[@class='oxd-text oxd-text--span']"));

		String expected_mssg = "Records Found";
		String actual_mssg = element.get(0).getText();
		System.out.println(actual_mssg);

		Assert.assertTrue(actual_mssg.contains(expected_mssg));

		//to find what element have what text
		/*
		 for (int i=0; i<element.size(); i++)
		 {
			 System.out.print("At index " + i + "text is: " + element.get(i).getText());
		 }*/

	}

	@Test(priority = 5, enabled = false)
	public void SearchEmployeeById() throws InterruptedException
	{
		logIn();
		String EmployeeId = "0360";
		String actual_text = "";

		// find PIM menu and click
		driver.findElement(By.xpath("//span[text()= 'PIM']")).click();

		//find Employee list tab and click
		//The normalize-space function strips leading and trailing white-space from a string, replaces sequences of whitespace characters by a single space, and returns the resulting string
		driver.findElement(By.xpath(" //a[normalize-space()='Employee List']")).click();

		//find the input tag and enter id
		driver.findElements(By.tagName("input")).get(2).sendKeys(EmployeeId);

		//click search button
		driver.findElement(By.xpath("//button[normalize-space()='Search']")).click();

		Thread.sleep(1000);

		// To scroll through the page I use JavaScript Executor
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)", "");
		//js.executeScript("window.scrollBy(0," + 500 + ")");

		Thread.sleep(1000);

		List <WebElement> rows = driver.findElements(By.xpath("(//div[@role = 'row'])"));

		if (rows.size()>1)
		{
			actual_text = driver.findElement(By.xpath("((//div[@role = 'row'])[2]/div[@role = 'cell'])[2]")).getText(); 
		}

		logOut();
		Assert.assertEquals(EmployeeId, actual_text);
	}

	@Test(priority = 6, enabled = false)
	public void fileUpload () throws InterruptedException, IOException{

		logIn();
		// find PIM menu and click
		driver.findElement(By.xpath("//span[text()= 'PIM']")).click();

		//find configuration tab and click
		driver.findElement(By.xpath("//span[@class='oxd-topbar-body-nav-tab-item']")).click();

		//click on Data Import
		driver.findElement(By.xpath("//a[normalize-space()='Data Import']")).click();

		//click on Browse button
		driver.findElement(By.xpath("//div[@class='oxd-file-button']")).click();

		Thread.sleep(5000);

		//using the script exe file by autoIt
		Runtime.getRuntime().exec("C://Users//Venus//Documents//Venus//projects//OrangeHRMProject//OrangeHRM//UploadFileUploadAutoIt.exe");

		Thread.sleep(5000);

		//click on Upload button
		driver.findElement(By.xpath("//button[@type='submit']")).submit();	

		logOut();

	}

	public void logIn() {
		//find username 
		driver.findElement(By.xpath("//input[@name = 'username']")).sendKeys("Admin");
		//find password
		driver.findElement(By.xpath("//input[@name = 'password']")).sendKeys("admin123");
		//click login
		driver.findElement(By.xpath("//button[@type = 'submit']")).submit();
	}

	public void logOut() 
	{

		//click to dropdown 
		driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();

		//driver.findElement(By.xpath("//a[normalize-space()='Logout']")).click();

		List <WebElement> elementlist = driver.findElements(By.xpath("//a[@class='oxd-userdropdown-link']"));

		//alternate method for logout
		/*for (int i=0; i<elementlist.size(); i++)
		{
			Thread.sleep(1000);
			System.out.println(i + ":" + elementlist.get(i).getText());

		}*/

		elementlist.get(3).click();//click on logout

	}

	@Test(priority=7, enabled = false)
	public void deleteEmployee() throws InterruptedException {

		logIn();

		// find PIM menu and click
		driver.findElement(By.xpath("//span[text()= 'PIM']")).click();

		//find Employee list tab and click
		//The normalize-space function strips leading and trailing white-space from a string, replaces sequences of whitespace characters by a single space, and returns the resulting string
		driver.findElement(By.xpath(" //a[normalize-space()='Employee List']")).click();

		//find the input field to enter employee name and enter name
		driver.findElements(By.tagName("input")).get(1).sendKeys("Venus");


		//click search button
		driver.findElement(By.xpath("//button[normalize-space()='Search']")).click();

		Thread.sleep(5000);

		//click on delete icon
		driver.findElement(By.xpath("//i[@class='oxd-icon bi-trash']")).click();

		//click on yes delete popup window
		driver.findElement(By.xpath("//button[@class='oxd-button oxd-button--medium oxd-button--label-danger orangehrm-button-margin']")).click();

		//check for message "No Records Found"
		String message = driver.findElement(By.xpath("(//span[@class='oxd-text oxd-text--span'])[1]")).getText();

		Assert.assertEquals(message, "No Records Found");

		Thread.sleep(2000);
		logOut();

	}

	@Test(priority = 8, enabled = false)
	public void employeeList() throws InterruptedException{
		
		logIn();
		//Incase of only single page is available
		/*
		// find PIM menu and click
		driver.findElement(By.xpath("//span[text()= 'PIM']")).click();

		//find Employee list tab and click
		//The normalize-space function strips leading and trailing white-space from a string, replaces sequences of whitespace characters by a single space, and returns the resulting string
		driver.findElement(By.xpath(" //a[normalize-space()='Employee List']")).click();
		
		Thread.sleep(3000);
		
		try
		{
			List <WebElement> emp_List = driver.findElements(By.xpath("//div[@class='oxd-table-card']/div /div[4]"));

			for (int j=0; j<emp_List.size(); j++)
			{
				//to print last name of each Employee from every row
				String lastName = emp_List.get(j).getText();
				System.out.println(lastName);
			}
		}
		catch(Exception e)
		{
			System.out.println("Not a number");
		}
		*/
		
		// Incase of multiple pages, pagination is used

		//find PIM Menu and click on PIM Menu
		driver.findElement(By.xpath("//span[text()='PIM']")).click();

		//Select Employee List
		driver.findElement(By.xpath("//a[normalize-space()='Employee List']")).click();
		Thread.sleep(3000);

		//find total links
		List<WebElement> totalLinksElements = driver.findElements(By.xpath("//ul[@class='oxd-pagination__ul']/li"));

		int totalLinks = totalLinksElements.size();
		
		for (int i=0; i<totalLinks; i++) //0,1,2,3 
		{
			try
			{
				String currentLinkText = totalLinksElements.get(i).getText();

				int page = Integer.parseInt(currentLinkText);
				System.out.println("Page: " + page);

				totalLinksElements.get(i).click();

				Thread.sleep(5000);
				List <WebElement> emp_List = driver.findElements(By.xpath("//div[@class='oxd-table-card']/div /div[4]"));

				for (int j=0; j<emp_List.size(); j++)
				{
					//to print last name of each Employee from every row
					String lastName = emp_List.get(j).getText();
					System.out.println(lastName);
				}
			}
			catch(Exception e)
			{
				System.out.println("Not a number");
			}
		}
		Thread.sleep(5000);
		logOut();

	}
	
	@Test (priority = 9, enabled= true)
	public void applyLeave() throws InterruptedException {
		logIn();
		
		//click on leave menu
				driver.findElement(By.linkText("Leave")).click();
				
				//click on Apply menu
				driver.findElement(By.linkText("Apply")).click();
				
				//click on leave type drop down
				driver.findElement(By.xpath("//i[@class='oxd-icon bi-caret-down-fill oxd-select-text--arrow']")).click();
				
				//select CAN-FMLA option from leave type dropdown
				driver.findElement(By.xpath("//*[contains(text(),'CAN')]")).click();
				
				//enter from date
				driver.findElement(By.xpath("//div[@class='oxd-date-input']/input")).sendKeys("2025-28-10");
				
				
				//enter comment
				driver.findElement(By.tagName("textarea")).sendKeys("This is my personal leave");
				Thread.sleep(3000);
				
				
				//click on Apply button
				driver.findElement(By.xpath("//button[@type='submit']")).click();
				
				
				Thread.sleep(5000);
				logOut();
		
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
