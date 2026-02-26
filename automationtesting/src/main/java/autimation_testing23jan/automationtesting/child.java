package autimation_testing23jan.automationtesting;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

public class child extends parent {

    void regist_form() {

        driver.findElement(By.id("vfb-5")).sendKeys("Omkar");
        driver.findElement(By.id("vfb-7")).sendKeys("pawar");
        driver.findElement(By.id("vfb-31-1")).click();
        driver.findElement(By.id("vfb-20-0")).click();

        driver.findElement(By.id("vfb-13-address")).sendKeys("Dattawadi");
        driver.findElement(By.id("vfb-13-address-2")).sendKeys("Pune, Dattawadi");
        driver.findElement(By.id("vfb-13-city")).sendKeys("Pune");
        driver.findElement(By.id("vfb-13-state")).sendKeys("Maharashtra");
        driver.findElement(By.id("vfb-13-zip")).sendKeys("411038");

        // Country dropdown
        driver.findElement(By.xpath("//span[@aria-haspopup='true']")).click();
        WebElement searchBox = driver.switchTo().activeElement();
        searchBox.sendKeys("India");
        searchBox.sendKeys(Keys.ENTER);

        driver.findElement(By.id("vfb-14")).sendKeys("omkarpawar@gmail.com");

        WebElement dob = driver.findElement(By.id("vfb-18"));
        dob.sendKeys("09/29/2003");
        dob.sendKeys(Keys.ENTER);

        // Time dropdown
        driver.findElement(By.xpath("//*[@id='item-vfb-16']/span[1]//span[2]")).click();
        driver.switchTo().activeElement().sendKeys("04", Keys.ENTER);

        driver.findElement(By.xpath("//*[@id='item-vfb-16']/span[2]//span[2]")).click();
        driver.switchTo().activeElement().sendKeys("40", Keys.ENTER);

        driver.findElement(By.id("vfb-19")).sendKeys("9923338151");
        driver.findElement(By.id("vfb-23")).sendKeys("My name is Omkar");

        driver.findElement(By.name("vfb-3")).sendKeys("55");

        driver.findElement(By.id("vfb-4")).sendKeys(Keys.ENTER);
    }

    public static void main(String[] args) {

        child ob = new child();
        ob.launch();
        ob.regist_form();
    }
}
