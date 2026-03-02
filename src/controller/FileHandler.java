package controller;

/**
 *
 * @author PC
 */
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;

/**
 * Class: FileHandler
 * Nhiệm vụ: Xử lý Đọc và Ghi file .txt
 * Nguyên tắc: Static method để gọi nhanh, không cần new đối tượng.
 */
public class FileHandler {

    // --- 1. GHI FILE (SAVE) ---
    // Input: Tên file (path) và Danh sách dữ liệu (dạng chuỗi)
    public static void saveToFile(String fileName, ArrayList<String> dataList) {
        try {
            File file = new File(fileName);

            // TỰ ĐỘNG TẠO THƯ MỤC 'data' NẾU CHƯA CÓ
            if (file.getParentFile() != null && !file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }

            // false nghĩa là ghi đè (overwrite) toàn bộ file cũ
            FileWriter fw = new FileWriter(file, false); 
            BufferedWriter bw = new BufferedWriter(fw);

            for (String line : dataList) {
                bw.write(line);
                bw.newLine(); // Xuống dòng
            }

            bw.close();
            fw.close();
            
            // Dòng này để debug, bạn có thể xóa sau này nếu muốn console sạch
            System.out.println("-> Da ghi file: " + fileName);

        } catch (Exception e) {
            System.out.println("Loi GHI file: " + e.getMessage());
        }
    }

    // --- 2. ĐỌC FILE (READ) ---
    // Output: Trả về 1 danh sách các dòng chữ (ArrayList<String>)
    public static ArrayList<String> readFromFile(String fileName) {
        ArrayList<String> list = new ArrayList<>();
        
        try {
            File file = new File(fileName);

            // Nếu file chưa có thì trả về list rỗng (tránh lỗi crash app)
            if (!file.exists()) {
                return list;
            }

            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);
            
            String line;
            while ((line = br.readLine()) != null) {
                // Chỉ lấy dòng có chữ, bỏ dòng trống
                if (!line.trim().isEmpty()) {
                    list.add(line);
                }
            }
            
            br.close();
            fr.close();

        } catch (Exception e) {
            System.out.println("Loi DOC file: " + e.getMessage());
        }
        
        return list;
    }
}
