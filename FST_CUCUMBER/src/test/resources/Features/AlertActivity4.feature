Feature: Testing the javascripts Alert
	
	Scenario: Alert test simple
	
		Given the Alert page verify the page
		When the simple Alert is clicked 
		Then Alert should me triggered 
		
	Scenario: Alert test for confrimation
		
		Given the Alert page verify the page
		When the confrimation Alert is clicked 
		Then Alert should me triggered 
	
	Scenario: Alert test for prompt
		
		Given the Alert page verify the page
		When the prompt Alert is clicked 
		Then Alert should me triggered 