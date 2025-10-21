package testsuites;

import helper.Config;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import page.HomePage;

public class HomePageStepDef {
	
	
		
	    
	

	@When("Utilisateur clique sur {string}")
	public void utilisateur_clique_sur(String NomMenu) {
		
	HomePage x = new HomePage();
	
	   x.clickOnMenu(NomMenu);
	}

	@Then("La page de menu est affiche et contient {string}")
	public void la_page_de_menu_est_affiche_et_contient(String NomMenu) {
		HomePage x = new HomePage();
		x.verifmenu(NomMenu);
		Config.driver.quit();
		
	    
	}


}



