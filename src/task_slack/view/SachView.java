package task_slack.view;

import task_slack.entity.Sach;

import java.util.List;
import java.util.Scanner;

public class SachView {
    private final Scanner scanner = new Scanner(System.in);

    public void hienMenuChinh() {
        System.out.println("------ CHƯƠNG TRÌNH QUẢN LÝ SÁCH ------");
        System.out.println("1. Thêm mới sách");
        System.out.println("2. Hiển thị danh sách sách");
        System.out.println("3. Tìm kiếm sách");
        System.out.println("4. Xóa sách");
        System.out.println("5. Thoát");
    }

    public void hienMenuThem() {
        System.out.println("--- Thêm mới sách ---");
        System.out.println("1. Thêm sách giáo khoa");
        System.out.println("2. Thêm sách tham khảo");
    }

    public void hienMenuHienThi() {
        System.out.println("--- Hiển thị sách ---");
        System.out.println("1. Hiển thị sách giáo khoa");
        System.out.println("2. Hiển thị sách tham khảo");
    }

    public void thongBao(String msg) {
        System.out.println(msg);
    }

    public void hienDanhSach(String tieuDe, List<? extends Sach> danhSach) {
        System.out.println("----- " + tieuDe + " -----");
        if (danhSach.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }
        for (Sach sach : danhSach) {
            System.out.println(sach);
        }
    }

    public void hienSach(Sach sach) {
        System.out.println(sach);
    }

    public String nhapString(String msg) {
        System.out.print(msg);
        return scanner.nextLine().trim();
    }

    public int nhapInt(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên hợp lệ.");
            }
        }
    }

    public boolean xacNhan(String msg) {
        while (true) {
            System.out.print(msg + " (Yes/No): ");
            String s = scanner.nextLine().trim();
            if (s.equalsIgnoreCase("yes")) {
                return true;
            }
            if (s.equalsIgnoreCase("no")) {
                return false;
            }
            System.out.println("Vui lòng nhập Yes hoặc No.");
        }
    }

    public void dong() {
        scanner.close();
    }
}