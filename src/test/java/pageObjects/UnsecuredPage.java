package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.Map;

public class UnsecuredPage {
    WebDriver driver;


    public UnsecuredPage(WebDriver driver){
        this.driver = driver;
    }

    // Textboxes
    By firstNamePath   = By.xpath("//input[@id='firstName']");
    By lastNamePath    = By.xpath("//input[@id='lastName']");
    By ssnPath         = By.xpath("//input[@id='ssn']");
    By dobPath         = By.xpath("//input[@id='dob']");
    By homePhonePath   = By.xpath("//input[@id='homePhone']");
    By mobilePhonePath = By.xpath("//input[@id='mobilePhone']");
    By emailPath       = By.xpath("//input[@id='email']");

    // Dropdown
    By citizenshipStatusPath = By.xpath("//select[@id='citizenship']");

    // Submit button
    By submitBtnPath   = By.xpath("//button[@type='submit']");


    public void enterFirstName(String value) {
        driver.findElement(firstNamePath).clear();
        driver.findElement(firstNamePath).sendKeys(value);
    }
    public void enterLastName(String value) {
        driver.findElement(lastNamePath).clear();
        driver.findElement(lastNamePath).sendKeys(value);
    }

    public void enterSSN(String value) {
        driver.findElement(ssnPath).clear();
        driver.findElement(ssnPath).sendKeys(value);
    }

    public void enterDOB(String value) {
        driver.findElement(dobPath).clear();
        driver.findElement(dobPath).sendKeys(value);
    }

    public void selectCitizenshipStatus(String value) {
        new Select(driver.findElement(citizenshipStatusPath)).selectByVisibleText(value);
    }

    public void enterHomePhone(String value) {
        driver.findElement(homePhonePath).clear();
        driver.findElement(homePhonePath).sendKeys(value);
    }
    public void enterMobilePhone(String value) {
        driver.findElement(mobilePhonePath).clear();
        driver.findElement(mobilePhonePath).sendKeys(value);
    }
    public void enterEmail(String value) {
        driver.findElement(emailPath).clear();
        driver.findElement(emailPath).sendKeys(value);
    }

    public void clickSubmit() {
        driver.findElement(submitBtnPath).click();
        System.out.println("Data Submitted");
    }




}
