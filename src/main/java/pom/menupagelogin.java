package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class menupagelogin {

	@FindBy (id="menu")
	private WebElement menubtn;
	
	public menupagelogin(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	public void menubtn() {
		menubtn.click();;
	}
}
