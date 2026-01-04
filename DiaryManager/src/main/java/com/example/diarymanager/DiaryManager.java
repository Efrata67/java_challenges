package com.example.diarymanager;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class DiaryManager {
    private static final String ENTRIES_DIR = "entries";
    private static final String CONFIG_FILE = "diary_config.ser";
    private static final DateTimeFormatter FILE_NAME_FORMATTER = DateTimeFormatter.ofPattern("yyyy_MM_dd_HH_mm_ss");
    private static final DateTimeFormatter DISPLAY_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private DiaryConfig config;

    public DiaryManager() {
        try {
            Files.createDirectories(Paths.get(ENTRIES_DIR));
            loadConfig();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error initializing diary manager: " + e.getMessage());
            config = new DiaryConfig();
        }
    }

    private void loadConfig() throws IOException, ClassNotFoundException {
        Path configPath = Paths.get(CONFIG_FILE);
        if (Files.exists(configPath)) {
            try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(configPath))) {
                config = (DiaryConfig) ois.readObject();
            }
        } else {
            config = new DiaryConfig();
        }
    }

    private void saveConfig() {
        try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(Paths.get(CONFIG_FILE)))) {
            oos.writeObject(config);
        } catch (IOException e) {
            System.err.println("Error saving configuration: " + e.getMessage());
        }
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);
        if (config.getOwnerName() == null) {
            System.out.print("Welcome! Please enter your name: ");
            String name = scanner.nextLine();
            config.setOwnerName(name);
            saveConfig();
        }

        System.out.println("Welcome back, " + config.getOwnerName() + "!");

        while (true) {
            System.out.println("\n--- Diary Manager ---");
            System.out.println("1. Write Entry");
            System.out.println("2. Read Entries");
            System.out.println("3. Search Entries");
            System.out.println("4. Backup Entries");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    writeEntry(scanner);
                    break;
                case "2":
                    readEntries(scanner);
                    break;
                case "3":
                    searchEntries(scanner);
                    break;
                case "4":
                    backupEntries();
                    break;
                case "5":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private void writeEntry(Scanner scanner) {
        System.out.println("Enter your diary entry (type 'END' on a new line to finish):");
        StringBuilder content = new StringBuilder();
        String line;
        while (!(line = scanner.nextLine()).equals("END")) {
            content.append(line).append(System.lineSeparator());
        }

        String timestamp = LocalDateTime.now().format(FILE_NAME_FORMATTER);
        String filename = "diary_" + timestamp + ".txt";
        Path filePath = Paths.get(ENTRIES_DIR, filename);

        try (BufferedWriter writer = Files.newBufferedWriter(filePath)) {
            writer.write(content.toString());
            System.out.println("Entry saved successfully: " + filename);
        } catch (IOException e) {
            System.err.println("Error saving entry: " + e.getMessage());
        }
    }

    private void readEntries(Scanner scanner) {
        try (Stream<Path> paths = Files.list(Paths.get(ENTRIES_DIR))) {
            List<Path> entries = paths
                    .filter(Files::isRegularFile)
                    .filter(p -> p.getFileName().toString().startsWith("diary_") && p.getFileName().toString().endsWith(".txt"))
                    .sorted()
                    .collect(Collectors.toList());

            if (entries.isEmpty()) {
                System.out.println("No entries found.");
                return;
            }

            System.out.println("Available entries:");
            for (int i = 0; i < entries.size(); i++) {
                System.out.println((i + 1) + ". " + entries.get(i).getFileName());
            }

            System.out.print("Enter the number of the entry to read: ");
            try {
                int index = Integer.parseInt(scanner.nextLine()) - 1;
                if (index >= 0 && index < entries.size()) {
                    Path selectedEntry = entries.get(index);
                    System.out.println("\n--- " + selectedEntry.getFileName() + " ---");
                    try (Stream<String> lines = Files.lines(selectedEntry)) {
                        lines.forEach(System.out::println);
                    }
                    System.out.println("-----------------------------");
                } else {
                    System.out.println("Invalid selection.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input.");
            }
        } catch (IOException e) {
            System.err.println("Error reading entries: " + e.getMessage());
        }
    }

    private void searchEntries(Scanner scanner) {
        System.out.print("Enter keyword to search: ");
        String keyword = scanner.nextLine();

        try (Stream<Path> paths = Files.list(Paths.get(ENTRIES_DIR))) {
            List<Path> matches = paths
                    .filter(Files::isRegularFile)
                    .filter(p -> p.getFileName().toString().startsWith("diary_") && p.getFileName().toString().endsWith(".txt"))
                    .filter(path -> {
                        try (Stream<String> lines = Files.lines(path)) {
                            return lines.anyMatch(line -> line.contains(keyword));
                        } catch (IOException e) {
                            System.err.println("Error reading file " + path + ": " + e.getMessage());
                            return false;
                        }
                    })
                    .collect(Collectors.toList());

            if (matches.isEmpty()) {
                System.out.println("No entries found containing '" + keyword + "'.");
            } else {
                System.out.println("Found " + matches.size() + " entries:");
                matches.forEach(path -> System.out.println("- " + path.getFileName()));
            }
        } catch (IOException e) {
            System.err.println("Error searching entries: " + e.getMessage());
        }
    }

    private void backupEntries() {
        String timestamp = LocalDateTime.now().format(FILE_NAME_FORMATTER);
        String zipFileName = "backup_" + timestamp + ".zip";
        Path zipPath = Paths.get(zipFileName);

        try (ZipOutputStream zos = new ZipOutputStream(Files.newOutputStream(zipPath));
             Stream<Path> paths = Files.list(Paths.get(ENTRIES_DIR))) {

            paths.filter(Files::isRegularFile)
                    .filter(p -> p.getFileName().toString().startsWith("diary_") && p.getFileName().toString().endsWith(".txt"))
                    .forEach(path -> {
                        try {
                            ZipEntry zipEntry = new ZipEntry(path.getFileName().toString());
                            zos.putNextEntry(zipEntry);
                            Files.copy(path, zos);
                            zos.closeEntry();
                        } catch (IOException e) {
                            System.err.println("Error adding file to backup: " + path);
                        }
                    });
            System.out.println("Backup created successfully: " + zipFileName);
        } catch (IOException e) {
            System.err.println("Error creating backup: " + e.getMessage());
        }
    }
}
