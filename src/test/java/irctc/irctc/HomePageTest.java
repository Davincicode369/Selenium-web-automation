package irctc.irctc;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.irctc.framework.BaseTest.baseClass;

import pages.HomePage;

public class HomePageTest extends baseClass{

	  HomePage homePage;
	   String ExpLocation = "Kochi";
	   
	  @BeforeMethod
	  public void setupPage() {
		  homePage = new HomePage(driver);
	  }
	  
	  

		
	@Test
	public void SelectFromLocation() {
	    homePage.selectFromLocation("Kochi");  
	}
	
//	@Test
//	public void verifySearchTrainBtn() {
//		homePage.verifySearchTrainBtn();
//	}
	
	@Test
	public void VerifyFromLocationvlaue() {
		String dfd= homePage.getVlaueFromLocation();
		String gdfdg = "ERNAKULAM JN - ERS (KOCHI / ERNAKULAM)";
		Assert.assertEquals(dfd, gdfdg, "Values on the from field is not same");
	}
	
	@Test
	public void selectToLocation() {
		homePage.selectToLocation("Trivndrum");
	}
	
	@Test
	public void verifyToLocation() {
		String ACToLocation = homePage.VerifyTolocation();
		String ExpectedLocation ="TRIVANDRUM CNTL - TVC (THIRUVANANTHAPURAM)";
		Assert.assertEquals(ACToLocation, ExpectedLocation, "Actual and Expected Destinaiton location not same");
	}
	

	


}
