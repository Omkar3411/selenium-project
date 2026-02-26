package autimation_testing23jan.automationtesting;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class locator {
	ChromeDriver driver;
	void launch_setup()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.demoblaze.com/");
	}
	
	void xpath_locator() throws InterruptedException {
		
//		driver.findElement(By.xpath("//a[@id='signin2']")).click();
		Thread.sleep(2000);
//		driver.findElement(By.xpath("//input[@id='sign-username']")).sendKeys("omkar");
//		driver.findElement(By.xpath("//input[@id='sign-password']")).sendKeys("omkar11");
//		driver.findElement(By.xpath("//button[@onclick='register()']")).click();
////		 2.//parentname/childname
//		driver.findElement(By.xpath("//li/a")).click();
//		4.tagname[text()='text']
//		driver.findElement(By.xpath("//a[text()='Samsung galaxy s6']")).click();
//		6.tagname[contains(text(),'value')]
		driver.findElement(By.xpath("//a[contains(text(),'Sony vaio')]")).click();
		
	}
	void css_selector() throws InterruptedException
	{
//		driver.findElement(By.cssSelector("a[id='login2'")).click();
		Thread.sleep(2000);
//		driver.findElement(By.cssSelector("input[id='loginusername']")).sendKeys("omkar");
//		driver.findElement(By.cssSelector("input[id='loginpassword']")).sendKeys("omkar11");
//		driver.findElement(By.cssSelector("button[onclick='logIn()']")).click();
//		2.tagname#idvalue
		
//		3.tagname.classname
//		driver.findElement(By.cssSelector("a.nav-link")).click();
//		4.tagname
//		driver.findElement(By.xpath("img")).click();
		
	}
	public static void main(String[] args) throws InterruptedException {
		locator ob=new locator();
		ob.launch_setup();
		ob.xpath_locator();
//		ob.css_selector();
	}
}
