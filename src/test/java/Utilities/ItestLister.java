package Utilities;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ItestLister implements ITestListener{

	public static WebDriver driver;
	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSuccess(result);
		
		//step1--upcasting the takesscreenshot interface
		TakesScreenshot ts=(TakesScreenshot) driver;
		
		//step 2--takescreenshot using getscreenshotas methos
		File f1=ts.getScreenshotAs(OutputType.FILE);
		
		//step 3--using file class object to save the location where we need to store the screen shot
		File f2= new File("C:\\AUTOMATION CLASS-MANISH-SIR-ALL-SOFTWARE\\Cucumberproject\\Screenshot\\Pass_screenshot\\Passtestcases"+Math.random()+".png");
		
		//step 4
		try {
			FileHandler.copy(f1, f2);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailure(result);
		
		
		//step1--upcasting the takesscreenshot interface
		TakesScreenshot ts=(TakesScreenshot) driver;
		
		//step 2--takescreenshot using getscreenshotas methos
		File f1=ts.getScreenshotAs(OutputType.FILE);
		
		//step 3--using file class object to save the location where we need to store the screen shot
		File f2= new File("C:\\AUTOMATION CLASS-MANISH-SIR-ALL-SOFTWARE\\Cucumberproject\\Screenshot\\Fail_screenshot\\Failedscreenshot"+Math.random()+".png");
		
		//step 4
		try {
			FileHandler.copy(f1, f2);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	
}
