package basic;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class CreatePlaylist {
public static void main(String[] args) throws InterruptedException {
System.setProperty("webdriver.chrome.driver",
"./src/test/resources/chromedriver.exe");
	ChromeOptions opts=new ChromeOptions();
	opts.addArguments("--incognito");
	WebDriver driver=new ChromeDriver(opts);
	driver.quit();
//	driver.manage().window().maximize();
////	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
//	driver.get("https://open.spotify.com/");
//	driver.findElement(By.xpath("//span[text()='Log in']")).click();
//	driver.findElement(By.id("username")).sendKeys("Automation@email.com");
//	driver.findElement(By.xpath("//span[text()='Continue']")).click();
//	driver.findElement(By.xpath("//a[contains(text(),'password')]")).click();
//	driver.findElement(By.id("password")).sendKeys("Automation@123");
//	driver.findElement(By.xpath("//span[text()='Log in']")).click();
//	driver.findElement(By.xpath("//button[@aria-label='Create']")).click();
//	driver.findElement(By.xpath
//("//span[contains(@id,'create-playlist') and text()='Playlist']")).click();
//driver.findElement(By.xpath("//h1[contains(text(),'My Playlist')]")).click();
//driver.findElement(By.xpath("//input[@placeholder='Add a name']")).sendKeys("Vibezzz");
//driver.findElement(By.xpath("//input[@type='file']")).sendKeys
//("C:\\Users\\PYSPIDERS-203\\eclipse-workspace\\Spotify\\files\\vibezzz.jpg");
//driver.findElement(By.xpath("//span[text()='Save']")).click();
//Thread.sleep(10000);
//driver.findElement(By.xpath("//span[text()='Add']")).click();
//driver.findElement(By.xpath("//input[@Placeholder='Search']")).sendKeys("Aeroplane");
//driver.findElement(By.xpath
//("(//span[contains(text(),'Aeroplane')])[1]/following::button[@aria-label='Add to Playlist'][1]")).click();
//String verifyMsg = driver.findElement(By.xpath("//*[contains(text(),'Added to')]")).getText();
//System.out.println(verifyMsg);
//driver.findElement(By.xpath("//button[@aria-label='Close']")).click();
//driver.findElement(By.xpath("//img[@alt='Arijith Singh']")).click();
//driver.findElement(By.xpath("//span[text()='Log out']")).click();
//driver.quit();


}
}
