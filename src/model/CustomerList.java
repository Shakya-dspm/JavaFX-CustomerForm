package model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class CustomerList {
    private CustomerList() {

    }

    public static final ObservableList<Customer> customerList = FXCollections.observableArrayList();
}
