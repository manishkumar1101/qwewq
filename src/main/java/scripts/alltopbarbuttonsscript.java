package scripts;

import org.testng.annotations.Test;

import genericLibaries.BaseClass;
import pom.contactusbtn;
import pom.homepage;
import pom.menupagelogin;
import pom.reservationpagebtn;

public class alltopbarbuttonsscript extends BaseClass {
	@Test
	public void allbtn() {
	
		homepage hp=new homepage(driver);
		hp.orderbtn();
		menupagelogin mp=new menupagelogin(driver);
		mp.menubtn();
		contactusbtn cus=new contactusbtn(driver);
		cus.contactbtn();
		reservationpagebtn reg=new reservationpagebtn(driver);
		reg.regbtn();
	}
}
