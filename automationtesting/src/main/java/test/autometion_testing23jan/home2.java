package test.autometion_testing23jan;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

class home2 {
	ChromeDriver driver;
 void launch() {
	 driver=new ChromeDriver();
	 driver.get("https://demo.automationtesting.in/Register.html");
 }
  void mousover() {
      Actions ap=new Actions(driver);
	 ap.moveToElement(driver.findElement(By.linkText("SwitchTo"))).build().perform();

	 driver.findElement(By.linkText("Windows")).click();
  }
	 void window1() {
     driver.findElement(By.linkText("Open New Tabbed Windows")).click();
     driver.findElement(By.linkText("click")).click();
	 }
	 
	 void window2() throws InterruptedException {
	 driver.findElement(By.linkText("Open New Seperate Windows")).click();
     driver.findElement(By.xpath("//button[@onclick='newwindow()']")).click();
     Thread.sleep(2000);
	 
  }
	 void window3() {
		 driver.findElement(By.linkText("Open Seperate Multiple Windows")).click();
		 driver.findElement(By.xpath("//button[@onclick='multiwindow()']")).click();
	 }
  
  public static void main(String[] args) throws InterruptedException {
	  home2 ob=new home2();
	  ob.launch();
	  ob.mousover();
	  ob.window1();
	  ob.window2();
	  ob.window3();
}
}