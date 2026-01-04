**"Cryptic Message Decoder"**

**Project Overview**
'Project Name': Challenge_1_1 
'Scenario': You are a secret agent tasked with decoding a cryptic message hidden within a positive integer. The message is decoded by performing specific operations on the digits of the input number to produce a final code.
**Challenge Description**
The program takes a single positive integer as input (e.g., 13579) and performs the following operations without using loops or conditional statements:

Extracts the first digit (e.g., 1).
Extracts the last digit (e.g., 9).
Computes the product of the first and last digits (e.g., 1 * 9 = 9).
Computes the sum of the second digit and the second-last digit (e.g., 3 + 7 = 10).
Concatenates the product and sum as strings to form the final code (e.g., "9" + "10" = "910").

Expected Output: For input 13579, the program outputs:The decrypted code is: 910

**Requirements**

Java Version: JDK 8 or higher.
Dependencies: None (uses standard Java libraries: java.util.Scanner and java.lang.Math).
Input: A positive integer with at least two digits.
Constraints: No if statements or loops; only variables, arithmetic operators (/, %, *, +), and type conversion are used.

**How It Works**
The program:

Uses Scanner to read a positive integer from the console.
Extracts digits using division (/) and modulus (%) operators:
Last digit: number % 10.
First digit: Divide by 10^(number of digits - 1), where the number of digits is calculated using Math.log10.
Second digit: Divide by 10^(number of digits - 2) and take modulus 10.
Second-last digit: Divide by 10 and take modulus 10.
Calculates the product of the first and last digits.
Calculates the sum of the second and second-last digits.
Concatenates the product and sum as strings using String.valueOf.
Outputs the final decrypted code.


**Setup and Running Instructions**

Ensure Java is Installed:

Verify Java is installed by running java -version in your terminal.
Install JDK if needed (e.g., from Oracle).


Compile the Program:
javac Chapter1_Challenge_1_1.java


Run the Program:
java Chapter1_Challenge_1_1


**Input:**

Enter a positive integer when prompted (e.g., 13579).


**Output:**

The program will display the decrypted code (e.g., The decrypted code is: 910).



Example
Input:
Enter a positive integer: 13579

Output:
The decrypted code is: 910

Assumptions

The input is a positive integer with at least two digits to ensure the second and second-last digits exist.
Invalid inputs (e.g., non-integers or single-digit numbers) are not handled, as per the challenge's focus on variables and operators.



