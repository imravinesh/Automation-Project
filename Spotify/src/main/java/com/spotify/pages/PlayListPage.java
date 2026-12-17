package com.spotify.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PlayListPage {
	WebDriver driver;
	@FindBy(xpath = "//span[text()='Add']")
	private WebElement addSongButton;
	@FindBy(xpath = "//input[@Placeholder='Search']")
	private WebElement searchSongTextbox;
	@FindBy(xpath = "(//span[contains(text(),'Aeroplane')])[1]/following::button[@aria-label='Add to Playlist'][1]")
	private WebElement addFirstSongToPlaylistBtn;
	@FindBy(xpath = "//*[contains(text(),'Added to')]")
	private WebElement addToPlaylistMsg;
	public PlayListPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void addSongToPlaylist() {
		addSongButton.click();
	}
	public void searchSongForPlaylist(String songName) {
		searchSongTextbox.sendKeys(songName);
	}
	public void addFirstSong(String songName) {
	driver.findElement(By.xpath("(//span[contains(text(),'"+songName+"')])[1]/following::button[@aria-label='Add to Playlist'][1]")).click();
	}
	public String getAddedToPlaylistmsg() {
		return addToPlaylistMsg.getText();
	}
	public WebElement getAddedToPlaylist() {
		return addToPlaylistMsg;
	}
	public boolean verifyMsgDisplayed() {
		return addToPlaylistMsg.isDisplayed();
	}
}
