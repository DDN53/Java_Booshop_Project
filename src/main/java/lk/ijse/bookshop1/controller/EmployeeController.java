
package lk.ijse.bookshop1.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextField;


public class EmployeeController implements Initializable {
    
    @FXML
    private TextField idfild;
    @FXML
    private TextField namefild;
    @FXML
    private TextField usernamefild;
    @FXML
    private TextField passwordfild;
    @FXML
    private TextField rolefild;
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        System.out.println("Employee FXML is loaded!");
    } 
    
    @FXML
    private void handleSaveEmployee(){
       
        String name = namefild.getText();
        String user_name = usernamefild.getText();
        String password = passwordfild.getText();
        String role = rolefild.getText();
        
        System.out.println( name + "-" + user_name + "-"+ password+"-"+ role+"-");
        
        
    }
    
    
}
