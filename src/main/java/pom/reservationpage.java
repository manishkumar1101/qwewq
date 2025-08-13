package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class reservationpage {
	@FindBy(id="name")
	private WebElement namefield;
	@FindBy(id="email")
	private WebElement emailfield;
	@FindBy(id="phone")
	private WebElement numberfield;
	@FindBy(id="person")
	private WebElement dropdown;
	@FindBy(id="submit")
	private WebElement booktablebtn;
	@FindBy(id="time")
	private WebElement time;
	@FindBy(id="date")
	private WebElement date;
	 public reservationpage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}
	
	public void namefield(String name) {
		namefield.sendKeys(name);
	}
	public void emailfield(String email) {
		emailfield.sendKeys(email);
	}
	public void numberfield(String number) {
		numberfield.sendKeys(number);
	}
	public WebElement dropdown() {
		return dropdown;
	}
	public void time(String value) {
		time.sendKeys(value);
	}
	public void date(String dates) {
		date.sendKeys(dates);
	}
	public void bookbtn() {
		booktablebtn.click();
	}
}
