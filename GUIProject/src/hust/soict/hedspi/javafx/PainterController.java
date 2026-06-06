package hust.soict.hedspi.javafx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class PainterController {

    @FXML
    private Pane drawingAreaPane;

    @FXML
    void clearButtonPressed(ActionEvent event) {
        // Xóa tất cả các đối tượng (hình tròn) có trên bản vẽ
        drawingAreaPane.getChildren().clear();
    }

    @FXML
    void drawingAreaMouseDragged(MouseEvent event) {
        // Tạo một hình tròn nhỏ màu đen tại tọa độ (x, y) của con chuột
        Circle newCircle = new Circle(event.getX(), event.getY(), 4, Color.BLACK);

        // Thêm hình tròn vừa tạo vào danh sách hiển thị của vùng vẽ
        drawingAreaPane.getChildren().add(newCircle);
    }

}