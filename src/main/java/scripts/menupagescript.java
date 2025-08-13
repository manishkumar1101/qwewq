package scripts;

import org.testng.annotations.Test;

import genericLibaries.BaseClass;
import pom.menupage;
import pom.menupagelogin;

public class menupagescript extends BaseClass{
	@Test
	public void mpagescript() throws InterruptedException{
	menupagelogin mpl=new menupagelogin(driver);
	mpl.menubtn();
	
	menupage mm= new menupage(driver);
		mm.allbtn();
		Thread.sleep(2000);
		utilities.mouseHover(driver,mm.specialdrink());
		Thread.sleep(2000);
		utilities.mouseHover(driver,mm.specialdinner());
		Thread.sleep(2000);
		utilities.mouseHover(driver,mm.speciallunch());
		Thread.sleep(2000);
		utilities.mouseHover(driver,mm.specialsweet());
		Thread.sleep(2000);
		mm.item1tab();
		Thread.sleep(2000);
		mm.item2tab();
	}
	
}
