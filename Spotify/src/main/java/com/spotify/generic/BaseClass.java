package com.spotify.generic;
/**
 * It is a generic class which contains configuration methods like
 * openBrowser, login, logout, closeBrowser
 */

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.spotify.pages.HomePage;
import com.spotify.pages.LoginPage;
import com.spotify.pages.OTPpage;
import com.spotify.pages.PasswordPage;
import com.spotify.pages.PlayListPage;
import com.spotify.pages.WelcomePage;

public class BaseClass {
	public static WebDriver driver;
	public static WelcomePage welcome;
	public static LoginPage loginPage;
	public static OTPpage otpPage;
	public static PasswordPage pwdPage;
	public static HomePage home;
	public static PlayListPage playlist;
	public static FileUtility fUtils;
	public static UtilityClass utils;
	public void initializePageClasses(WebDriver driver) {
		  welcome=new WelcomePage(driver);
		  loginPage=new LoginPage(driver);
		  otpPage=new OTPpage(driver);
		  pwdPage=new PasswordPage(driver);
		  home=new HomePage(driver);
		  playlist=new PlayListPage(driver);
	}
	@BeforeTest
	public void openBrowser() throws IOException {
		ChromeOptions opts=new ChromeOptions();
		opts.addArguments("--incognito","--user-data-dir=C:/Selenium/SpotifyProfile");
		driver=new ChromeDriver(opts);
		initializePageClasses(driver);
		fUtils=new FileUtility();
		utils=new UtilityClass(driver);
		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
		String url = fUtils.getPropertyData("url");
		driver.get(url);
		welcome.setLoginLink();
		String email = fUtils.getPropertyData("email");
		loginPage.setEmail(email);
		otpPage.continueWithPassword();
		String pwd = fUtils.getPropertyData("password");
		pwdPage.setLogin(pwd);
	}
	@AfterTest
	public void tearDown() {
//		driver.findElement(By.xpath("//img[@alt='Arijith Singh']")).click();
//		driver.findElement(By.xpath("//span[text()='Log out']")).click();
		driver.quit();
	}

}
