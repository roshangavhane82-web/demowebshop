Feature: Login

Scenario: Valid Login

Given User is on Login page
When User enters valid credentials
And Clicks Login button
Then User should login successfully