package test_slack.project1.service;

import test_slack.project1.entity.HangSanXuat;
import test_slack.project1.entity.Oto;
import test_slack.project1.entity.PhuongTien;
import test_slack.project1.entity.XeMay;
import test_slack.project1.entity.XeTai;
import test_slack.project1.repository.IHangSanXuatRepository;
import test_slack.project1.repository.IPhuongTienRepository;

import java.util.List;

public class PhuongTienService implements IPhuongTienService {
    // Service chỉ phụ thuộc vào interface, không biết dữ liệu lưu bằng ArrayList hay file
    private final IPhuongTienRepository<XeTai> xeTaiRepo;
    private final IPhuongTienRepository<Oto> otoRepo;
    private final IPhuongTienRepository<XeMay> xeMayRepo;
    private final IHangSanXuatRepository hangRepo;

    public PhuongTienService(IPhuongTienRepository<XeTai> xeTaiRepo,
                             IPhuongTienRepository<Oto> otoRepo,
                             IPhuongTienRepository<XeMay> xeMayRepo,
                             IHangSanXuatRepository hangRepo) {
        this.xeTaiRepo = xeTaiRepo;
        this.otoRepo = otoRepo;
        this.xeMayRepo = xeMayRepo;
        this.hangRepo = hangRepo;
    }

    @Override
    public List<HangSanXuat> layDanhSachHang() {
        return hangRepo.findAll();
    }

    @Override
    public void themXeTai(XeTai xeTai) {
        xeTaiRepo.save(xeTai);
    }

    @Override
    public void themOto(Oto oto) {
        otoRepo.save(oto);
    }

    @Override
    public void themXeMay(XeMay xeMay) {
        xeMayRepo.save(xeMay);
    }

    @Override
    public List<XeTai> layDanhSachXeTai() {
        return xeTaiRepo.findAll();
    }

    @Override
    public List<Oto> layDanhSachOto() {
        return otoRepo.findAll();
    }

    @Override
    public List<XeMay> layDanhSachXeMay() {
        return xeMayRepo.findAll();
    }

    @Override
    public PhuongTien timTheoBienSo(String bienSo) {
        PhuongTien p = xeTaiRepo.findByBienSo(bienSo);
        if (p == null) {
            p = otoRepo.findByBienSo(bienSo);
        }
        if (p == null) {
            p = xeMayRepo.findByBienSo(bienSo);
        }
        return p;
    }

    @Override
    public boolean daTonTai(String bienSo) {
        return timTheoBienSo(bienSo) != null;
    }

    @Override
    public boolean xoa(String bienSo) {
        return xeTaiRepo.deleteByBienSo(bienSo)
                || otoRepo.deleteByBienSo(bienSo)
                || xeMayRepo.deleteByBienSo(bienSo);
    }
}
