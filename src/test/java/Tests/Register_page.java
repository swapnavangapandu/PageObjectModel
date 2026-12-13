package Tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.parasoft.parabank.pages.Register;

public class Register_page {
	 static WebDriver driver;

	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.get("https://parabank.parasoft.com/parabank/register.htm");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		Register reg = new Register(driver);
		reg.Register("Test", "v", "h.bcolony", "vckp", "Andhra", "19541", "79816879745", "115", "testv", "test@123",
				"test@123");
		reg.clickOnRegButton();
		System.out.println(reg.successRegMsg());
	}

}
