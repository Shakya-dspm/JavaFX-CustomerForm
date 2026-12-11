package controller;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Customer;
import model.CustomerList;

public class CustomerTableController {
    @FXML
    private TableColumn<Customer, String> colCity;

    @FXML
    private TableColumn<Customer, String> colUsername;

    @FXML
    private TableView<Customer> tblcustomer;

    @FXML
    private void initialize() {
        colUsername.setCellValueFactory(new PropertyValueFactory<>("username"));
        colCity.setCellValueFactory(new PropertyValueFactory<>("city"));
        tblcustomer.setItems(CustomerList.customerList);
    }
}
