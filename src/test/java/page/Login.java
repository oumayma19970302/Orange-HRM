package page;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import helper.Config;

public class Login {
	


	@FindBy(name="username")
	WebElement username; 
	
	
	@FindBy(name="password")
	WebElement password;

	@FindBy(xpath=("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button"))
	WebElement submit;
	
	@FindBy(xpath=("/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/div/div[1]/div[1]/p"))
	WebElement loginKO;
	
	public Login() {
		
		PageFactory.initElements(Config.driver,this);
	}	
		
		public void connect (String userName , String passWord) {
			Config.attente(10);
			username.sendKeys(userName);
			password.sendKeys(passWord);
			
			submit.click();
			
			}
		
		public void verifinvalid(String Verif) {
			Assert.assertEquals(loginKO.getText(),Verif);
			
			
		}

	
			
		}

	
		

			
		
			
		
		



