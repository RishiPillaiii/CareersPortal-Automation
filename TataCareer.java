//package com.studyrishi;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//public class TataCareer {
//
//	public static void main(String []args) {
//		//System.out.print("Heloo");
//		WebDriver driver = new ChromeDriver();
//		driver.get("https://www.tatasteel.com");
//		driver.getPageSource();
//		driver.getCurrentUrl();
//		driver.getTitle();
//		driver.findElement(By.className("humberger_icon")).click();
//		driver.close();
//		
//	}
//}



package com.studyrishi;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class TataCareer {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        // Open site
        driver.get("https://www.tatasteel.com");
        
        // PRINT these values
        System.out.println("Title: " + driver.getTitle());
        System.out.println("URL: " + driver.getCurrentUrl());
        System.out.println("Page Source length: " + driver.getPageSource().length());
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement menu = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("button[class*='menu'], .humberger_icon")));

        menu.click();
        Thread.sleep(3000); 
        driver.findElement(By.className("over_menu_close")).click();
        //driver.quit();
        driver.findElement(By.className("home_link")).click();
        driver.findElement(By.className("phone_link")).click();
        Thread.sleep(3000);
        driver.findElement(By.className("search_link")).click();
        driver.close();
        
        
        
        
    }
}
