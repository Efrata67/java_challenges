# Personal Diary Manager

## Project Overview
The Personal Diary Manager is a command-line application designed to help users write, read, and manage their daily diary entries. It stores entries as individual text files and provides features like searching and backing up data.

## Features
1.  **Entry Management**:
    *   Writes entries to text files with timestamped filenames (e.g., `diary_2023_10_25_14_30_45.txt`).
    *   Uses `LocalDateTime` for accurate timestamping.
2.  **Read Mode**:
    *   Lists all available diary entries.
    *   Allows users to select and read specific entries.
3.  **Search Functionality**:
    *   Search through all diary entries for specific keywords.
4.  **Backup**:
    *   Creates a ZIP archive of all diary entries for safekeeping.
5.  **Configuration**:
    *   Persists user preferences (e.g., owner name) using object serialization.

## Design Choices
*   **File Handling**: The `java.nio.file` API (Files, Paths) is used for robust file operations, including creating directories, listing files, and reading/writing text.
*   **Streams**: Java Streams are utilized for filtering, sorting, and processing file lists and content efficiently, particularly in the `readEntries`, `searchEntries`, and `backupEntries` methods.
*   **Serialization**: `DiaryConfig` class implements `Serializable` to store application state (owner name) across sessions.
*   **User Interface**: A simple console-based menu system driven by `java.util.Scanner` ensures easy interaction.
*   **Error Handling**: `try-catch` blocks are implemented to handle `IOException` and other potential errors gracefully, ensuring the application doesn't crash unexpectedly.

## How to Use
1.  **Run the Application**: Execute the `Launcher` class.
2.  **First Run**: You will be prompted to enter your name.
3.  **Menu Options**:
    *   **1. Write Entry**: Type your thoughts. Enter `END` on a new line to save and exit writing mode.
    *   **2. Read Entries**: View a list of entries and enter the number of the one you wish to read.
    *   **3. Search Entries**: Enter a keyword to find all entries containing that text.
    *   **4. Backup Entries**: Create a ZIP backup of your entries in the application directory.
    *   **5. Exit**: Close the application.

## Project Structure
*   `src/main/java/com/example/diarymanager/`
    *   `Launcher.java`: Entry point of the application.
    *   `DiaryManager.java`: Core logic for managing the diary.
    *   `DiaryConfig.java`: Configuration class for serialization.
*   `entries/`: Directory where diary text files are stored (created automatically).
*   `diary_config.ser`: Serialized configuration file.
