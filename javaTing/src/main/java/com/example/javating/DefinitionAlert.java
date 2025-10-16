package com.example.javating;

import javafx.scene.control.Alert;


public class DefinitionAlert {
    public static void show(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle("Information");
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}