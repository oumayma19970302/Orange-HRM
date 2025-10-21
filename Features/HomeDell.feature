#Author: oumayma
Feature:  Dell home page 

Scenario: Selectionner un produit 

Given Admin is on homepage
When Admin mousehover on menu "Ordinateurs et accessoires"and sabmenu"Ordinateurs portables"
And Admin click on produit "Ordinateurs portables XPS"
Then Adsmin is directed to the page "Ordinateurs portables XPS"



