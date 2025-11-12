Feature: Multiple data set for coverfox health insurance

Scenario Outline:
: TC01 Validate CoverFox health insurance plan for single person
Given I am on Homepage
When  I click on get started button
And  I click on next button
And  I provide age as "<age>" and click on next button
And  I provide picode as "<pincode>" and mobile no as "<mobile no>" and click on continue button
Then matching health insurance plans should be displayed as "<results>"
Example:
|age|pincode|mobile no|results|
|23|415001|8888888888|90|
|22|415002|7777777777|80|
|24|415003|7878900123|70|


