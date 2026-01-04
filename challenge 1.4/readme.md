**"Robust File Config Reader"**

**Project Overview**
Project Name: Chapter1_Challenge_1_4Scenario: You are developing a program to read a configuration file (config.txt) containing a version number and a file path. The program must handle various potential errors gracefully, ensuring it never crashes, and provide user-friendly error messages.

**Challenge Description**
The program performs the following tasks:

Reads a file named config.txt containing two lines:
First line: A number representing the config version.
Second line: A file path.


Handles specific exceptions with dedicated catch blocks:
FileNotFoundException: If config.txt does not exist.
IOException: For general file reading errors or invalid file paths.
NumberFormatException: If the first line is not a valid integer.


Validates the config version; if less than 2, throws a custom InvalidConfigVersionException.
Checks if the file path on the second line exists using File.exists(); if not, throws an IOException.
Uses a finally block to print "Config read attempt finished." regardless of success or failure.
Ensures the program does not crash by catching all possible errors.

Example Output for Test File (with content: 1\nC:\nonexistent_folder\nonexistent_file.txt):
Error: Config version too old!
Config read attempt finished.

**Requirements**

Java Version: JDK 8 or higher.
Dependencies: Uses standard Java libraries: java.io.BufferedReader, java.io.FileReader, java.io.File, and java.io.IOException.
Input: A config.txt file with two lines (version number and file path).
Constraints: Must handle specific exceptions, throw a custom exception for invalid version, and use a finally block.

**How It Works**
The program:

Uses BufferedReader to read config.txt.
Parses the first line as an integer (config version) and checks if it is less than 2.
Reads the second line as a file path and verifies its existence using File.exists().
Handles exceptions with specific catch blocks:
FileNotFoundException: For missing config.txt.
NumberFormatException: For non-integer version.
InvalidConfigVersionException: For version < 2.
IOException: For file reading issues or invalid paths.
General Exception: For unexpected errors.


Closes the BufferedReader in a finally block and prints the completion message.
Outputs user-friendly error messages for all failure cases.



**Setup and Running Instructions**

Ensure Java is Installed:

Verify Java is installed by running java -version in your terminal.
Install JDK if needed (e.g., from Oracle).


Create the Config File:

Create a file named config.txt in the same directory as the Java program.
Example content:1
C:\nonexistent_folder\nonexistent_file.txt




Compile the Program:
javac Chapter1_Challenge_1_4.java


Run the Program:
java Chapter1_Challenge_1_4


**Output:**

The program will display error messages for invalid cases or a success message if the config is valid.
Example for the test file:Error: Config version too old!
Config read attempt finished.





Testing Scenarios

Invalid Version (content: 1\nC:\nonexistent_folder\nonexistent_file.txt):Error: Config version too old!
Config read attempt finished.


Missing File (delete config.txt):Error: Config file 'config.txt' not found!
Config read attempt finished.


Non-Integer Version (content: abc\nC:\some\path.txt):Error: First line must be a valid integer!
Config read attempt finished.


Invalid Path (content: 2\nC:\nonexistent_folder\nonexistent_file.txt):Error: File path does not exist: C:\nonexistent_folder\nonexistent_file.txt
Config read attempt finished.


Valid Config (content: 2\nC:\existing_folder\existing_file.txt, assuming path exists):Config read successfully: Version = 2, Path = C:\existing_folder\existing_file.txt
Config read attempt finished.



**Assumptions**

The config.txt file, if present, has at least one line; empty files or missing second lines are handled with IOException.
File paths are provided in a format compatible with the system (e.g., Windows-style paths like C:\path\to\file).
No input validation is performed beyond the specified exceptions, as per the challenge's focus.

