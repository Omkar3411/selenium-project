package autimation_testing23jan.automationtesting;

import org.openqa.selenium.chrome.ChromeDriver;

public class fb {
public static void main(String[] args) throws InterruptedException {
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
	
	System.out.println(driver.getTitle());
	
	System.out.println(driver.getCurrentUrl());
	
	driver.navigate().to("https://www.youtube.com/");
	Thread.sleep(2000);
	
	driver.navigate().back();
	Thread.sleep(2000);
	System.out.println("navigating backword");
	
	
	driver.navigate().forward();
	Thread.sleep(2000);
	System.out.println("navigating forward");
	
	driver.navigate().refresh();
	Thread.sleep(2000);
	System.out.println("navigating refresh");
	
	driver.close();
	System.out.println("browser closed");
}
}
