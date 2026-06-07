package hust.soict.elitech.aims.screen.customer.controller;

import hust.soict.elitech.aims.cart.Cart;
import hust.soict.elitech.aims.exception.ItemNotFoundException;
import hust.soict.elitech.aims.media.Media;
import hust.soict.elitech.aims.media.Playable;
import hust.soict.elitech.aims.store.Store;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class CartController {

    @FXML
    private Button btnPlay;

    @FXML
    private Button btnRemove;

    @FXML
    private TextField tfFilter;

    @FXML
    private RadioButton radioBtnFilterId;

    @FXML
    private RadioButton radioBtnFilterTitle;

    // Khai báo thêm một danh sách đặc biệt để hỗ trợ việc lọc
    private FilteredList<Media> filteredList;

    @FXML
    private TableColumn<Media, String> colMediaCategory;

    @FXML
    private TableColumn<Media, Float> colMediaCost;

    @FXML
    private TableColumn<Media, Integer> colMediaId;

    @FXML
    private TableColumn<Media, String> colMediaTitle;

    @FXML
    private Label costLabel;

    @FXML
    private ToggleGroup filterCategory;

    @FXML
    private TableView<Media> tblMedia;

    @FXML
    void btnPlaceOrderPressed(ActionEvent event) {
        // Nếu giỏ hàng có đồ thì mới cho đặt hàng
        if (cart.getItemsOrdered().size() > 0) {
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
            alert.setTitle("Order Notification");
            alert.setHeaderText("Order Placed Successfully!");
            alert.setContentText("Your total is " + cart.totalCost() + " $. \nThe cart will be cleared.");
            alert.showAndWait();

            // Xóa sạch giỏ hàng sau khi đặt thành công
            cart.getItemsOrdered().clear();
        } else {
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.WARNING);
            alert.setTitle("Order Notification");
            alert.setHeaderText("Cart is empty!");
            alert.setContentText("Please add some media to your cart before placing an order.");
            alert.showAndWait();
        }
    }
    @FXML
    void btnPlayPressed(ActionEvent event) {
        Media media = tblMedia.getSelectionModel().getSelectedItem();
        if (media != null) {
            try {
                ((Playable) media).play();

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Playing Media");
                alert.setHeaderText("Now Playing:");
                alert.setContentText(media.getTitle());
                alert.showAndWait();

            } catch (Exception e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Illegal Media Length");
                alert.setHeaderText("Error: Media Length is non-positive");
                alert.setContentText(e.getMessage());
                alert.showAndWait();
                e.printStackTrace();
            }
        }
    }
    private Store store; // Bổ sung thêm biến store
    private Cart cart;

    public CartController(Store store, Cart cart) {
        this.store = store;
        this.cart = cart;
    }
    @FXML
    void btnViewStorePressed(ActionEvent event) {

        try {
            // Đường dẫn quay về file Store.fxml
            final String STORE_FXML_FILE_PATH = "/hust/soict/elitech/aims/screen/customer/view/Store.fxml";
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(STORE_FXML_FILE_PATH));

            // Thiết lập controller và truyền lại store, cart cho màn hình Store
            fxmlLoader.setController(new ViewStoreController(store, cart));
            Parent root = fxmlLoader.load();

            // Lấy Sân khấu (Stage) hiện tại và đổi Cảnh (Scene)
            Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Store");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    void btnRemovePressed(ActionEvent event) throws ItemNotFoundException {
        Media media = tblMedia.getSelectionModel().getSelectedItem();
        cart.removeMedia(media);
    }



    @FXML
    public void initialize() {
        colMediaId.setCellValueFactory(new PropertyValueFactory<Media, Integer>("id"));
        colMediaTitle.setCellValueFactory(new PropertyValueFactory<Media, String>("title"));
        colMediaCategory.setCellValueFactory(new PropertyValueFactory<Media, String>("category"));
        colMediaCost.setCellValueFactory(new PropertyValueFactory<Media, Float>("cost"));

//        if(cart.getItemsOrdered() != null ) {
//            tblMedia.setItems(cart.getItemsOrdered());
//        }
        // Bọc danh sách giỏ hàng vào trong một FilteredList
        filteredList = new FilteredList<>(cart.getItemsOrdered(), p -> true);
        tblMedia.setItems(filteredList);

        // Lắng nghe sự kiện mỗi khi người dùng gõ thêm 1 chữ vào thanh tìm kiếm
        tfFilter.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                showFilteredMedia(newValue);
            }
        });
        // Ẩn 2 nút đi lúc mới mở giao diện
        btnPlay.setVisible(false);
        btnRemove.setVisible(false);

        // Lắng nghe sự kiện khi người dùng click chọn dòng khác trong bảng
        tblMedia.getSelectionModel().selectedItemProperty().addListener(
                new ChangeListener<Media>() {
                    @Override
                    public void changed(ObservableValue<? extends Media> observable, Media oldValue, Media newValue) {
                        updateButtonBar(newValue);
                    }
                }
        );
        // 1. Cập nhật tổng tiền ngay khi vừa mở màn hình Cart
        costLabel.setText(cart.totalCost() + " $");

        // 2. Lắng nghe sự thay đổi của giỏ hàng (thêm/xóa) để tự động cập nhật lại chữ
        cart.getItemsOrdered().addListener((javafx.collections.ListChangeListener.Change<? extends Media> c) -> {
            costLabel.setText(cart.totalCost() + " $");
        });
    }
    void showFilteredMedia(String filter) {
        filteredList.setPredicate(media -> {
            // Nếu thanh tìm kiếm trống trơn -> Hiển thị tất cả sản phẩm
            if (filter == null || filter.isEmpty()) {
                return true;
            }

            // Chuyển chữ gõ vào thành chữ thường để dễ so sánh
            String lowerCaseFilter = filter.toLowerCase();

            // Nếu người dùng đang chọn lọc theo ID
            if (radioBtnFilterId.isSelected()) {
                return String.valueOf(media.getId()).contains(lowerCaseFilter);
            }
            // Nếu người dùng đang chọn lọc theo Tiêu đề (Title)
            else if (radioBtnFilterTitle.isSelected()) {
                return media.getTitle().toLowerCase().contains(lowerCaseFilter);
            }

            return false;
        });
    }
    void updateButtonBar(Media media) {
        if (media == null) {
            btnPlay.setVisible(false);
            btnRemove.setVisible(false);
        } else {
            btnRemove.setVisible(true);
            // Kểm tra xem sản phẩm có implement interface Playable không (CD, DVD)
            if (media instanceof Playable) {
                btnPlay.setVisible(true);
            } else {
                btnPlay.setVisible(false);
            }
        }
    }
}

