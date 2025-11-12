Feature: Coverfox Health Insurance test
Background:
Given I am on Homepage

Scenario: TC01 Validate CoverFox health insurance plan for single person

When  I click on get started button
And  I click on next button
And  I provide age as "24" and click on next button
And  I provide picode as "415001" and mobile no as "8888888888" and click on continue button
Then matching health insurance plans should be displayed as "48"

Scenario: TC02 validate car insurance plan

When I click on car insurance button
And  I provide Rto number and click on view quotes button
And  I provide valid details and click on view quotes button
Then I should get plan details

Scenario: TC03 validate bike insurance

When  I click on bike insurance button
And   I provide Rto number and click on view quotes button
And    I provide valid details and click on view quotes button
Then  I should get plan details


