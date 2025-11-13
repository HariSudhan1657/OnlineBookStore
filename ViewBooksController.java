package controlers;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.*;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;

import database.DBConnect;
import models.Book;
import java.sql.*;

public class ViewBooksController {

    @FXML private TableView<Book> bookTable;
    @FXML private TableColumn<Book, String> titleCol, authorCol;
    @FXML private TableColumn<Book, Double> priceCol;
    @FXML private TableColumn<Book, Integer> stockCol;

    @FXML
    public void initialize() {
        titleCol.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getTitle()));
        authorCol.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getAuthor()));
        priceCol.setCellValueFactory(c -> new javafx.beans.property.SimpleObjectProperty<>(c.getValue().getPrice()));
        stockCol.setCellValueFactory(c -> new javafx.beans.property.SimpleObjectProperty<>(c.getValue().getStock()));

        loadBooks();
    }

    private void loadBooks() {
        ObservableList<Book> list = FXCollections.observableArrayList();

        try (Connection con = DBConnect.getConnection()) {
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM books");

            while (rs.next()) {
                list.add(new Book(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getDouble("price"),
                    rs.getInt("stock")
                ));
            }

            bookTable.setItems(list);

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    private void onBuy(ActionEvent e) {

        Book b = bookTable.getSelectionModel().getSelectedItem();
        if (b == null) {
            new Alert(Alert.AlertType.WARNING, "Select a book").show();
            return;
        }

        try (Connection con = DBConnect.getConnection()) {

            // Reduce stock
            String q = "UPDATE books SET stock = stock - 1 WHERE id=? AND stock > 0";
            PreparedStatement ps = con.prepareStatement(q);
            ps.setInt(1, b.getId());
            ps.executeUpdate();

            // Auto remove if stock = 0
            con.createStatement().executeUpdate("DELETE FROM books WHERE stock <= 0");

            new Alert(Alert.AlertType.INFORMATION, "Book Purchased!").show();
            loadBooks();

        } catch (Exception ex) {
            new Alert(Alert.AlertType.ERROR, "Error purchasing book!").show();
            ex.printStackTrace();
        }
    }

    @FXML
    private void onBack(ActionEvent e) throws Exception {
        Parent r = FXMLLoader.load(getClass().getResource("/views/Home.fxml"));
        Stage s = (Stage)((Node)e.getSource()).getScene().getWindow();
        s.setScene(new Scene(r));
    }
}
