#Author: Oumayma Marouani
Feature: verif menu homepage

  Scenario Outline: acceder a chaque menu de la page dacceuil
    Given Utilisateur est connecte avec le bon  username et le bon password
    When Utilisateur clique sur "<menu>"
    Then La page de menu est affiche et contient "<menu>"

    Examples: 
      | menu        |
      | Admin       |
      | PIM         |
      | Leave       |
      | Time        |
      | Recruitment |
      | My Info     |
      | Performance |
      | Dashboard   |
      | Directory   |
      | Maintenance |
      | Claim       |
