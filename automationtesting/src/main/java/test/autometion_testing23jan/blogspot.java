package test.autometion_testing23jan;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class blogspot {
	ChromeDriver driver;
void launch() {
	driver =new ChromeDriver();
	driver.get("https://testautomationpractice.blogspot.com/");
	driver.manage().window().maximize();
}
void actions_click()
{
	driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[1]/td[4]/input")).click();
	driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[2]/td[4]/input")).click();
	driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[3]/td[4]/input")).click();
	driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[4]/td[4]/input")).click();
	driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[5]/td[4]/input")).click();
	driver.findElement(By.xpath("//*[@id=\"pagination\"]/li[2]/a")).click();
	driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[1]/td[4]/input")).click();
	driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[2]/td[4]/input")).click();
	driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[3]/td[4]/input")).click();
	driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[4]/td[4]/input")).click();
	driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[5]/td[4]/input")).click();
	driver.findElement(By.xpath("//*[@id=\"pagination\"]/li[3]/a")).click();
	driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[1]/td[4]/input")).click();
	driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[2]/td[4]/input")).click();
	driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[3]/td[4]/input")).click();
	driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[4]/td[4]/input")).click();
	driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[5]/td[4]/input")).click();
	driver.findElement(By.xpath("//*[@id=\"pagination\"]/li[4]/a")).click();
	driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[1]/td[4]/input")).click();
	driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[2]/td[4]/input")).click();
	driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[3]/td[4]/input")).click();
	driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[4]/td[4]/input")).click();
	driver.findElement(By.xpath("//*[@id=\"productTable\"]/tbody/tr[5]/td[4]/input")).click();
}
void action_para()
{
	driver.findElement(By.id("input1")).sendKeys("omkar");
	driver.findElement(By.id("btn1")).click();
	driver.findElement(By.id("input2")).sendKeys("milind");
	driver.findElement(By.id("btn2")).click();
	driver.findElement(By.id("input3")).sendKeys("pawar");
	driver.findElement(By.id("btn3")).click();	
}
void footer() {
	driver.findElement(By.xpath("//*[@id=\"PageList1\"]/div/ul/li[1]/a")).click();
	driver.findElement(By.xpath("//*[@id=\"PageList2\"]/div/ul/li[2]/a")).click();
}
public static void main(String[] args) {
	blogspot ob=new blogspot();
	ob.launch();
//	ob.actions_click();
///	ob.action_para();
	ob.footer();
}
}
