package autimation_testing23jan.automationtesting;

	import org.openqa.selenium.By;
	import org.openqa.selenium.Keys;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class parent {

		ChromeDriver driver;
		 void launch() {
			 driver=new ChromeDriver();
			 driver.get("https://vinothqaacademy.com/demo-site/");
			 driver.manage().window().maximize();
			  
		 }
		 
	}

