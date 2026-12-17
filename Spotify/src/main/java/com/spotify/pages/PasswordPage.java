package com.spotify.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PasswordPage {
@FindBy(id = "password")
private WebElement passwordTbx;
@FindBy(xpath = "//span[text()='Log in']")
private WebElement loginBtn;

public PasswordPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}
public void setLogin(String pwd) {
	passwordTbx.sendKeys(pwd);
	loginBtn.click();
}
}
