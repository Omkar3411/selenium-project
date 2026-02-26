package autimation_testing23jan.automationtesting;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class demoblazech {
	public static void main(String[] args) throws InterruptedException {
			
	//configure webdriver
		System.setProperty("wbdriver.chrome.driver","C:\\Users\\Omkar Pawar\\28thoctcorejava\\automationtesting\\driverresources\\chromedriver.exe");
		System.out.println("chromedriver configured!!");
		
		//initialized chromedriver
		ChromeDriver driver=new ChromeDriver();
		System.out.println("initialized chromedriver");
		
		driver.get("https://www.demoblaze.com/");
		System.out.println("Demo blaze launched");
		
		driver.manage().window().maximize();
		System.out.println("window maximized");
		
		driver.findElement(By.id("signin2")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.id("sign-username")).sendKeys("omkar");
		Thread.sleep(2000);
		
		driver.findElement(By.id("sign-password")).sendKeys("omkar34");
		Thread.sleep(2000);
		
		driver.findElement(By.className("klm1i")).click();
}
}
