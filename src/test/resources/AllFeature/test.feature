Feature:
Test the Application for Hooks annotation

@Sanity @Regression
Scenario:
Validate the Google application
When user is on google home page
Then user validate google title page
And user validate google url 

@Regression @Sanity
Scenario:
Validate Facebook application
When user is on facebook home page
Then user validate facebook title page
And user validate facebook url

@Regression 
Scenario:
Validate Amezon application
When user is on amezon home page
Then user validate amezon title page
And user validate amezon url