package hust.soict.elitech.aims.media;

import java.util.Comparator;

public abstract class Media {
    private int id;
    private String title;
    private String category;
    private float cost;

    // b17
    public static final Comparator<Media> COMPARE_BY_TITLE_COST = new MediaComparatorByTitleCost();
    public static final Comparator<Media> COMPARE_BY_COST_TITLE = new MediaComparatorByCostTitle();
   
    public Media() {
    }
    
    public Media(String title) { this.title = title; }

    // Constructor đầy đủ
    public Media(String title, String category, float cost) {
        this.title = title;
        this.category = category;
        this.cost = cost;
    }

    // Các Getter và Setter chung cho tất cả Media
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public float getCost() { return cost; }
    public void setCost(float cost) { this.cost = cost; }
    
    @Override
    public String toString() {
        return "Media: " + title;
    }

    // Ghi đè hàm equals để so sánh 2 object
    @Override
    public boolean equals(Object obj) {
        // Kiểm tra xem có trỏ cùng vào 1 vùng nhớ không
        if (obj == this) {
            return true;
        }
        // Kiểm tra xem object truyền vào có phải là Media không (Tránh ClassCastException)
        if (!(obj instanceof Media)) {
            return false;
        }

        try {
            // Ép kiểu an toàn
            Media media = (Media) obj;
            // So sánh tiêu đề và giá tiền (Bắt NullPointerException nếu title bị null)
            return this.title.equals(media.getTitle()) && this.cost == media.getCost();
        } catch (NullPointerException e) {
            return false;
        }
    }

    // Cập nhật luôn hàm compareTo (so sánh để sắp xếp)
    public int compareTo(Media other) {
        try {
            // Đầu tiên so sánh theo Tiêu đề (Alphabet)
            int titleDiff = this.getTitle().compareTo(other.getTitle());
            if (titleDiff != 0) {
                return titleDiff;
            } else {
                // Nếu tiêu đề giống hệt nhau thì so sánh theo Giá tiền
                return Float.compare(this.getCost(), other.getCost());
            }
        } catch (NullPointerException e) {
            return -1; // Xử lý an toàn nếu có biến bị null
        }
    }

}

