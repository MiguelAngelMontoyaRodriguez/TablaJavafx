package com.miguel.datatable;

import javafx.collections.FXCollections;
import javafx.collections.ObservableArray;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class PrimaryController{

    @FXML
    private TextField txtName;
    @FXML
    private TextField txtSex;
    @FXML
    private TextField txtCity;
    @FXML
    private TableView <Contacts> tabContacts;
    @FXML
    private TableColumn <Contacts, String>colName;

    @FXML
    private TableColumn <Contacts, String>colSex;
    
    @FXML
    private TableColumn <Contacts, String>colCity;
    @FXML
    private Button btnSave;
    
    

   private ObservableList<Contacts> contacts= FXCollections.observableArrayList();
@FXML
public void initialize(){
    colName.setCellValueFactory(new PropertyValueFactory<>("name"));
    colSex.setCellValueFactory(new PropertyValueFactory<>("sex"));
    colCity.setCellValueFactory(new PropertyValueFactory<>("city"));
}
@FXML
private void btnSave(ActionEvent Event){
    if(!"".equals(txtName.getText().trim()) && !"".equals(txtSex.getText().trim()) && !"".equals(txtCity.getText().trim())){
        contacts.add(new Contacts(txtName.getText().trim(), txtSex.getText().trim(), txtCity.getText().trim()));
        tabContacts.setItems(contacts);
        tabContacts.refresh();
        txtName.setText("");
        txtSex.setText("");
        txtCity.setText("");
        Alert alerta1 = new Alert(Alert.AlertType.INFORMATION);
        alerta1.setTitle("Guardado");
        alerta1.setHeaderText(null);
        alerta1.setContentText("El contacto fue guardado exitosamente.");
        alerta1.showAndWait();
        }else{
        Alert alerta2 = new Alert(Alert.AlertType.WARNING);
        alerta2.setTitle("Incompleto");
        alerta2.setHeaderText(null);
        alerta2.setContentText("No se ha guardado debido a campos incompletos.");
        alerta2.showAndWait();
    }

}
}