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
        "Triangle\nVerzió 1.0\n"+
        "Copyright (c) 2026, Balatonfüredi Ákos\n"+
        "Szerző: Balatonfüredi Ákos\nLicenc: Külker"
        );

        alert.initOwner(App.currentStage);
        alert.setResizable(true);
        alert.show();
    }

    @FXML
    void onClickCalcButton(ActionEvent event) {

        TriangleDto triangleDto = getData();

        isSixSeven(triangleDto.baseStr);
        isSixSeven(triangleDto.heightStr);

        double base = -1;
        double height = -1;

        boolean isGoodInput = false;
        isGoodInput = isNotEmpty(triangleDto);
        isGoodInput = isNumber(triangleDto);

        if(isGoodInput){

            base = Double.parseDouble(triangleDto.baseStr);
            height = Double.parseDouble(triangleDto.heightStr);

            isGoodInput = isBiggerThanZero(base);
            isGoodInput = isBiggerThanZero(height);

            if (isGoodInput) {
                Triangle triangle = new Triangle(base,height);
                areaField.setText(Double.toString(triangle.getArea()));
            }
            else{
                lessThanZeroError();
            }
            }
        else{
                wrongInputError();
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


    //Fuggvenyek
    //_____________________________________-

    private TriangleDto getData(){
        TriangleDto triangleDto = new TriangleDto();
        triangleDto.baseStr = baseField.getText();
        triangleDto.heightStr = heightField.getText();
        return  triangleDto;
    }


    private  boolean isNotEmpty(TriangleDto triangleDto) {
        if (triangleDto.baseStr.isEmpty()||triangleDto.heightStr.isEmpty()) {
            return false;
        }
        return true;
    }


    public static boolean isNumber(TriangleDto triangleDto) {
        String regex = "\\d+(\\.\\d+)?";
        if (!triangleDto.heightStr.matches(regex) ||
            !triangleDto.baseStr.matches(regex)) {
            return false;
        }
        return true;
    }


    private boolean isBiggerThanZero(double duble){
        if (duble<=0) {
            return false;
        }
        return true;
    }

    
    private void wrongInputError(){
        System.err.println("Hiba! A bemenet helytelen");
        Alert alert = new Alert(AlertType.WARNING);
        alert.setTitle("Hiba!");
        alert.setHeaderText("Beviteli hiba...");
        alert.setContentText("Vagy nincs bemenet, vagy nem szám.");
        alert.initOwner(App.currentStage);
        alert.show();
    }


    private void lessThanZeroError(){
        System.err.println("Hiba! A bemenet helytelen");
        Alert alert = new Alert(AlertType.WARNING);
        alert.setTitle("Hiba!");
        alert.setHeaderText("Beviteli hiba...");
        alert.setContentText("Az alap és a magasság nem lehet nulla, vagy kisebb szám.");
        alert.initOwner(App.currentStage);
        alert.show();
    }




    //67
    //__________________________________________
    private void isSixSeven(String str) {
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
