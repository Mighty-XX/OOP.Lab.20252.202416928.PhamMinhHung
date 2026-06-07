package LAB04.GUIProject.hust.soict.hedspi.swing;

import java.awt.*;
import java.awt.event.*;

public class AWTAccumulator extends Frame {
    private TextField tfInput;
    private TextField tfOutput;
    private int sum = 0; // Accumulated sum, khởi tạo bằng 0

    // Constructor để thiết lập các thành phần GUI và trình xử lý sự kiện
    public AWTAccumulator() {
        setLayout(new GridLayout(2, 2)); // Thiết lập layout dạng lưới 2 hàng, 2 cột

        add(new Label("Enter an Integer: ")); // Thêm Label hướng dẫn

        tfInput = new TextField(10); // Tạo ô nhập liệu
        add(tfInput);                // Thêm ô nhập vào Frame
        tfInput.addActionListener(new TFInputListener()); // Đăng ký sự kiện khi nhấn Enter

        add(new Label("The Accumulated Sum is: ")); // Thêm Label kết quả

        tfOutput = new TextField(10); // Tạo ô hiển thị kết quả
        tfOutput.setEditable(false);  // Thiết lập chỉ đọc (không cho sửa)
        add(tfOutput);                // Thêm vào Frame

        setTitle("AWT Accumulator"); // Đặt tiêu đề cửa sổ
        setSize(350, 120);           // Đặt kích thước cửa sổ
        setVisible(true);            // Hiển thị cửa sổ
    }

    public static void main(String[] args) {
        new AWTAccumulator(); // Chạy ứng dụng
    }

    // Lớp nội bộ (Inner class) để xử lý sự kiện khi người dùng nhấn Enter
    private class TFInputListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent evt) {
            // Lấy số từ ô nhập liệu và cộng dồn vào biến sum
            int numberIn = Integer.parseInt(tfInput.getText());
            sum += numberIn;
            
            tfInput.setText("");            // Xóa trống ô nhập liệu để nhập số tiếp theo
            tfOutput.setText(sum + "");     // Hiển thị tổng mới lên ô kết quả
        }
    }
}
