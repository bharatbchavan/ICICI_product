package Utilities;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class Iretry_logic  implements IRetryAnalyzer {

	
	int rtrycount=1;
	int intialrtrycount=0;
	@Override
	public boolean retry(ITestResult result) {
      if(intialrtrycount<rtrycount) {

    	  intialrtrycount++;
    	  return true;
    	  
      }
		return false;
	}

}
