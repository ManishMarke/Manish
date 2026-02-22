package tests;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.aventstack.extentreports.Status;
import pages.HomePage;
import utilities.BaseClass;
//import utilities.Listener;


public class SampleTest extends BaseClass {   //inheritance 

	@Test(priority=0)
	public void SimpleTest1() {
		HomePage hp = new HomePage(driver);
		hp.validateHomepageContent();
		//Listener.getTest().log(Status.PASS, "Test Passed : simpleTest");
	}
}