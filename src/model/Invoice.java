package model;

/**
 *
 * @author PC
 */

import java.util.ArrayList;
import java.util.Date;

public class Invoice {
    private String invoiceId;       // Mã hóa đơn
    private Vehicle vehicle;        // Xe được sửa
    private ArrayList<Service> services; // Danh sách các dịch vụ đã làm
    private Date date;              // Ngày thanh toán
    private double totalAmount;     // Tổng tiền

    public Invoice() {
        this.services = new ArrayList<>(); // Khởi tạo list để tránh lỗi NullPointerException
    }

    public Invoice(String invoiceId, Vehicle vehicle, Date date) {
        this.invoiceId = invoiceId;
        this.vehicle = vehicle;
        this.date = date;
        this.services = new ArrayList<>();
        this.totalAmount = 0;
    }

    // Thêm một dịch vụ vào hóa đơn và cộng tiền ngay lập tức
    public void addService(Service s) {
        this.services.add(s);
        this.totalAmount += s.getPrice();
    }

    // Getter Setter cơ bản
    public String getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public ArrayList<Service> getServices() {
        return services;
    }

    public void setServices(ArrayList<Service> services) {
        this.services = services;
        // Tính lại tổng tiền khi set danh sách mới
        this.totalAmount = 0;
        for (Service s : services) {
            this.totalAmount += s.getPrice();
        }
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    // Ghi file đơn giản: ID;BienSo;TongTien;Ngay
    // (Ta lưu đơn giản để thống kê doanh thu, chi tiết dịch vụ có thể mở rộng sau)
    public String toFileString() {
        // Chuyển ngày tháng thành chuỗi đơn giản (để demo ta dùng toString của Date)
        // Thực tế nên dùng SimpleDateFormat, nhưng để code ngắn gọn ta dùng tạm cái này.
        return invoiceId + ";" + vehicle.getLicensePlate() + ";" + totalAmount + ";" + date.getTime();
    }
}
