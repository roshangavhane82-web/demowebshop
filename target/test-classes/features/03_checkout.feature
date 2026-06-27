Feature: Checkout

Scenario: Complete Checkout

Given Product already exists in cart
When User proceeds to checkout
And User enters billing details
And User confirms order
Then Order should be placed successfully