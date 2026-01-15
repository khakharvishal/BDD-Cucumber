Feature: Login page feature

@smoke
Scenario: Login page title
Given user is on login page
When user gets the title of the home page
Then page title should be "Login - My Shop"
@Regression
Scenario: Forgot password link 
Given user is on login page
Then forgot password link should be display
@smoke
Scenario: Login with correct cradentials
Given user is on login page
When user enters username "testingvk@gmail.com"
And user enters password "testingvk1234"
Then click on login button