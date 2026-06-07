package hust.soict.elitech.test.screen.customer.store;

// Import thêm class DigitalVideoDisc để tạo sản phẩm mẫu
import hust.soict.elitech.aims.cart.Cart;
import hust.soict.elitech.aims.exception.DuplicateItemException;
import hust.soict.elitech.aims.media.DigitalVideoDisc;
import hust.soict.elitech.aims.screen.customer.controller.ViewStoreController;
import hust.soict.elitech.aims.store.Store;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TestViewStoreScreen extends Application {
    private static Store store;
    private static Cart cart;
    @Override
    public void start(Stage primaryStage) throws Exception {
        final String STORE_FXML_FILE_PATH = "/hust/soict/elitech/aims/screen/customer/view/Store.fxml";
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(STORE_FXML_FILE_PATH));

        ViewStoreController viewStoreController = new ViewStoreController(store, cart);
        fxmlLoader.setController(viewStoreController);
        Parent root = fxmlLoader.load();

        primaryStage.setTitle("Store");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    public static void main(String[] args) throws DuplicateItemException {
        store = new Store();
        cart = new Cart();
        // --- BẮT ĐẦU THÊM SẢN PHẨM MẪU ---

        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation1", "Roger Allers", 87, 19.95f);
        store.addMedia(dvd1);

        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 124, 24.95f);
        store.addMedia(dvd2);

        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Aladdin", "Animation", "Ron Clements", 90, 18.99f);
        store.addMedia(dvd3);

        // --- KẾT THÚC THÊM SẢN PHẨM MẪU ---

        launch(args);
    }
}