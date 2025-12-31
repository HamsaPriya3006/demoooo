package Pom;

import Basepackage.Baseclass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.io.IOException;

public class CreateNewAccountPage extends Baseclass {

    public By firstname = By.name("firstname");
    public By Surname = By.name("lastname");
    public By Day = By.id("day");
    public By Month = By.id("month");
    public By Year = By.id("year");
    public By gender = By.xpath("//label[text() = 'Male']");
    public By gender2 = By.xpath("//label[text() = 'Female']");
    public void FillAllDetails(String fName, String lName, String D, String M, String Y,String Gender) throws IOException {

        WebElement firstName = driver.findElement(firstname);
        firstName.sendKeys(fName);


        WebElement lastname = driver.findElement(Surname);
        lastname.sendKeys(lName);

        WebElement day = driver.findElement(Day);
        selectByValue(day, D);

        WebElement month = driver.findElement(Month);
        selectByValue(month, M);

        WebElement year = driver.findElement(Year);
        selectByValue(year, Y);

        String MALE = "male";
        String FEMALE = "female";
        if(Gender.equalsIgnoreCase(MALE)){
            driver.findElement(gender).click();
        } else if (Gender.equalsIgnoreCase(FEMALE)) {
            driver.findElement(gender2).click();

        }

        screenshot("hamsapriya");


    }


}
