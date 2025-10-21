package testsuites;

import helper.Config;
import io.cucumber.java.en.Given;
import page.Login;

public class CommunStepDef {

	@Given("Utilisateur est connecte avec le bon  username et le bon password")
	public void utilisateur_est_connecte_avec_le_bon_username_et_le_bon_password() {
	    Config.confChrome();
	    Config.maximizeWindow();
	    String url=("https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index");
	    Config.driver.get(url);
	    Login page = new Login();
	    page.connect("Admin", "admin123");
	    
}
}