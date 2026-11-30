# SCPM
Super cool password manager



Field	Details
Test Case ID	TC04
Test Name	Entering a letter instead of a number
Test Objective	To test whether the program handles alphabetical input correctly in the main menu.
Preconditions	The user has successfully logged in.
Test Input	A
Expected Result	The program displays an error message stating that the input is invalid and prompts the user to enter a valid menu option again.
Actual Result (before fix)	The program throws an InputMismatchException and terminates.
Actual Result (after fix)	The program displays an error message and returns to the main menu.
Test Status	Pass (after fix)