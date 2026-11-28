package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;

public class MainController {
    @FXML
    private TextField areaField;

    @FXML
    private TextField baseField;

    @FXML
    private TextField heightField;

    @FXML
    private Label mainTitle;

    @FXML
    void onClickAboutButton(ActionEvent event) {

    }

    @FXML
    void onClickCalcButton(ActionEvent event) {
        String baseStr = baseField.getText();
 
        String heightStr = heightField.getText();

        if (heightStr.equals("67")||baseStr.equals("67"))  {
            Alert alert = new Alert(AlertType.WARNING);
            alert.setTitle("67");
            alert.setHeaderText("six seven");
            alert.setContentText("676767676767676767676767676767");
        }
        
       if(!baseStr.isEmpty() && !heightStr.isEmpty()){

        double base = Double.parseDouble(baseStr);
        double height = Double.parseDouble(heightStr);
        double area = base*height/2;

        areaField.setText(Double.toString(area));
        }
        else{
            System.err.println("Hiba! A bemenet helytelen");
            Alert alert = new Alert(AlertType.WARNING);
            alert.setTitle("Hiba!");
            alert.setHeaderText("Beviteli hiba...");
            alert.setContentText("Az alap, vagy a magasság helytelen.");
        }


    }

    @FXML
    void onClickExitButton(ActionEvent event) {

    }

    @FXML
    void onClickResetButton(ActionEvent event) {

    }

}
