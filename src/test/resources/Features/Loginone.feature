Feature: Login

Scenario: Successful login with valid credentials

Given user launch chrome browser
When user opens URL "https://admin-demo.nopcommerce.com/login"
And user enters email as "admin@yourstore.com" and password as "admin"
And click on login
Then page title should be "Dashboard / nopCommerce administration"
When user click on logout link
And close browser


Scenario Outline: Login with Data driven
Given user launch chrome browser
When user opens URL "https://admin-demo.nopcommerce.com/login"
And user enters email as "<Email>" and password as "<Pass>"
And click on login
Then page title should be "Dashboard / nopCommerce administration"
When user click on logout link
And close browser

Examples:
|Email              |Pass|
|admin@yourstore.com|admin|
|admin1@yourstore.com|admin123|