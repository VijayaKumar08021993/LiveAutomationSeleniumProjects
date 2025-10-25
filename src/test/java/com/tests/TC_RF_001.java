package com.tests;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Date;

public class TC_RF_001 {

    @Test
    public void registeringAnAccountWithMandatoryFields() {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        driver.get("https://tutorialsninja.com/demo/");
        driver.findElement(By.xpath("//span[text()='My Account']")).click();
        driver.findElement(By.linkText("Register")).click();
        driver.findElement(By.id("input-firstname")).sendKeys("Alex");
        driver.findElement(By.id("input-lastname")).sendKeys("eleven");
        driver.findElement(By.id("input-email")).sendKeys(getEmailWithTimeStamp());
        driver.findElement(By.id("input-telephone")).sendKeys("123456");
        driver.findElement(By.id("input-password")).sendKeys("12345");
        driver.findElement(By.id("input-confirm")).sendKeys("12345");
        driver.findElement(By.name("agree")).click();
        driver.findElement(By.xpath("//input[@value='Continue']")).click();

        Assert.assertTrue(driver.findElement(By.linkText("Logout")).isDisplayed());

        String expectedAccountSuccessMessage = "Your Account Has Been Created!";
        Assert.assertEquals(expectedAccountSuccessMessage,
                driver.findElement(By.xpath("//div[@id='common-success']//h1")).getText());

        String actualProperDetailsOne = "Congratulations! Your new account has been successfully created!";
        String actualProperDetailsTwo = "You can now take advantage of member privileges to enhance your online shopping experience with us.";
        String actualProperDetailsThree = "If you have ANY questions about the operation of this online shop, please e-mail the store owner.";
        String actualProperDetailsFour = "A confirmation has been sent to the provided e-mail address. If you have not received it within the hour, please ";
        String actualProperDetailsFive = "contact us";

        String expectedProperDetails = driver.findElement(By.xpath("//div[@id='content']")).getText();

        Assert.assertTrue(expectedProperDetails.contains(actualProperDetailsOne));
        Assert.assertTrue(expectedProperDetails.contains(actualProperDetailsTwo));
        Assert.assertTrue(expectedProperDetails.contains(actualProperDetailsThree));
        Assert.assertTrue(expectedProperDetails.contains(actualProperDetailsFour));
        Assert.assertTrue(expectedProperDetails.contains(actualProperDetailsFive));

        driver.findElement(By.linkText("Continue")).click();

        Assert.assertTrue(driver.findElement(By.linkText("Edit your account information")).isDisplayed());

        driver.quit();


    }

    public String getEmailWithTimeStamp(){
        String emailWithDateTime = new Date().toString().replaceAll("\\s", "").replaceAll("\\:", "");
        return emailWithDateTime +"@gmail.com";
    }
}
