package autimation_testing23jan.automationtesting;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ohrm {
	@Test
void ohrm_launch()
{
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://www.orangehrm.com/");
	driver.manage().window().maximize();
}
}
