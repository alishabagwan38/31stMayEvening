Feature: Coverfox Health Insurance test
Scenario: TC01 Validate CoverFox health insurance plan for single person
Given I am on Homepage
When  I click on get started button
And  I click on next button
And  I provide age as "24" and click on next button
And  I provide picode as "415001" and mobile no as "8888888888" and click on continue button
Then matching health insurance plans should be displayed as "48"

 
 