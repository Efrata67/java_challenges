package com.example.chapter3_challenge_brandedweatherwidget;

import javafx.animation.ScaleTransition;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.shape.SVGPath;
import javafx.util.Duration;

public class HelloController {

    @FXML
    private TextField cityTextField;

    @FXML
    private Button refreshButton;

    @FXML
    private Label cityNameLabel;

    @FXML
    private Label tempLabel;

    @FXML
    private Label conditionLabel;

    @FXML
    private SVGPath themeShape;

    @FXML
    private Label gardeningTipLabel;

    @FXML
    private Label aqiLabel;

    @FXML
    private Label day1Temp;
    @FXML
    private Label day1Cond;

    @FXML
    private Label day2Temp;
    @FXML
    private Label day2Cond;

    @FXML
    private Label day3Temp;
    @FXML
    private Label day3Cond;

    @FXML
    public void initialize() {
        // Disable Refresh button if city text field is empty
        refreshButton.disableProperty().bind(
                Bindings.isEmpty(cityTextField.textProperty())
        );
        
        // Initial animation for the theme shape (Leaf)
        ScaleTransition st = new ScaleTransition(Duration.millis(2000), themeShape);
        st.setByX(0.2f);
        st.setByY(0.2f);
        st.setCycleCount(ScaleTransition.INDEFINITE);
        st.setAutoReverse(true);
        st.play();
    }

    @FXML
    protected void onRefreshButtonClick() {
        String city = cityTextField.getText();
        if (city == null || city.trim().isEmpty()) {
            return;
        }

        // Simulate fetching data
        cityNameLabel.setText(city);
        tempLabel.setText("22°C");
        conditionLabel.setText("Partly Cloudy");
        
        // EcoLife specific updates
        gardeningTipLabel.setText("Great day for watering your plants!");
        aqiLabel.setText("AQI: 45 (Good)");

        // Simulate Forecast
        day1Temp.setText("23°C");
        day1Cond.setText("Sunny");
        
        day2Temp.setText("21°C");
        day2Cond.setText("Rain");
        
        day3Temp.setText("20°C");
        day3Cond.setText("Cloudy");
    }
}
