package scripts;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.testng.annotations.Test;

import genericLibaries.BaseClass;
import pom.contactusbtn;
import pom.contactpage;
public class contactpagescript extends BaseClass {
	@Test
	public void contactpage() throws FileNotFoundException, IOException, InterruptedException {
		contactusbtn ctc=new contactusbtn(driver);
		ctc.contactbtn();
//		Thread.sleep(3000);
		contactpage ctp=new contactpage(driver);
		ctp.name(propertyFile.getData("names"));
//		Thread.sleep(3000);
		ctp.sub(propertyFile.getData("subject"));
		
		ctp.email(propertyFile.getData("emails"));
		
		ctp.message(propertyFile.getData("msg"));
		Thread.sleep(3000);
		ctp.submit();
	}
}
