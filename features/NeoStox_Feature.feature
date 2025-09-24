Feature: neostox Login


Scenario: Verify that user should able to login with valid credentials
Given User Opens the browser
And User Launch the portal of neostox with URL "https://neostox.com/"
When User click on the signinButton on Home Page
And User add the phonenumber as "7517050225" &  click on signin button
And User add the password as "1234" & click on signin buton 
Then capture the page title og dashboard page 
And click on the logout buttons