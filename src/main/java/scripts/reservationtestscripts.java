package scripts;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.testng.annotations.Test;

import genericLibaries.BaseClass;
import pom.reservationpage;
import pom.reservationpagebtn;

public class reservationtestscripts extends BaseClass {
	@Test
	public void reservation() throws FileNotFoundException, IOException, InterruptedException {
		reservationpagebtn rbt=new reservationpagebtn(driver);
		rbt.regbtn();
		
		reservationpage regpg=new reservationpage(driver);
		regpg.namefield(propertyFile.getData("name"));
		regpg.emailfield(propertyFile.getData("email"));
		regpg.numberfield(propertyFile.getData("number"));
		Thread.sleep(2000);
		utilities.dropDown(regpg.dropdown(),propertyFile.getData("members"));
		Thread.sleep(2000);
		regpg.time(propertyFile.getData("time"));
		regpg.date(propertyFile.getData("date"));
		regpg.bookbtn();
		
		
	}
}
