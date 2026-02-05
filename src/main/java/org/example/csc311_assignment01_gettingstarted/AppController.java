package org.example.csc311_assignment01_gettingstarted;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class AppController {
    @FXML
    private Label welcomeText;
    @FXML
    private TextField text1;
    @FXML
    private TextField text2;

    // ToDo 01: add two text fields to the GUI so that the user can find the sum

    // ToDo 02: when the button is clicked show the output on the screen

    // ToDo 03: you should accept only the numeric values

    // ToDo 04: modify the CSS file to make the background of the application Lightblue and the button color red

    // ToDo 05: commit changes and push back to the same repo


    @FXML
    protected void onCalculateButtonClick()
    {
        try
        {
            double int1 = Double.parseDouble(text1.getText());
            double int2 = Double.parseDouble(text2.getText());
            welcomeText.setText(String.valueOf(int1 + int2));
        }
        catch (NumberFormatException e)
        {
            welcomeText.setText("Only input a numeric value");
        }
        catch (NullPointerException e)
        {
            welcomeText.setText("Both fields must be filled");
        }
    }
}