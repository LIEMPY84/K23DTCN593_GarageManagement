package model;

/**
 *
 * @author PC
 */
public class Service {
    // Thuộc tính (Encapsulation - Đóng gói)
    private String id;      // Mã dịch vụ (VD: SV01)
    private String name;    // Tên dịch vụ (VD: Thay nhớt)
    private double price;   // Giá tiền

    // Constructor không tham số
    public Service() {
    }

    // Constructor đầy đủ tham số
    public Service(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Getter và Setter
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Phương thức toString: Để hiển thị đẹp trên ComboBox sau này
    @Override
    public String toString() {
        return name + " (" + String.format("%,.0f", price) + " VND)";
    }

    // Phương thức hỗ trợ ghi file: Chuyển đối tượng thành chuỗi CSV
    // Định dạng: ID;Name;Price
    public String toFileString() {
        return id + ";" + name + ";" + price;
    }
}
