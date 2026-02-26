package autimation_testing23jan.automationtesting;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class fbtestcase {
public static void main(String[] args) {
	//configure webdriver
	System.setProperty("wbdriver.chrome.driver","C:\\Users\\Omkar Pawar\\28thoctcorejava\\automationtesting\\driverresources\\chromedriver.exe");
	System.out.println("chromedriver configured!!");
	
	//initialized chromedriver
	ChromeDriver driver=new ChromeDriver();
	System.out.println("initialized chromedriver");
	
	driver.get("https://www.facebook.com/");
	System.out.println("fb launched");
	
	driver.manage().window().maximize();
	System.out.println("window maximized");
	
	driver.findElement(By.id("email")).sendKeys("omkar@3411");
	
	driver.findElement(By.id("pass")).sendKeys("omkar");
	driver.findElement(By.name("login")).click();

}
}
