package hust.soict.hedspi.javafx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.control.RadioButton;

public class PainterController {

    @FXML
    private Pane drawingAreaPane;

    // Khai báo thêm 2 nút Radio từ Scene Builder
    @FXML
    private RadioButton penRadio;

    @FXML
    private RadioButton eraserRadio;

    @FXML
    void clearButtonPressed(ActionEvent event) {
        drawingAreaPane.getChildren().clear();
    }

    @FXML
    void drawingAreaMouseDragged(MouseEvent event) {
        // Mặc định chọn màu đen (bút vẽ)
        Color inkColor = Color.BLACK;

        // Nếu nút Eraser đang được chọn, đổi màu mực thành trắng
        if (eraserRadio.isSelected()) {
            inkColor = Color.WHITE;
        }

        // Tạo hình tròn với màu đã chọn
        Circle newCircle = new Circle(event.getX(), event.getY(), 4, inkColor);
        drawingAreaPane.getChildren().add(newCircle);
    }
}