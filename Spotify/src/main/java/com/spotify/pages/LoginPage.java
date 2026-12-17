package com.spotify.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
@FindBy(id="username")
private WebElement emailTbx;
@FindBy(xpath = "//span[text()='Continue']")
private WebElement continueBtn;
public LoginPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}
public void setEmail(String email) {
	emailTbx.sendKeys(email);
	continueBtn.click();
}
}
