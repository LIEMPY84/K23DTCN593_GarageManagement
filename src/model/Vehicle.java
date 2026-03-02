package model;

/**
 *
 * @author PC
 */

// Implement Comparable để hỗ trợ sắp xếp danh sách xe sau này
public class Vehicle implements Comparable<Vehicle> {
    private String licensePlate; // Biển số (Khóa chính)
    private String ownerName;    // Tên chủ xe
    private String phone;        // Số điện thoại
    private String brand;        // Hãng xe (Honda, Toyota...)
    private int year;            // Năm sản xuất

    public Vehicle() {
    }

    public Vehicle(String licensePlate, String ownerName, String phone, String brand, int year) {
        this.licensePlate = licensePlate;
        this.ownerName = ownerName;
        this.phone = phone;
        this.brand = brand;
        this.year = year;
    }

    // Getter và Setter
    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    // Hiển thị thông tin tóm tắt
    @Override
    public String toString() {
        return licensePlate + " - " + ownerName;
    }

    // Định dạng ghi file: BienSo;TenChu;SDT;Hang;Nam
    public String toFileString() {
        return licensePlate + ";" + ownerName + ";" + phone + ";" + brand + ";" + year;
    }

    // Logic sắp xếp: So sánh theo Biển số xe (Alphabet)
    @Override
    public int compareTo(Vehicle other) {
        return this.licensePlate.compareToIgnoreCase(other.licensePlate);
    }
}
