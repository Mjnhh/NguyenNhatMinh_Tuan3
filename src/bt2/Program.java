/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bt2;

/**
 *
 * @author Admin
 */
import java.io.*;
import java.util.*;

public class Program {
    private static final String FILE_NAME = "nhanvien.dat";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<NhanVien> list = new ArrayList<>();

        // Nhập danh sách nhân viên
        System.out.print("Nhập số lượng nhân viên: ");
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n; i++) {
            System.out.println("Nhân viên #" + (i + 1));
            System.out.print("Mã: ");
            String ma = sc.nextLine();
            System.out.print("Họ tên: ");
            String ten = sc.nextLine();
            System.out.print("Tuổi: ");
            int tuoi = Integer.parseInt(sc.nextLine());
            list.add(new NhanVien(ma, ten, tuoi));
        }

        // Bài 5: Ghi vào file nhị phân
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(list);
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Bài 6: Đọc từ file nhị phân
        System.out.println("\n== Danh sách nhân viên đọc từ file ==");
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            List<NhanVien> listRead = (List<NhanVien>) ois.readObject();
            for (NhanVien nv : listRead) {
                System.out.println(nv);
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
