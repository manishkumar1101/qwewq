package genericLibaries;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Screenshot {
public void getScreenshot(WebDriver driver) throws IOException{
	TakesScreenshot ts =(TakesScreenshot)driver;
	File src=ts.getScreenshotAs(OutputType.FILE);
	File dest =new File(AutoConstant.photopath);
	FileUtils.copyFile(src, dest);
	
}
}
