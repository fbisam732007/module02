package task_slack.controller;

import task_slack.entity.Sach;
import task_slack.entity.SachGiaoKhoa;
import task_slack.entity.SachThamKhao;
import task_slack.exception.NotFoundBookException;
import task_slack.service.ISachService;
import task_slack.view.SachView;

import java.util.List;

public class SachController {
    private static final String REGEX_MA_SGK = "SGK-\\d{3}";
    private static final String REGEX_MA_STK = "STK-\\d{3}";
    private static final String REGEX_TEN_TAC_GIA = "[\\p{L} ]+";

    private final ISachService service;
    private final SachView view;

    public SachController(ISachService service, SachView view) {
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
                    timKiem();
                    break;
                case 4:
                    xoa();
                    break;
                case 5:
                    isActive = false;
                    break;
                default:
                    view.thongBao("Lựa chọn không hợp lệ, vui lòng chọn 1-5.");
            }
        }
        view.thongBao("--- Kết thúc chương trình ---");
        view.dong();
    }

    private void themMoi() {
        view.hienMenuThem();
        int loai = view.nhapInt("Lựa chọn: ");
        switch (loai) {
            case 1:
                themSachGiaoKhoa();
                break;
            case 2:
                themSachThamKhao();
                break;
            default:
                view.thongBao("Loại sách không hợp lệ.");
        }
    }

    private void themSachGiaoKhoa() {
        String ma = nhapMaSach("Mã sách (SGK-XXX): ", REGEX_MA_SGK, "SGK-XXX");
        if (service.daTonTai(ma)) {
            view.thongBao("Mã sách đã tồn tại!");
            return;
        }
        String ten = nhapChuoiKhongRong("Tên sách: ");
        double gia = nhapGiaBan();
        String monHoc = nhapChuoiKhongRong("Môn học: ");
        int khoiLop = nhapKhoiLop();

        service.themSach(new SachGiaoKhoa(ma, ten, gia, monHoc, khoiLop));
        view.thongBao("Thêm mới thành công.");
    }

    private void themSachThamKhao() {
        String ma = nhapMaSach("Mã sách (STK-XXX): ", REGEX_MA_STK, "STK-XXX");
        if (service.daTonTai(ma)) {
            view.thongBao("Mã sách đã tồn tại!");
            return;
        }
        String ten = nhapChuoiKhongRong("Tên sách: ");
        double gia = nhapGiaBan();
        String chuDe = nhapChuoiKhongRong("Chủ đề: ");
        String tacGia = nhapTenTacGia();

        service.themSach(new SachThamKhao(ma, ten, gia, chuDe, tacGia));
        view.thongBao("Thêm mới thành công.");
    }

    private void hienThi() {
        view.hienMenuHienThi();
        int loai = view.nhapInt("Lựa chọn: ");
        switch (loai) {
            case 1:
                view.hienDanhSach("Danh sách sách giáo khoa", service.layDanhSachGiaoKhoa());
                break;
            case 2:
                view.hienDanhSach("Danh sách sách tham khảo", service.layDanhSachThamKhao());
                break;
            default:
                view.thongBao("Lựa chọn không hợp lệ.");
        }
    }

    private void timKiem() {
        String tuKhoa = nhapChuoiKhongRong("Nhập mã sách hoặc tên sách cần tìm: ");
        List<Sach> ketQua = service.timKiem(tuKhoa);
        if (ketQua.isEmpty()) {
            view.thongBao("Không tìm thấy sách phù hợp.");
            return;
        }
        view.hienDanhSach("Kết quả tìm kiếm", ketQua);
    }

    private void xoa() {
        String ma = nhapChuoiKhongRong("Nhập mã sách cần xóa: ");
        try {
            Sach sach = service.timTheoMa(ma);
            view.hienSach(sach);
            if (view.xacNhan("Bạn có chắc chắn muốn xóa sách này không?")) {
                service.xoa(ma);
                view.thongBao("Đã xóa thành công");
            }
        } catch (NotFoundBookException e) {
            view.thongBao(e.getMessage());
        }
    }

    private String nhapChuoiKhongRong(String nhan) {
        while (true) {
            String s = view.nhapString(nhan).trim();
            if (s.isEmpty()) {
                view.thongBao("Không được để trống, vui lòng nhập lại.");
            } else if (s.contains(",")) {
                view.thongBao("Không được chứa dấu phẩy, vui lòng nhập lại.");
            } else {
                return s;
            }
        }
    }
    private String nhapMaSach(String nhan, String regex, String dinhDang) {
        while (true) {
            String ma = nhapChuoiKhongRong(nhan).toUpperCase();
            if (ma.matches(regex)) {
                return ma;
            }
            view.thongBao("Mã sách sai định dạng, phải có dạng " + dinhDang + " (X là chữ số).");
        }
    }

    private double nhapGiaBan() {
        while (true) {
            String s = nhapChuoiKhongRong("Giá bán: ");
            try {
                double gia = Double.parseDouble(s);
                if (gia > 0 && !Double.isInfinite(gia)) {
                    return gia;
                }
                view.thongBao("Giá bán phải là số dương.");
            } catch (NumberFormatException e) {
                view.thongBao("Giá bán phải là số, vui lòng nhập lại.");
            }
        }
    }

    private int nhapKhoiLop() {
        while (true) {
            String s = nhapChuoiKhongRong("Khối lớp (1-12): ");
            try {
                int khoi = Integer.parseInt(s);
                if (khoi >= 1 && khoi <= 12) {
                    return khoi;
                }
                view.thongBao("Khối lớp phải từ 1 đến 12.");
            } catch (NumberFormatException e) {
                view.thongBao("Khối lớp phải là số nguyên, vui lòng nhập lại.");
            }
        }
    }

    private String nhapTenTacGia() {
        while (true) {
            String ten = nhapChuoiKhongRong("Tên tác giả: ");
            if (ten.matches(REGEX_TEN_TAC_GIA)) {
                return ten;}
            view.thongBao("Tên tác giả chỉ chứa chữ cái và khoảng trắng.");
        }
    }}