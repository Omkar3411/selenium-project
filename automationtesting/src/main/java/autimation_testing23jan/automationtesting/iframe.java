package autimation_testing23jan.automationtesting;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class iframe {
ChromeDriver drv;
void launch()
{
	drv=new ChromeDriver();
	drv.manage().window().maximize();
	drv.get("https://demo.automationtesting.in/Frames.html");
	drv.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
}
void type()
{	WebElement w=drv.findElement(By.id("singleframe"));
	drv.switchTo().frame(0);
	drv.findElement(By.xpath("//input[@type='text']")).sendKeys("omkar");
}
public static void main(String[] args) {
	iframe ob=new iframe();
	ob.launch();
	ob.type();
}
}
