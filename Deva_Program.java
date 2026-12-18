import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Deva_Program {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();Thread.sleep(1000);
		driver.manage().window().maximize();Thread.sleep(1000);
	
			
		driver.navigate().to("https://www.selenium.dev/");
		WebElement downloads = driver.findElement(By.xpath("//span[text()='Downloads']"));
		downloads.click();
		
		driver.navigate().to("https://www.postman.com/");
		WebElement product = driver.findElement(By.xpath("//span[@id='Nav>Product']"));
		product.click();
}
