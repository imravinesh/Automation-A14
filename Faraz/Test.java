package amitkumarsingh;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class demo {
	@Test
public void sample() {
	WebDriver  driver= new ChromeDriver();
	driver.manage().window().maximize();
}
}
