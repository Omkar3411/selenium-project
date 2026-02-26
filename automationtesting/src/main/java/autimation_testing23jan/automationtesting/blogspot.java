package autimation_testing23jan.automationtesting;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class blogspot{
ChromeDriver driver;
void launch_blogspot()
{
	driver=new ChromeDriver();
	driver.get("https://testautomationpractice.blogspot.com/");
	driver.manage().window().maximize();
}

public class findelements extends blogspot{

void broken_link()
{
	List<WebElement> bk=driver.findElements(By.tagName("a"));
			
}
}
