package com.spotify.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
@FindBy(xpath = "//button[@aria-label='Create']")
private WebElement createButton;
@FindBy(xpath = "//span[contains(@id,'create-playlist') and text()='Playlist']")
private WebElement createPlaylistBtn;
@FindBy(xpath = "//h1[contains(text(),'My Playlist')]")
private WebElement myPlaylistBtn;
@FindBy(xpath = "//input[@placeholder='Add a name']")
private WebElement playlistnameTbx;
@FindBy(xpath = "//input[@type='file']")
private WebElement playlistProfilePic;
@FindBy(xpath = "//span[text()='Save']")
private WebElement savePlaylistBtn;
public HomePage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}
public WebElement getCreateButton() {
	return createButton;
}
public WebElement getCreatePlaylistBtn() {
	return createPlaylistBtn;
}
public WebElement getMyPlaylistBtn() {
	return myPlaylistBtn;
}
public WebElement getPlaylistnameTbx() {
	return playlistnameTbx;
}
public WebElement getPlaylistProfilePic() {
	return playlistProfilePic;
}
public WebElement getSavePlaylistBtn() {
	return savePlaylistBtn;
}

}
