package controlers;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;

public class HomeController {

    private void go(String page, ActionEvent e) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/views/" + page));
        Stage st = (Stage)((Node)e.getSource()).getScene().getWindow();
        st.setScene(new Scene(root));
    }

    public void onAddBook(ActionEvent e) throws Exception { go("AddBook.fxml", e); }
    public void onViewBooks(ActionEvent e) throws Exception { go("ViewBooks.fxml", e); }
    public void onExit(ActionEvent e) { System.exit(0); }
}
