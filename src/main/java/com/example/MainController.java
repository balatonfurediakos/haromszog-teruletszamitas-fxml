package com.example;

import javafx.application.Platform;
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
        
        Alert alert = new  Alert(AlertType.INFORMATION);
        alert.setTitle("Névjegy");
        alert.setHeaderText("Triangle névjegye");
        alert.setContentText(
        "Triangle\nVerzió 0.9\n"+
        "Copyright (c) 2026, Balatonfüredi Ákos\n"+
        "Szerző: Balatonfüredi Ákos\nLicenc: Külker Gimi"
        );

        alert.initOwner(App.currentStage);
        alert.show();
    }

    @FXML
    void onClickCalcButton(ActionEvent event) {
        String baseStr = baseField.getText();

        String heightStr = heightField.getText();

        isSixSeven(baseStr);
        isSixSeven(heightStr);

        double base = -1;
        double height = -1;

        boolean isGoodInput = true;

        if (baseStr.isEmpty() || heightStr.isEmpty()) {
            isGoodInput = false;
        }

        String regex = "\\d+(\\.\\d+)?";

        if (!baseStr.matches(regex) || !heightStr.matches(regex)) {
            isGoodInput = false;
        }

        if(isGoodInput){

        base = Double.parseDouble(baseStr);
        height = Double.parseDouble(heightStr);

        if (base <= 0||height<=0) {
            System.err.println("Hiba! A bemenet helytelen");
            Alert alert = new Alert(AlertType.WARNING);
            alert.setTitle("Hiba!");
            alert.setHeaderText("Beviteli hiba...");
            alert.setContentText("Az alap és a magasság nem lehet nulla, vagy kisebb szám.");

            alert.initOwner(App.currentStage);
            alert.show();
            return ;
        }
        
        double area = base*height/2;

        areaField.setText(Double.toString(area));
        }
        else{
            System.err.println("Hiba! A bemenet helytelen");
            Alert alert = new Alert(AlertType.WARNING);
            alert.setTitle("Hiba!");
            alert.setHeaderText("Beviteli hiba...");
            alert.setContentText("Az alap, vagy a magasság helytelen.");

            alert.initOwner(App.currentStage);
            alert.show();
        }


    }

    @FXML
    void onClickExitButton(ActionEvent event) {
        Platform.exit();
        //System.exit() nem hivatalos megoldas.
    }

    @FXML
    void onClickResetButton(ActionEvent event) {
        baseField.clear();
        heightField.clear();
        areaField.clear();
    }

    public static void isSixSeven(String str) {
        if (str.equals("67")) {
        Alert alert = new Alert(AlertType.WARNING);
        alert.setTitle("67");
        alert.setHeaderText("six seven");
        alert.setContentText("676767676767676767676767676767");

        alert.initOwner(App.currentStage);
        alert.show();
    }
    }
}
