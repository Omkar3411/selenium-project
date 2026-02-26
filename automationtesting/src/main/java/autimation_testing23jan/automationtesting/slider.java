package autimation_testing23jan.automationtesting;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class slider {
ChromeDriver driver;
void launch()
{
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://testautomationpractice.blogspot.com/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
}
void slide()
{
	WebElement right=driver.findElement(By.xpath("//*[@id=\"slider-range\"]/span[1]"));
	Actions ac=new Actions(driver);
	ac.dragAndDropBy(right, 100, 0).build().perform();
	
	WebElement left=driver.findElement(By.xpath("//*[@id=\"slider-range\"]/span[1]"));
	Actions ac1=new Actions(driver);
	ac1.dragAndDropBy(left, -50, 0).build().perform();
}
public static void main(String[] args) {
	slider ob=new slider();
	ob.launch();
	ob.slide();
}
}
