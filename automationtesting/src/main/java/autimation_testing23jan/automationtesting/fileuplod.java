package autimation_testing23jan.automationtesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class fileuplod extends launchweb {
	void file() throws InterruptedException
	{
		WebElement image=driver.findElement(By.id("imagesrc"));
		image.sendKeys("C:\\Users\\Omkar Pawar\\Desktop\\pratice\\flipkartdash2.jpg");
		Thread.sleep(3000);
		driver.close();
	}
	public static void main(String[] args) throws InterruptedException {
		fileuplod f=new fileuplod();
		f.demo_website();
		f.file();
	}

}
