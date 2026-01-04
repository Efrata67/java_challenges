**"Dungeon Game"**
**Project Overview**
Project Name: Chapter1_Challenge_1_3Scenario: You are developing a text-based dungeon game where a player navigates through 5 rooms, facing random events (traps, healing potions, or monsters) that affect their health. The goal is to survive all rooms or face defeat if health reaches zero.

**Challenge Description**
The program performs the following tasks:

Initializes the player's health to 100.
Uses a for loop to simulate navigation through 5 rooms.
In each room, generates a random event (1-3):
1 (Trap): Decreases health by 20.
2 (Healing Potion): Increases health by 15, capped at 100.
3 (Monster): Requires the player to guess a number (1-5) to defeat the monster, using a do-while loop to prompt until the correct guess.


Uses a switch statement to handle the random event.
Prints the event outcome and player's health after each room.
If health reaches 0 or below, exits the loop early with a break (implemented via return) and announces defeat.
If the player completes all 5 rooms, announces victory with the final health.

Example Output:
Entering room 1...
You found a healing potion! Health is now 100.
Entering room 2...
A trap sprung! Health is now 80.
Entering room 3...
A monster appears! Guess a number (1-5) to defeat it: 3
Wrong! Try again: 4
You defeated the monster!
Entering room 4...
You found a healing potion! Health is now 95.
Entering room 5...
A trap sprung! Health is now 75.
You cleared the dungeon! Victorious with 75 health!

OR
Entering room 1...
A trap sprung! Health is now 80.
Entering room 2...
A trap sprung! Health is now 60.
Entering room 3...
A trap sprung! Health is now 40.
Entering room 4...
A trap sprung! Health is now 20.
Entering room 5...
A trap sprung! Health is now 0.
You have been defeated in room 5.

**Requirements**

Java Version: JDK 8 or higher.
Dependencies: Uses standard Java libraries: java.util.Random for random events and java.util.Scanner for player input.
Input: Player guesses (integers 1-5) for monster events via console input.
Constraints: Uses for loop (rooms), do-while loop (monster guesses), switch statement (events), and break (early exit on defeat).

**How It Works**
The program:

Initializes player health to 100, a Random object for event generation, and a Scanner for input.
Uses a for loop to iterate through 5 rooms.
Generates a random event (1-3) using Random.nextInt(3) + 1.
Handles events with a switch statement:
Trap: Reduces health by 20.
Healing Potion: Increases health by 15, capped at 100.
Monster: Generates a random number (1-5) and uses a do-while loop to prompt for player guesses until correct.


Checks if health is 0 or below after each event; if so, prints defeat message and exits.
If all rooms are completed, prints a victory message with final health.
Closes the Scanner after the game ends.



**Setup and Running Instructions**

Ensure Java is Installed:

Verify Java is installed by running java -version in your terminal.
Install JDK if needed (e.g., from Oracle).


Compile the Program:
javac Chapter1_Challenge_1_3.java


Run the Program:
java Chapter1_Challenge_1_3


Interaction:

Follow prompts to enter guesses (1-5) when a monster appears.
The program will display room events, health updates, and the final outcome (victory or defeat).



**Assumptions**

Player inputs valid integers (1-5) for monster guesses; no input validation is implemented as per the challenge's focus.
Random events are generated fairly using Random.
The game assumes the player starts with 100 health and can survive up to 5 rooms unless defeated.



