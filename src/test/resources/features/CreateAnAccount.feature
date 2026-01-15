Feature: Verify create an Account 

Scenario: Create An Account
Given user is on login page
And create an account text should be display
When user enters emaill address "testingvk1@gmail.com" 
And click on create an account button
Then page user should contains "account-creation"