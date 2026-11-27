package test_slack.project1.view;

import test_slack.project1.entity.HangSanXuat;
import test_slack.project1.entity.PhuongTien;

import java.util.List;
import java.util.Scanner;

public class PhuongTienView {
    private final Scanner scanner = new Scanner(System.in);

    public void hienMenuChinh() {
        System.out.println("------ QUẢN LÝ PHƯƠNG TIỆN GIAO THÔNG ------");
        System.out.println("1. Thêm mới phương tiện");
        System.out.println("2. Hiển thị phương tiện");
        System.out.println("3. Xóa phương tiện");
        System.out.println("4. Thoát");
    }

    public void hienMenuThem() {
        System.out.println("--- Thêm mới phương tiện ---");
        System.out.println("1. Thêm xe tải");
        System.out.println("2. Thêm ôtô");
        System.out.println("3. Thêm xe máy");
    }

    public void hienMenuHienThi() {
        System.out.println("--- Hiển thị phương tiện ---");
        System.out.println("1. Hiển thị xe tải");
        System.out.println("2. Hiển thị ôtô");
        System.out.println("3. Hiển thị xe máy");
    }

    public void thongBao(String msg) {
        System.out.println(msg);
    }

    public void hienDanhSach(String tieuDe, List<? extends PhuongTien> ds) {
        System.out.println("----- " + tieuDe + " -----");
        if (ds.isEmpty()) {
            System.out.println("Danh sách trống.");
            return;
        }
        for (PhuongTien p : ds) {
            System.out.println(p);
        }
    }

    public void hienPhuongTien(PhuongTien p) {
        System.out.println(p);
    }

    public void hienDanhSachHang(List<HangSanXuat> dsHang) {
        System.out.println("Danh sách hãng sản xuất:");
        for (int i = 0; i < dsHang.size(); i++) {
            System.out.println((i + 1) + ". " + dsHang.get(i));
        }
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

    // Nhập số nguyên trong khoảng [min, max], nhập sai thì nhập lại
    public int nhapIntTrongKhoang(String msg, int min, int max) {
        while (true) {
            int n = nhapInt(msg);
            if (n >= min && n <= max) {
                return n;
            }
            System.out.println("Giá trị phải nằm trong khoảng " + min + " - " + max + ".");
        }
    }

    public double nhapDoubleDuong(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                double d = Double.parseDouble(scanner.nextLine().trim());
                if (d > 0) {
                    return d;
                }
                System.out.println("Giá trị phải lớn hơn 0.");
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số hợp lệ.");
            }
        }
    }

    // Hỏi Yes / No, trả về true nếu Yes
    public boolean xacNhan(String msg) {
        while (true) {
            System.out.print(msg + " (Yes/No): ");
            String s = scanner.nextLine().trim();
            if (s.equalsIgnoreCase("yes") || s.equalsIgnoreCase("y")) {
                return true;
            }
            if (s.equalsIgnoreCase("no") || s.equalsIgnoreCase("n")) {
                return false;
            }
            System.out.println("Vui lòng nhập Yes hoặc No.");
        }
    }

    public void nhanEnter() {
        System.out.print("Nhấn Enter để quay lại menu chính...");
        scanner.nextLine();
    }

    public void dong() {
        scanner.close();
    }
}
