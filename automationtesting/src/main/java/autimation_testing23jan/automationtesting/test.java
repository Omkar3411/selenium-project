package autimation_testing23jan.automationtesting;

import org.openqa.selenium.chrome.ChromeDriver;

public class test {
	public static void main(String[] args) throws InterruptedException {
		//configure webdriver
		System.setProperty("wbdriver.chrome.driver","C:\\Users\\Omkar Pawar\\28thoctcorejava\\automationtesting\\driverresources\\chromedriver.exe");
		System.out.println("chromedriver configured!!");
		
		//initialized chromedriver
		ChromeDriver driver=new ChromeDriver();
		System.out.println("initialized chromedriver");
		
		driver.get("https://www.unipune.ac.in/");
		System.out.println("sppu launched");
		
		System.out.println(driver.getTitle());
		
		driver.navigate().to("https://www.myntra.com/");
		Thread.sleep(2000);
		System.out.println("navigating myntra");
		
		System.out.println(driver.getCurrentUrl());
		
		
		driver.navigate().to("https://www.nykaa.com/?");
		Thread.sleep(2000);
		System.out.println("navigating to nykaa");
		
		
	}

}
