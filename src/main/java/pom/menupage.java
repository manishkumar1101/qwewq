package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class menupage {
	@FindBy(id="v-pills-home-tab")
	private WebElement allbtn;
	@FindBy(id="specialdrink")
	private WebElement specialdrink;
	@FindBy(id="specialdinner")
	private WebElement specialdinner;
	@FindBy(id="speciallunch")
	private WebElement speciallunch;
	@FindBy(id="specialsweets")
	private WebElement specialsweet;
	@FindBy(id="v-pills-profile-tab")
	private WebElement item1btn;
	@FindBy (id="v-pills-messages-tab")
	private WebElement item2btn;
	
	public menupage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	
	public void allbtn() {
		allbtn.click();
	}
	public WebElement specialdrink() {
		return specialdrink;
	}
	public WebElement specialdinner() {
		return specialdinner;
	}
	public WebElement speciallunch() {
		return speciallunch;
	}
	public WebElement specialsweet() {
		return specialsweet;
	}
	public void item1tab() {
		item1btn.click();
	}
	public void item2tab() {
		item2btn.click();
	}
}
