package hust.soict.elitech.aims.screen.customer.controller;

import hust.soict.elitech.aims.cart.Cart;
import hust.soict.elitech.aims.exception.DuplicateItemException;
import hust.soict.elitech.aims.media.Media;
import hust.soict.elitech.aims.media.Playable;
import hust.soict.elitech.aims.exception.LimitExceededException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;


public class ItemController {

    @FXML
    private Button btnAddToCart;

    @FXML
    private Button btnPlay;

    @FXML
    private Label lblCost;

    @FXML
    private Label lblTitle;

    @FXML
    void btnAddToCartClicked(ActionEvent event) throws LimitExceededException, DuplicateItemException {
        if (cart != null) {
            cart.addMedia(media);
            // In ra console cho vui nhà vui cửa, dễ biết là đã thêm thành công
            System.out.println("Đã thêm " + media.getTitle() + " vào giỏ hàng!");
        }
    }

    @FXML
    void btnPlayClicked(ActionEvent event) {
        try {
            // Ép kiểu sang Playable và gọi hàm play() thực sự để test xem có lỗi không
            ((Playable) media).play();

            // Nếu không có lỗi, hiện hộp thoại báo đang phát
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Playing Media");
            alert.setHeaderText("Now Playing:");
            alert.setContentText(media.getTitle());
            alert.showAndWait();

        } catch (Exception e) {
            // Nếu tóm được lỗi (thời lượng <= 0), lập tức hiện hộp thoại cảnh báo lỗi
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Illegal Media Length");
            alert.setHeaderText("Error: Media Length is non-positive");
            alert.setContentText(e.getMessage()); // Lấy câu chữ báo lỗi từ PlayerException
            alert.showAndWait();
            e.printStackTrace(); // In chi tiết lỗi ra console
        }
    }
    
    private Media media;
    private Cart cart; // 1. Khai báo thêm cái giỏ hàng ở đây
    // Thêm tham số Cart cart vào trong ngoặc tròn
    public void setData(Media media, Cart cart) {
        this.media = media;
        this.cart = cart; // Bây giờ nó mới lưu lại đúng cái giỏ hàng được truyền sang
        lblTitle.setText(media.getTitle());
        lblCost.setText(media.getCost() + " $");

        if (media instanceof Playable) {
            btnPlay.setVisible(true);
        } else {
            btnPlay.setVisible(false);
            HBox.setMargin(btnAddToCart, new Insets(0, 0, 0, 60));
        }
    }
}
