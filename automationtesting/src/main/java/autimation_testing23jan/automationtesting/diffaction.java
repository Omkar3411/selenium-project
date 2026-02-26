package autimation_testing23jan.automationtesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class diffaction {
ChromeDriver driver;
Actions ac;
void launch() throws InterruptedException {
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://testautomationpractice.blogspot.com/");
	Thread.sleep(2000);
}
void mouseover() throws InterruptedException
{
	ac=new Actions(driver);
	WebElement pointme=driver.findElement(By.xpath("//button[text()='Point Me']"));
	ac.moveToElement(pointme).build().perform();
	Thread.sleep(2000);
}
void dragndrop()
{
	WebElement drag=driver.findElement(By.id("draggable"));
	WebElement drop=driver.findElement(By.id("droppable"));
	ac.dragAndDrop(drag, drop).build().perform();
}
public static void main(String[] args) throws InterruptedException {
	diffaction ob=new diffaction();
	ob.launch();
	ob.mouseover();
	ob.dragndrop();
}
}
