Feature: Study Data table in BDD
Scenario: Test Gmail login
Given  I am on login page
When I provide details and click on login button
|username|password|msg|
|test1234|1234|welcome|
|test7890|7890|thankyou|
Then I should navigate to index
