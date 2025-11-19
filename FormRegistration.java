package Tnbeat2026;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FormRegistration {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        
        driver.get("https://tnbeat2025.pixous.info/#/seminarattendee");
      //river.findElement(By.xpath("//button[@id='Seminar Attendee']")).click();
        driver.findElement(By.id("FirstName")).sendKeys("Surya");
        driver.findElement(By.id("LastName")).sendKeys("Rajan");
        driver.findElement(By.id("Phone")).sendKeys("9751516288");
        driver.findElement(By.id("Email")).sendKeys("Suryarajan@gmail.com");
        WebElement genderDropdown = driver.findElement(By.xpath("//*[@id='Gender']"));
        Select genderSelect = new Select(genderDropdown);
        genderSelect.selectByVisibleText("Male");
        
        WebElement seminarDropdown = driver.findElement(By.xpath("//*[@id='Seminars']"));
        Select select = new Select(seminarDropdown);
        select.selectByVisibleText("Importance of customer centric innovation By Dr. Bhaskar");
        
        WebElement sessionDropdown = driver.findElement(By.xpath("//*[@id='sltSession']"));
        Select select1 = new Select(sessionDropdown);
        select1.selectByVisibleText("Afternoonn");
        
        WebElement stateDropdown = driver.findElement(By.xpath("//*[@id='State']"));
        Select select2 = new Select(stateDropdown);
        select2.selectByVisibleText("Tamilnadu");


        
		
	}

}
