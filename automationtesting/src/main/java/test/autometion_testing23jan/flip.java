package test.autometion_testing23jan;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class flip {
	 ChromeDriver driver;

	    void launch() throws InterruptedException {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.flipkart.com/");
	       Thread.sleep(5000);
	    }
	    void screenshot( ) throws IOException {
	    	File ts=driver.getScreenshotAs(OutputType.FILE);
	    	File dest=new File("C:\\Users\\Omkar Pawar\\Desktop\\pratice\\flipkartdash2.jpg");
	    	FileHandler.copy(ts, dest);
	    }
	    void  partial_screenshot(){
	    WebElement image=driver.findElement(By.xpath("//img[@a"))	
	    }
	    public static void main(String[] args) throws IOException, InterruptedException {
			flip ob=new flip();
			ob.launch();
			ob.screenshot();
		}
} 

