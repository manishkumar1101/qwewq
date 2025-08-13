package scripts;

import java.io.FileNotFoundException;
import java.io.IOException;

import org.testng.annotations.Test;

import genericLibaries.BaseClass;
import pom.homepage;
import pom.orderpage;

public class orderpagescript extends BaseClass{
	@Test
	public void orderpg() throws FileNotFoundException, IOException {
		homepage hp=new homepage(driver);
		hp.orderbtn();
		orderpage op=new orderpage(driver);
		utilities.dropDown(op.fooditem(),propertyFile.getData("fooditem"));
		utilities.dropDown(op.specialitem(),propertyFile.getData("Choose"));
		op.foodqt(propertyFile.getData("num"));
		utilities.dropDown(op.deliverytype(),propertyFile.getData("venue"));
		utilities.dropDown(op.deliveryarea(),propertyFile.getData("place"));
		op.submit();
		
	}
}
