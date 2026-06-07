package hust.soict.elitech.test.screen.customer.cart;

import hust.soict.elitech.aims.cart.Cart;
import hust.soict.elitech.aims.exception.DuplicateItemException;
import hust.soict.elitech.aims.media.DigitalVideoDisc;
import hust.soict.elitech.aims.screen.customer.controller.CartController;
import hust.soict.elitech.aims.store.Store;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import hust.soict.elitech.aims.exception.LimitExceededException;

public class TestCartScreen extends Application {
    private static Cart cart;
    private static Store store;
    @Override
    public void start(Stage primaryStage) throws Exception {
        // Đường dẫn tuyệt đối an toàn đến file Cart.fxml
        final String CART_FXML_FILE_PATH = "/hust/soict/elitech/aims/screen/customer/view/Cart.fxml";
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(CART_FXML_FILE_PATH));

        CartController cartController = new CartController(store, cart);
        fxmlLoader.setController(cartController);
        Parent root = fxmlLoader.load();

        primaryStage.setTitle("Cart");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    public static void main(String[] args) throws LimitExceededException, DuplicateItemException {
        cart = new Cart();

        // --- BẮT ĐẦU THÊM DỮ LIỆU TEST GIỐNG ẢNH ---
        // (Mình dùng constructor 5 tham số và thêm tạm tên đạo diễn/độ dài để không bị lỗi code của bạn)

        DigitalVideoDisc dvd1 = new DigitalVideoDisc("Fantasy", "Harry Potter and the Philosopher's Stone (2001)", "Chris Columbus", 152, 3.0f);
        cart.addMedia(dvd1);

        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Fantasy", "Harry Potter and the Chamber of Secrets (2002)", "Chris Columbus", 161, 3.5f);
        cart.addMedia(dvd2);

        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Fantasy", "Harry Potter and the Prisoner of Azkaban (2004)", "Alfonso Cuaron", 142, 5.0f);
        cart.addMedia(dvd3);

        DigitalVideoDisc dvd4 = new DigitalVideoDisc("Fantasy", "Harry Potter and the Goblet of Fire (2005)", "Mike Newell", 157, 4.5f);
        cart.addMedia(dvd4);

        // --- KẾT THÚC THÊM DỮ LIỆU ---

        launch(args);
    }
}