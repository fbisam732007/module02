package test_slack.project1.controller;

import test_slack.project1.entity.HangSanXuat;
import test_slack.project1.entity.Oto;
import test_slack.project1.entity.PhuongTien;
import test_slack.project1.entity.XeMay;
import test_slack.project1.entity.XeTai;
import test_slack.project1.service.IPhuongTienService;
import test_slack.project1.view.PhuongTienView;

import java.time.Year;
import java.util.List;

public class PhuongTienController {
    private final IPhuongTienService service;
    private final PhuongTienView view;

    public PhuongTienController(IPhuongTienService service, PhuongTienView view) {
        this.service = service;
        this.view = view;
    }

    public void chay() {
        boolean isActive = true;
        while (isActive) {
            view.hienMenuChinh();
            int chon = view.nhapInt("Chọn chức năng: ");
            switch (chon) {
                case 1:
                    themMoi();
                    break;
                case 2:
                    hienThi();
                    break;
                case 3:
                    xoa();
                    break;
                case 4:
                    isActive = false;
                    break;
                default:
                    view.thongBao("Lựa chọn không hợp lệ, vui lòng chọn 1-4.");
            }
        }
        view.thongBao("--- Kết thúc chương trình ---");
        view.dong();
    }

    private void themMoi() {
        view.hienMenuThem();
        int loai = view.nhapInt("Lựa chọn: ");
        if (loai < 1 || loai > 3) {
            view.thongBao("Loại phương tiện không hợp lệ.");
            return;
        }

        String bienSo = view.nhapString("Biển kiểm soát: ");
        if (bienSo.isEmpty()) {
            view.thongBao("Biển kiểm soát không được để trống.");
            return;
        }
        if (service.daTonTai(bienSo)) {
            view.thongBao("Biển kiểm soát đã tồn tại!");
            return;
        }

        HangSanXuat hang = chonHang();
        int namSX = view.nhapIntTrongKhoang("Năm sản xuất: ", 1900, Year.now().getValue());
        String chuSoHuu = view.nhapString("Chủ sở hữu: ");

        switch (loai) {
            case 1:
                double trongTai = view.nhapDoubleDuong("Trọng tải (tấn): ");
                service.themXeTai(new XeTai(bienSo, hang, namSX, chuSoHuu, trongTai));
                break;
            case 2:
                int soCho = view.nhapIntTrongKhoang("Số chỗ ngồi: ", 2, 60);
                String kieuXe = chonKieuXe();
                service.themOto(new Oto(bienSo, hang, namSX, chuSoHuu, soCho, kieuXe));
                break;
            default:
                int congSuat = view.nhapIntTrongKhoang("Công suất (cc): ", 1, 5000);
                service.themXeMay(new XeMay(bienSo, hang, namSX, chuSoHuu, congSuat));
        }
        view.thongBao("Thêm mới thành công.");
    }

    private HangSanXuat chonHang() {
        List<HangSanXuat> dsHang = service.layDanhSachHang();
        view.hienDanhSachHang(dsHang);
        int idx = view.nhapIntTrongKhoang("Chọn hãng sản xuất: ", 1, dsHang.size());
        return dsHang.get(idx - 1);
    }

    private String chonKieuXe() {
        view.thongBao("Kiểu xe: 1. Du lịch  2. Xe khách");
        int k = view.nhapIntTrongKhoang("Chọn kiểu xe: ", 1, 2);
        return k == 1 ? "Du lịch" : "Xe khách";
    }

    private void hienThi() {
        view.hienMenuHienThi();
        int loai = view.nhapInt("Lựa chọn: ");
        switch (loai) {
            case 1:
                view.hienDanhSach("Danh sách xe tải", service.layDanhSachXeTai());
                break;
            case 2:
                view.hienDanhSach("Danh sách ôtô", service.layDanhSachOto());
                break;
            case 3:
                view.hienDanhSach("Danh sách xe máy", service.layDanhSachXeMay());
                break;
            default:
                view.thongBao("Lựa chọn không hợp lệ.");
        }
    }

    private void xoa() {
        String bienSo = view.nhapString("Nhập biển kiểm soát cần xóa: ");
        PhuongTien p = service.timTheoBienSo(bienSo);
        if (p == null) {
            view.thongBao("Không tìm thấy phương tiện có biển kiểm soát: " + bienSo);
            return;
        }
        view.hienPhuongTien(p);
        if (view.xacNhan("Bạn có chắc chắn muốn xóa phương tiện này không?")) {
            service.xoa(bienSo);
            view.thongBao("Đã xóa thành công");
            view.nhanEnter();
        }
    }
}
