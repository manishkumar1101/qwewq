package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class homepage {
	
@FindBy(xpath="//a[contains(text(), 'Order Online Now')]")
private WebElement orderpage;

public homepage(WebDriver driver) {
	PageFactory.initElements(driver,this);
}

public void orderbtn() {
	orderpage.click();
}


}
