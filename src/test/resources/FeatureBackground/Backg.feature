Feature: check the logout functionality

Background: User is logged in

Given user launch the chrome browser and enter the url "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"
When user enters the "Admin" and "admin123"
And click on login button

Scenario: Verify user able to see the Personal Details section

When user clicks on My Info link
And Verify user is able to see the Personal Details section
Then clicks on User logo and logout

Scenario: Verify user able to see the Quick Launch section

When user clicks on Dashboard link
And Verify user is able to see the Quick Launch section
Then clicks on User logo and logout