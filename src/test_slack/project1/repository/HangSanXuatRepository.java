package test_slack.project1.repository;

import test_slack.project1.entity.HangSanXuat;

import java.util.ArrayList;
import java.util.List;

public class HangSanXuatRepository implements IHangSanXuatRepository {
    private final List<HangSanXuat> hangSanXuat = new ArrayList<>();

    public HangSanXuatRepository() {
        hangSanXuat.add(new HangSanXuat("HSX-001", "Toyota", "Nhật Bản"));
        hangSanXuat.add(new HangSanXuat("HSX-002", "Hyundai", "Hàn Quốc"));
        hangSanXuat.add(new HangSanXuat("HSX-003", "Honda", "Nhật Bản"));
        hangSanXuat.add(new HangSanXuat("HSX-004", "Ford", "Mỹ"));
        hangSanXuat.add(new HangSanXuat("HSX-005", "Yamaha", "Nhật Bản"));
    }

    @Override
    public List<HangSanXuat> findAll() {
        return hangSanXuat;
    }

    @Override
    public HangSanXuat findByMa(String maHang) {
        for (HangSanXuat h : hangSanXuat) {
            if (h.getMaHang().equalsIgnoreCase(maHang)) {
                return h;
            }
        }
        return null;
    }
}
