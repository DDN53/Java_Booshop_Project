
package lk.ijse.bookshop1.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;


public class ItemController {

     @FXML
    private TextField categoryfield;

    @FXML
    private TableColumn<?, ?> colCategory;

    @FXML
    private TableColumn<?, ?> colDescription;

    @FXML
    private TableColumn<?, ?> colItemID;

    @FXML
    private TableColumn<?, ?> colItemName;

    @FXML
    private TableColumn<?, ?> colOrderLevel;

    @FXML
    private TableColumn<?, ?> colStock;

    @FXML
    private TableColumn<?, ?> colSupplierPrice;

    @FXML
    private TableColumn<?, ?> colUnitPirce;

    @FXML
    private TextField descriptionfield;

    @FXML
    private TextField idfield;

    @FXML
    private TextField namefield;

    @FXML
    private TextField orderlevelfield;

    @FXML
    private TextField stockfield;

    @FXML
    private TextField supplierpricefield;

    @FXML
    private TableView<?> tableItem;

    @FXML
    private TextField unitpricefield;

    @FXML
    void handleDeleteItem(ActionEvent event) {

    }

    @FXML
    void handleReset(ActionEvent event) {

    }

    @FXML
    void handleSaveItem(ActionEvent event) {

    }

    @FXML
    void handleUpdateItem(ActionEvent event) {

    }
    
}
