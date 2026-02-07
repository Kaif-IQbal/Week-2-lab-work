package org.example.csc311_assignment01_gettingstarted;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class AppController {

    @FXML
    private Label welcomeText;

    // ToDo 01: add two text fields to the GUI so that the user can find the sum
    @FXML
    private TextField numberField1;

    @FXML
    private TextField numberField2;

    // ToDo 02: when the button is clicked show the output on the screen
    // ToDo 03: you should accept only the numeric values
    @FXML
    protected void onCalculateButtonClick() {
        try {
            double num1 = Double.parseDouble(numberField1.getText());
            double num2 = Double.parseDouble(numberField2.getText());

            double sum = num1 + num2;

            welcomeText.setText("Sum: " + sum);
        } catch (NumberFormatException e) {
            welcomeText.setText("Please enter numeric values only!");
        }
    }
}
