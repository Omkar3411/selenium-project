package autimation_testing23jan.automationtesting;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ISelect;
import org.openqa.selenium.support.ui.Select;

public class form {
ChromeDriver driver;
void launch() throws InterruptedException
{
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://testautomationpractice.blogspot.com/");
	Thread.sleep(5000);
	
}
void practice_form()
{
	driver.findElement(By.id("name")).sendKeys("omkar pawar");
	driver.findElement(By.id("email")).sendKeys("omkar@gmail.com");
	driver.findElement(By.id("phone")).sendKeys("91462285501");
	driver.findElement(By.id("textarea")).sendKeys("dattawadi pune");
	driver.findElement(By.id("male")).click();
	driver.findElement(By.id("sunday")).click();
	Select sel=new Select(driver.findElement(By.id("country")));
	sel.selectByVisibleText("India");
}
public static void main(String[] args) throws InterruptedException {
	form ob=new form();
	ob.launch();
	ob.practice_form();
}
}

