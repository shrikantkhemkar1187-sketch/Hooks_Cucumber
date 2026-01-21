Feature:
Test login functionality

Background:
Given user open testing browser

@Sanity1
Scenario:
validate login with correct credentials
When  user enter correct username
And user enter correct password
Then  user click on login button and user is on home page

@Sanity2
Scenario:
validate login with wrong credentials
When  user enter wrong username
And user enter wrong password
Then user click on login button and user get error for username and password

@Sanity3
Scenario:
validate login with wrong username and correct password
When user enter wrong username
And user enter correct password
Then user click on login button and user get error for username

@Sanity4
Scenario:
validate login with correct username and wrong password
When user enter correct username
And user enter wrong password
Then user click on login button and user get error for password