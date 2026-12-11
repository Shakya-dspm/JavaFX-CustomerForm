package controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import model.Customer;
import model.CustomerList;


public class AddCustomerController {

    @FXML
    private Button btnSubmit;

    @FXML
    private TextField txtUsername;

    @FXML
    private TextField txtCity;

    @FXML
    private void btnSubmit(ActionEvent actionEvent) {
        String username = txtUsername.getText();
        String city = txtCity.getText();

        if (username.trim().isEmpty() || city.trim().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText("Enter both username and city");
            alert.showAndWait();
            return;
        }

        Customer customer = new Customer(username, city);
        CustomerList.customerList.add(customer);

        txtUsername.clear();
        txtCity.clear();
    }

    public void setUsername(ActionEvent actionEvent) {
        txtCity.requestFocus();
    }

    public void setCity(ActionEvent actionEvent) {
        btnSubmit.fire();
        txtUsername.requestFocus();
    }
}
