# Author: Neotech Academy

Feature: Dashboard Menu

	@menu
	Scenario:
		Given The user is logged in with valid credentials
		Then I want to validate the items in main menu
			|Admin|
			|PIM|
			|My Info|
			|Discipline|
			|Reports Catalog|
			|More|
			|Maintenance|
	