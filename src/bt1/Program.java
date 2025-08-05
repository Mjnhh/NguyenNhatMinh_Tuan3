/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bt1;

/**
 *
 * @author Admin
 */
import java.io.*;
import java.util.*;

public class Program {
    private static final String FILE_NAME = "sinhvien.txt";
    private static final String FILE_SORTED = "sinhvien_sorted.txt";

    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        List<SinhVien> list = new ArrayList<>();

        // Nhập danh sách sinh viên
        System.out.print("Nhập số lượng sinh viên: ");
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n; i++) {
            System.out.println("Sinh viên #" + (i + 1));
            System.out.print("Mã SV: ");
            String ma = sc.nextLine();
            System.out.print("Họ tên: ");
            String ten = sc.nextLine();
            System.out.print("Điểm TB: ");
            double diem = Double.parseDouble(sc.nextLine());
            list.add(new SinhVien(ma, ten, diem));
        }

        // Bài 1: Ghi vào file
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (SinhVien sv : list) {
                bw.write(sv.toString());
                bw.newLine();
            }
        }

        // Bài 2: Đọc từ file
        System.out.println("\n== Danh sách đọc từ file ==");
        List<SinhVien> listFromFile = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length == 3) {
                    String ma = parts[0];
                    String ten = parts[1];
                    double diem = Double.parseDouble(parts[2]);
                    SinhVien sv = new SinhVien(ma, ten, diem);
                    listFromFile.add(sv);
                    System.out.println(sv.display());
                }
            }
        }

        // Bài 3: Lọc điểm >= 8.0
        System.out.println("\n== Sinh viên có điểm >= 8.0 ==");
        for (SinhVien sv : listFromFile) {
            if (sv.getDiemTB() >= 8.0) {
                System.out.println(sv.display());
            }
        }

        // Bài 4: Sắp xếp giảm dần theo điểm TB
        listFromFile.sort((a, b) -> Double.compare(b.getDiemTB(), a.getDiemTB()));

        // Ghi danh sách đã sắp xếp ra file mới
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_SORTED))) {
            for (SinhVien sv : listFromFile) {
                bw.write(sv.toString());
                bw.newLine();
            }
        }

        System.out.println("\n== Đã ghi danh sách đã sắp xếp vào sinhvien_sorted.txt ==");
    }
}
