package autimation_testing23jan.automationtesting;

import org.openqa.selenium.chrome.ChromeDriver;

public class launchweb {
ChromeDriver driver;
void demo_website()
{
	driver=new ChromeDriver();
	driver.get("https://demo.automationtesting.in/Register.html");
	driver.manage().window().maximize();
}
}
