package controlers;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.ActionEvent;

import database.DBConnect;
import java.sql.*;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;

public class AddBookController {

    @FXML private TextField titleField, authorField, priceField, stockField;

    @FXML
    private void onAdd(ActionEvent e) {

        try (Connection con = DBConnect.getConnection()) {

            String q = "INSERT INTO books(title,author,price,stock) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(q);

            ps.setString(1, titleField.getText());
            ps.setString(2, authorField.getText());
            ps.setDouble(3, Double.parseDouble(priceField.getText()));
            ps.setInt(4, Integer.parseInt(stockField.getText()));

            ps.executeUpdate();
            new Alert(Alert.AlertType.INFORMATION, "Book Added!").show();

            titleField.clear();
            authorField.clear();
            priceField.clear();
            stockField.clear();

        } catch (Exception ex) {
            new Alert(Alert.AlertType.ERROR, "Error adding book!").show();
            ex.printStackTrace();
        }
    }

    @FXML
    private void onBack(ActionEvent e) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/views/Home.fxml"));
        Stage st = (Stage)((Node)e.getSource()).getScene().getWindow();
        st.setScene(new Scene(root));
    }
}
