package task_slack.repository;

import task_slack.entity.Sach;
import task_slack.entity.SachGiaoKhoa;
import task_slack.entity.SachThamKhao;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class SachRepository implements ISachRepository {
    private static final String DUONG_DAN_FILE = "sach.csv";
    private static final String DONG_TIEU_DE = "Loai,Ma sach,Ten sach,Gia ban,Mon hoc,Khoi lop,Chu de,Tac gia";
    private static final String LOAI_GIAO_KHOA = "GIAOKHOA";
    private static final String LOAI_THAM_KHAO = "THAMKHAO";
    private static final int SO_COT = 8;

    private final Path file = Paths.get(DUONG_DAN_FILE);

    @Override
    public List<Sach> docTatCa() {
        List<Sach> ketQua = new ArrayList<>();
        if (!Files.exists(file)) {
            return ketQua;
        }
        try {
            for (String dong : Files.readAllLines(file, StandardCharsets.UTF_8)) {
                Sach sach = chuyenDongThanhSach(dong);
                if (sach != null) {
                    ketQua.add(sach);
                }
            }
        } catch (IOException e) {
            System.out.println("Lỗi đọc file " + DUONG_DAN_FILE + ": " + e.getMessage());
        }
        return ketQua;
    }

    @Override
    public void ghiTatCa(List<Sach> danhSach) {
        List<String> cacDong = new ArrayList<>();
        cacDong.add(DONG_TIEU_DE);
        for (Sach sach : danhSach) {
            cacDong.add(sach.toCsvLine());
        }
        try {
            Files.write(file, cacDong, StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.out.println("Lỗi ghi file " + DUONG_DAN_FILE + ": " + e.getMessage());
        }
    }

    private Sach chuyenDongThanhSach(String dong) {
        if (dong.trim().isEmpty() || dong.startsWith("//") || dong.startsWith("Loai")) {
            return null;
        }
        String[] c = dong.split(",", -1);
        if (c.length < SO_COT) {
            return null;
        }
        try {
            String loai = c[0].trim();
            String ma = c[1].trim();
            String ten = c[2].trim();
            double gia = Double.parseDouble(c[3].trim());
            if (LOAI_GIAO_KHOA.equals(loai)) {
                return new SachGiaoKhoa(ma, ten, gia, c[4].trim(), Integer.parseInt(c[5].trim()));
            }
            if (LOAI_THAM_KHAO.equals(loai)) {
                return new SachThamKhao(ma, ten, gia, c[6].trim(), c[7].trim());
            }
        } catch (NumberFormatException e) {
            return null;}
        return null;
    }
}
