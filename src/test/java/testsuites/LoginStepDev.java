package testsuites;

import helper.Config;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import page.Login;

public class LoginStepDev {


		@Given("admin is on login page")
		public void admin_is_on_login_page() {
		   Config.confChrome();
		   Config.maximizeWindow();
		   String url="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		   Config.driver.get(url);
		   
		     
		  
		}
		
		@When("admin enter correct username and correct password")
		public void admin_enter_correct_username_and_correct_password() {
		Login page = new Login();
		
		page.connect("Admin" , "admin123");		
		}

		@Then("admin is directed to the homePage")
		public void admin_is_directed_to_the_home_page() {
		    
		}
		@When("admin enter wrong username {string} and wrong password {string}")
		public void admin_enter_wrong_username_and_wrong_password(String userName, String passWord) {
		 Login oumayma = new Login();
		 oumayma.connect(userName, passWord);
		}
			
		

		@Then("admin is still on loginpage that contains message {string}")
		public void admin_is_still_on_loginpage_that_contains_message(String x) {
		Login oumayma = new Login ();
		
		oumayma.verifinvalid(x);
		
		
		
	
		
		}
		
}	
