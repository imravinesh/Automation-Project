package com.spotify.testscripts;


import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.spotify.generic.BaseClass;
@Listeners(com.spotify.generic.ListenerImplementation.class)
public class PlayListModule extends BaseClass{
@Test
public void acreatePlaylist() throws InterruptedException, EncryptedDocumentException, IOException {
	String songName = fUtils.getExcelData("PlaylistModule", 1, 1);
	System.out.println(songName);
	String playlistName = fUtils.getExcelData("PlaylistModule", 1, 2);
	String profilePicPath = fUtils.getExcelData("PlaylistModule", 1, 3);
	home.getCreateButton().click();
	home.getCreatePlaylistBtn().click();
	home.getMyPlaylistBtn().click();
	home.getPlaylistnameTbx().sendKeys(playlistName);
	home.getPlaylistProfilePic().sendKeys
(profilePicPath);
	home.getSavePlaylistBtn().click();
Thread.sleep(5000);
	playlist.addSongToPlaylist();
	playlist.searchSongForPlaylist(songName);
	playlist.addFirstSong(songName);
	String verifyMsg =	playlist.getAddedToPlaylistmsg();
	System.out.println(verifyMsg);
	utils.verifyText(playlist.getAddedToPlaylist(),"Added to "+playlistName);
	Assert.assertTrue(playlist.verifyMsgDisplayed());
System.out.println("Song added");

}
}
