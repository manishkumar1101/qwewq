package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class reservationpagebtn {
	@FindBy(xpath="//a[text()='Reservation']")
	private WebElement registbtn;
	
	
 public reservationpagebtn(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	public void regbtn() {
		registbtn.click();
	}
}
