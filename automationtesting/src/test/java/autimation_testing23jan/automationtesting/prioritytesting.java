package autimation_testing23jan.automationtesting;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class prioritytesting {
	ChromeDriver driver;
	@Test(priority=1)
void apple()
{
	driver=new ChromeDriver();
}
@Test(priority=2)
void cat()
{
	driver.get("https://www.orangehrm.com/");
}
@Test(priority=3)
void ball()
{
	driver.manage().window().maximize();
}
}
