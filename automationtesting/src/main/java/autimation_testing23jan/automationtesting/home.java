package autimation_testing23jan.automationtesting;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class home {
ChromeDriver driver;
void launch_setup() throws InterruptedException
{
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	Thread.sleep(2000);
	
}
void expath_loc()
{
	driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("admin");
}
public static void main(String[] args) throws InterruptedException 
{
	home ob1=new home();
	ob1.launch_setup();
	ob1.expath_loc();

	}
}
