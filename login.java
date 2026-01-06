package selenium_basis;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class login {
	WebDriver driver;
	
	@Before
	public void beforetest() {
	driver = new ChromeDriver();
	driver.get("https://edurelive.com/");
	}
	
	@Test
	public void atTest() {
		driver.findElement(By.name("email")).sendKeys("gopikauthaman14@gmail.com");
		driver.findElement(By.name("password")).sendKeys("123456789");
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[1]/div[4]/div/form/button")).click();
	}
	
	@After
	public void atAfter () {
		
	}

}
