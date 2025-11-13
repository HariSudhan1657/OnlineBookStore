package controlers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import models.Book;

public class CartHelper {

    private static ObservableList<Book> cart = FXCollections.observableArrayList();

    public static void addToCart(Book b) {
        cart.add(b);
    }

    public static ObservableList<Book> getCartList() {
        return cart;
    }

    public static void clearCart() {
        cart.clear();
    }
}
