import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent customerRoot = FXMLLoader.load(getClass().getResource("/view/addCustomer.fxml"));
        primaryStage.setTitle("Add Customer");
        primaryStage.setScene(new Scene(customerRoot));
        primaryStage.setX(100);
        primaryStage.setY(200);
        primaryStage.show();

        Parent tableRoot = FXMLLoader.load(getClass().getResource("/view/customerTable.fxml"));
        Stage tableStage = new Stage();
        tableStage.setTitle("Customer Table");
        tableStage.setScene(new Scene(tableRoot));
        tableStage.setX(600);
        tableStage.setY(200);
        tableStage.show();
    }
}