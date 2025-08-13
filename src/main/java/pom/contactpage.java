package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class contactpage {
@FindBy(xpath="//input[@name='Name']")
private WebElement name;
@FindBy(xpath="//input[@name='Subject']")
private WebElement sub;
@FindBy(xpath="//input[@name='Email']")
private WebElement email;
@FindBy(xpath="//textarea[@name='Message']")
private WebElement message;
@FindBy(xpath="//button[text()='Submit']")
private WebElement submit;


public contactpage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public void name(String names) {
	name.sendKeys(names);
}
public void sub(String subject) {
	sub.sendKeys(subject);
}
public void email(String emails) {
	email.sendKeys(emails);
}
public void message(String msg) {
	message.sendKeys(msg);
}
public void submit() {
	submit.click();
}

}
