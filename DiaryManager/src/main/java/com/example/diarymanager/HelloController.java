package com.example.diarymanager;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class HelloController {
    @FXML
    private ListView<String> entriesListView;
    @FXML
    private TextArea contentArea;
    @FXML
    private TextField searchField;
    @FXML
    private Button saveButton;

    private static final String ENTRIES_DIR = "entries";
    private static final DateTimeFormatter FILE_NAME_FORMATTER = DateTimeFormatter.ofPattern("yyyy_MM_dd_HH_mm_ss");

    public void initialize() {
        try {
            Files.createDirectories(Paths.get(ENTRIES_DIR));
            refreshEntriesList();
        } catch (IOException e) {
            showAlert("Error", "Could not initialize entries directory: " + e.getMessage());
        }

        entriesListView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                loadEntryContent(newValue);
                saveButton.setDisable(true);
                contentArea.setEditable(false);
            }
        });
    }

    private void refreshEntriesList() {
        try (Stream<Path> paths = Files.list(Paths.get(ENTRIES_DIR))) {
            List<String> entries = paths
                    .filter(Files::isRegularFile)
                    .filter(p -> p.getFileName().toString().startsWith("diary_") && p.getFileName().toString().endsWith(".txt"))
                    .map(p -> p.getFileName().toString())
                    .sorted()
                    .collect(Collectors.toList());
            entriesListView.setItems(FXCollections.observableArrayList(entries));
        } catch (IOException e) {
            showAlert("Error", "Could not list entries: " + e.getMessage());
        }
    }

    private void loadEntryContent(String filename) {
        Path filePath = Paths.get(ENTRIES_DIR, filename);
        try {
            String content = Files.readString(filePath);
            contentArea.setText(content);
        } catch (IOException e) {
            showAlert("Error", "Could not read entry: " + e.getMessage());
        }
    }

    @FXML
    protected void onReadClick() {
        String selected = entriesListView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            loadEntryContent(selected);
        } else {
            showAlert("Info", "Please select an entry to read.");
        }
    }

    @FXML
    protected void onNewEntryClick() {
        entriesListView.getSelectionModel().clearSelection();
        contentArea.clear();
        contentArea.setEditable(true);
        saveButton.setDisable(false);
        contentArea.requestFocus();
    }

    @FXML
    protected void onSaveClick() {
        String content = contentArea.getText();
        if (content.isEmpty()) {
            showAlert("Warning", "Cannot save empty entry.");
            return;
        }

        String timestamp = LocalDateTime.now().format(FILE_NAME_FORMATTER);
        String filename = "diary_" + timestamp + ".txt";
        Path filePath = Paths.get(ENTRIES_DIR, filename);

        try {
            Files.writeString(filePath, content);
            refreshEntriesList();
            entriesListView.getSelectionModel().select(filename);
            showAlert("Success", "Entry saved as " + filename);
            saveButton.setDisable(true);
            contentArea.setEditable(false);
        } catch (IOException e) {
            showAlert("Error", "Could not save entry: " + e.getMessage());
        }
    }

    @FXML
    protected void onSearchClick() {
        String keyword = searchField.getText();
        if (keyword == null || keyword.isEmpty()) {
            refreshEntriesList();
            return;
        }

        try (Stream<Path> paths = Files.list(Paths.get(ENTRIES_DIR))) {
            List<String> matches = paths
                    .filter(Files::isRegularFile)
                    .filter(p -> p.getFileName().toString().startsWith("diary_") && p.getFileName().toString().endsWith(".txt"))
                    .filter(path -> {
                        try {
                            return Files.readString(path).contains(keyword);
                        } catch (IOException e) {
                            return false;
                        }
                    })
                    .map(p -> p.getFileName().toString())
                    .collect(Collectors.toList());
            entriesListView.setItems(FXCollections.observableArrayList(matches));
        } catch (IOException e) {
            showAlert("Error", "Search failed: " + e.getMessage());
        }
    }

    @FXML
    protected void onBackupClick() {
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
            showAlert("Success", "Backup created: " + zipFileName);
        } catch (IOException e) {
            showAlert("Error", "Backup failed: " + e.getMessage());
        }
    }

    @FXML
    protected void onExitClick() {
        Platform.exit();
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
