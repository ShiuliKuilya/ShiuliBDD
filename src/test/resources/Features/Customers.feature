Feature: Add customer

Scenario: Add new customer

Given user launch chrome browser
When user opens URL "https://admin-demo.nopcommerce.com/admin/"
And user enters email as "admin@yourstore.com" and password as "admin"
And click on login
Then user can view dashboard
When user clicks on customers menu
And click on customers menu item
And click on Add New button
Then user can view Add a new customer page
When user enters customers information
And click on save button
Then user can view the confirmation message "The new customer has been added successfully."
And close browser
