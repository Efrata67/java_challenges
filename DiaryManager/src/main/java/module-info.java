module com.example.diarymanager {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.diarymanager to javafx.fxml;
    exports com.example.diarymanager;
}