package autimation_testing23jan.automationtesting;

import java.awt.Window;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;


public class newtab {
	ChromeDriver driver;
	void launch()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.selenium.dev/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
	}
	 void newtab()
	{
		WebElement ne=driver.findElement(By.tagName("body"));
		ne.sendKeys(Keys.CONTROL+"t");
		driver.navigate().to("https://www.youtube.com/?feature=ytca");
		
	driver.switchTo().newWindow(WindowType.TAB);
	driver.navigate().to("https://onlineresults.unipune.ac.in/Result/Dashboard/Default");
	}
	 void newwindow()
	 {
		 
	 }
	public static void main(String[] args) {
		newtab ob=new newtab();
		ob.launch();
		ob.newtab();
	}
}
