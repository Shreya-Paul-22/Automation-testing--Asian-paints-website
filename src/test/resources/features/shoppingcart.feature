#Author: kumari-shreya.paul@capgemini.com
#Keywords Summary : Asian Paints
#Feature: List of scenarios.
#Scenario: Business rule through list of steps with arguments.
#Given: Some precondition step
#When: Some key actions
#Then: To observe outcomes or validation
#And,But: To enumerate more Given,When,Then steps
#Scenario Outline: List of steps for data-driven as an Examples and <placeholder>
#Examples: Container for s table
#Background: List of steps run before each of the scenarios
#""" (Doc Strings)
#| (Data Tables)
#@ (Tags/Labels):To group Scenarios
#<> (placeholder)
#""
## (Comments)
#Sample Feature Definition Template
@tag
Feature: Asian Paints Shopping Cart 
  This is asian paints shopping cart features with negative scenarios
 
 Background:
		* Background Feature
		
		
  @tag1
  Scenario: Navigate to shopping cart
    Given User needs to be on the home page of asian paints
    When User clicks on the cart button on the right corner of the home page
    And User clicked on Start Shopping hyperLink
    And User will navigate to the Shopping page
    And User will click on the Shop now button
    Then User navigated to the product catalogue page
    
    
    @tag2
  Scenario: Navigate to product details page
    Given User needs to be on the product catalogue page
    When User clicks on the product image
    Then User navigated to the product details page
    
    @tag3
  Scenario Outline: Product availability on given pin code
    Given User needs to be on the product details page
    When User needs to enter <sheetNo> and <rowNo>
    And User clicked on the CHECK button
    Then User will able to see the availability of the product
    
    
    Examples:
    | sheetNo | rowNo |
    |0|0|
    |0|1|
    
  @tag4 #negative scenario
  Scenario Outline: Hovers and click on Add to cart button
    Given User needs to be on the product details page
    When User scrolls up and howers on the add to cart button
    And User will able to see the color change of the button
    And User filled the "<pinCode>"
    And User clicked on the add to cart button
    Then User will able to see the added to cart message
    Examples:
    |pinCode|
    |452001|
    |AWESRT|
    
    
     @tag5
  Scenario Outline: Click on buy now button and navigate to the payment page
    Given User needs to be on the product details page
    When User scrolls up and filled the "<pinCode>"
    And User howers and clicked on the buy now button
    Then User will navigate to the login page
    
    Examples:
    |pinCode|
    |452001|
    
    
    
  