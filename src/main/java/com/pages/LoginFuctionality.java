package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginFuctionality {
	
	WebDriver driver;
    //constructor
	
	public LoginFuctionality(WebDriver driver){
		this.driver=driver;
	}
	
	//locator
    By txt_user=By.xpath("//input[@placeholder='Username']");
    By txt_password=By.xpath("//input[@placeholder='Password']");
    By btnLogin=By.xpath("//button[normalize-space()='Login']");
    
    //Action method
    
    public void setUserName(String user) {
    	driver.findElement(txt_user).sendKeys(user);
    }
    
    public void setPassword(String password) {
    	driver.findElement(txt_password).sendKeys(password);
    }
    public void clickLogin() {
    	driver.findElement(btnLogin).click();
    }

    


}
