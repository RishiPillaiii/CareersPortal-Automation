package com.studyrishi;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.Keys;

public class CareerApplication {
	public static void main(String[] args) throws InterruptedException {
		
		
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://tatasteel.ripplehire.com/candidate/?token=kYAz91uy1lFDi6FeSiRZ&lang=en&source=CAREERSITE#detail/job/640044");
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		WebElement Applynow = wait.until(
				
			  ExpectedConditions.elementToBeClickable(By.id("btn-apply")));
		      Applynow.click();
		      
			
	   WebElement Agree = wait.until(
			         ExpectedConditions.elementToBeClickable(By.id("accept")));
	                 Agree.click();
	          
	   /*driver.findElement(By.id("salutation")).click();             
	   Select title = new Select(driver.findElement(By.id("salutation")));
	   title.selectByVisibleText("Mr.");          
	   */
	   Select title = new Select(wait.until(
	         ExpectedConditions.elementToBeClickable(By.id("salutation"))));
	   title.selectByVisibleText("Mr");
	             
	   //First for Name
	   driver.findElement(By.id("firstName")).sendKeys("Rishi");

       // Middle Name
       driver.findElement(By.id("middleName")).sendKeys("Ganesh");

       // Last Name
       driver.findElement(By.id("lastName")).sendKeys("Pillai");

       // Email
       driver.findElement(By.id("emailAddr")).sendKeys("riship45@gmail.com");

       // Contact number
       driver.findElement(By.id("phoneNo")).sendKeys("9420485920");


       // ===== DOB dropdowns =====

       Select d = new Select(driver.findElement(By.id("day")));
               d.selectByVisibleText("10");

       Select m = new Select(driver.findElement(By.id("month")));
               m.selectByVisibleText("May");

       Select y = new Select(driver.findElement(By.id("year")));
               y.selectByVisibleText("2000");


       // Gender
       Select g = new Select(driver.findElement(By.id("custom1")));
               g.selectByVisibleText("Male");


       // Category
       Select c = new Select(driver.findElement(By.id("custom9")));
               c.selectByVisibleText("General");
               
       //driver.findElement(By.id("currentLocation")).sendKeys("Navi Mumbai");
   
         // ===== CURRENT CITY =====
        	   WebElement city = wait.until(
        	       ExpectedConditions.visibilityOfElementLocated(By.id("currentLocation")));

        	   // Clear any existing value first
        	   city.clear();

        	   // Type the city name
        	   city.sendKeys("Navi");

        	   // Wait for autocomplete dropdown to appear
        	   Thread.sleep(2000);  // Increased wait time

        	   // Select from dropdown
        	   city.sendKeys(Keys.ARROW_DOWN);
        	   Thread.sleep(500);  // Small pause before Enter
        	   city.sendKeys(Keys.ENTER);

        	   // Verify the value persisted (optional but recommended)
        	   Thread.sleep(1000);
        	   String cityValue = city.getAttribute("value");
        	   System.out.println("City value after selection: " + cityValue);    
               
       
    // ===== Total Experience =====
       Select ExpY = new Select(wait.until(
               ExpectedConditions.elementToBeClickable(By.id("expYears"))));
               ExpY.selectByVisibleText("0");

       Select ExpM = new Select(wait.until(
               ExpectedConditions.elementToBeClickable(By.id("expMonths"))));
               ExpM.selectByVisibleText("0");
               
       //driver.findElement(By.cssSelector(".multiselect-selected-text")).click();
      //driver.findElement(By.xpath("//*[text()='Accounting']")).click();
       

       // ===== Relevant Experience =====
        Select Rxp = new Select (wait.until(ExpectedConditions
               .elementToBeClickable(By.id("relevantExpYears"))));
               Rxp.selectByVisibleText("0");
              
        Select Rxp1 = new Select (wait.until(ExpectedConditions
                     .elementToBeClickable(By.id("relevantExpMonths"))));
                       Rxp1.selectByVisibleText("0");       
       
       Select cur = new Select(driver.findElement(By.id("currencySymbol")));
              cur.selectByVisibleText("Rs. - INR");

       driver.findElement(By.id("currentCTC")).sendKeys("600000");
       driver.findElement(By.id("expectedCTC")).sendKeys("800000");
       driver.findElement(By.id("noticePeriod")).sendKeys("10");
       //driver.findElement(By.name("custom4")).click();
       driver.findElement(By.cssSelector("input[value='No'][name='custom4']")).click();
       driver.findElement(By.cssSelector("input[value='No'][name='custom6']")).click();
       
       Select qualification = new Select(wait.until(
    	        ExpectedConditions.elementToBeClickable(By.id("custom5"))));

    	qualification.selectByVisibleText("Masters");


    	
    	// EDUCATION SPECIALIZATION 
    
    	// Step 1 → open dropdown
    	WebElement specializationDropdown = wait.until(
    	        ExpectedConditions.elementToBeClickable(
    	                By.cssSelector(".multiselect-selected-text")));

    	specializationDropdown.click();

    	// Step 2 → select option safely
    	WebElement accountingOption = wait.until(
    	        ExpectedConditions.elementToBeClickable(
    	                By.xpath("//label[normalize-space()='Computer Applications']")));

    	accountingOption.click();


    	
    	// COURSE TYPE 
  
    	Select course = new Select(wait.until(
    	        ExpectedConditions.elementToBeClickable(By.id("custom8"))));

    	course.selectByVisibleText("Full Time");    
       
      /* Select HQ = new Select(wait.until(
    		  ExpectedConditions.elementToBeClickable(By.id("custom5"))));
              HQ.selectByVisibleText("Masters");
              
       Select ES = new Select(wait.until(
    		  ExpectedConditions.elementToBeClickable(By.xpath("//span[@class='multiselect-selected-text']"))));
    		  ES.selectByVisibleText("Computer Applications");
    		  
       Select TOC = new Select(wait.until(
    	      ExpectedConditions.elementToBeClickable(By.id("custom8"))));
    	      TOC.selectByVisibleText("Full Time");
    		*/
       driver.findElement(By.id("resume")).sendKeys("C:\\Users\\Lenovo\\eclipse-workspace\\RishiPro\\src\\com\\studyrishi\\Savio_thomas_resume.pdf");

	   driver.findElement(By.id("custom7")).sendKeys("Software Testing");
	   
	   driver.findElement(By.id("termscondition")).click();   
	   
	     /*WebElement Term = wait.until(
			   
			   ExpectedConditions.elementToBeClickable(By.id("termscondition")));
	           Term.click();
	        */           
	           System.out.println("Form filled successfully!");

	   //driver.close();
	}

}
