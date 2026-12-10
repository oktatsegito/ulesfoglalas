package com.example;

import java.util.ArrayList;
import java.util.List;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;

public class MainController {

    @FXML
    private GridPane grid;

    @FXML
    private TextField peopleField;

    @FXML
    private Button storeButton;

    List<CheckBox> checkList = new ArrayList<>();

    @FXML
    void initialize() {
        grid.getColumnConstraints().clear();
        grid.getRowConstraints().clear();

        storeButton.setDisable(true);
        
        int columnNumber = 4;
        for (int i = 1; i <= 15; i++) {
            CheckBox cb = new CheckBox(String.valueOf(i));
            cb.setPrefWidth(45);
            cb.selectedProperty().addListener((obs, oldVal, newVal) -> updateStoreButtonState());
            checkList.add(cb);
            int column = (i-1) % columnNumber;
            int row = (i-1) / columnNumber;
            grid.add(cb, column, row);
        }
        
    }

    private void updateStoreButtonState() {
        long selectedCount = checkList.stream()
            .filter(CheckBox::isSelected)
            .count();
        storeButton.setDisable(selectedCount != Integer.parseInt(peopleField.getText()));
    }

    @FXML
    void onClickSeatButton(ActionEvent event) {

    }

    @FXML
    void onClickStoreButton(ActionEvent event) {
        System.out.println("Tárolás...");
    }

}
