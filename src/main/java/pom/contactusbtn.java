package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class contactusbtn {
	@FindBy(id="contactus")
	private WebElement contactbtn;
	
	public contactusbtn(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public void contactbtn() {
		contactbtn.click();
	}
}
