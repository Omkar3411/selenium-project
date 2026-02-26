package autimation_testing23jan.automationtesting;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

public class demoblazeedge {
public static void main(String[] args) throws InterruptedException {
	System.setProperty("wbdriver.edge.driver", "C:\\Users\\Omkar Pawar\\28thoctcorejava\\automationtesting\\driverresources\\msedgedriver.exe");
	System.out.println("edge confirmed");
	
	//initialized chromedriver
	EdgeDriver driver=new EdgeDriver();
	System.out.println("initialized edgedriver");
	
	driver.get("https://www.demoblaze.com/");
	System.out.println("demoblaze start");
	
	driver.manage().window().maximize();
	System.out.println("window maximized");
	
	driver.findElement(By.id("login2")).click();
	Thread.sleep(2000);
	
	driver.findElement(By.id("loginusername")).sendKeys("omkar");
	Thread.sleep(2000);
	
	driver.findElement(By.id("loginpassword")).sendKeys("omkar34");
	Thread.sleep(2000);
}
}
