Feature: User Login

	Scenario: Successful Login
	    Given the user is on the nopCommerce login page
	    When the user enters valid credentials (username: "demo2@yopmail.com", password: "Abcd@1234")
	    And the user clicks on the Login button
	    Then the user should be redirected to the My Account page
	    And the user should see a welcome message
	    
	Scenario: UnSucessful Login
		Given the user is on the nopCommerce login page
		When the user enters invalid credentials(username: "test2@gmail.com", password: "Abcd@1234")
		And the user clicks on the Login button
		Then the user should not be redirected into the My Account page



