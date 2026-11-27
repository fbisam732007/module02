package test_slack.project1.service;

import test_slack.project1.entity.HangSanXuat;
import test_slack.project1.entity.Oto;
import test_slack.project1.entity.PhuongTien;
import test_slack.project1.entity.XeMay;
import test_slack.project1.entity.XeTai;

import java.util.List;

public interface IPhuongTienService {
    List<HangSanXuat> layDanhSachHang();

    void themXeTai(XeTai xeTai);

    void themOto(Oto oto);

    void themXeMay(XeMay xeMay);

    List<XeTai> layDanhSachXeTai();

    List<Oto> layDanhSachOto();

    List<XeMay> layDanhSachXeMay();

    // Tìm trong cả 3 danh sách, không thấy trả về null
    PhuongTien timTheoBienSo(String bienSo);

    boolean daTonTai(String bienSo);

    boolean xoa(String bienSo);
}
