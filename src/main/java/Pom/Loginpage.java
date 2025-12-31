package Pom;

import Basepackage.Baseclass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Loginpage extends Baseclass {

    public By EmailField =  By.name("email");

    public By PasswordField = By.name("pass");

    public By loginBtn = By.name("login");

    public By CNA = By.xpath("//a[text()='Create new account']");


    
    public void enterTheUsername() {

        WebElement email = driver.findElement(EmailField);
        email.sendKeys("Nainika");

    }

    public void enterThePassword() {

        WebElement password = driver.findElement(PasswordField);
        password.sendKeys("3006");
    }

    public void clickTheloginBtn(){

        WebElement login = driver.findElement(loginBtn);
        login.click();

        }
        public void clicktheCNA(){
            WebElement cna = driver.findElement(CNA);
            cna.click();

        }

    }


