#Oumayma Marouani
Feature: orangeHRM login page 

Scenario: login with valid credentials 
Given admin is on login page 
When admin enter correct username and correct password 
Then admin is directed to the homePage

Scenario: Login with Invalid credentials 
Given admin is on login page
When admin enter wrong username "oumayma" and wrong password "proservices"
Then admin is still on loginpage that contains message "Invalid credentials" 
