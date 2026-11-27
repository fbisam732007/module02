package test_slack.project1;

import test_slack.project1.controller.PhuongTienController;
import test_slack.project1.entity.HangSanXuat;
import test_slack.project1.entity.Oto;
import test_slack.project1.entity.XeMay;
import test_slack.project1.entity.XeTai;
import test_slack.project1.repository.HangSanXuatRepository;
import test_slack.project1.repository.IHangSanXuatRepository;
import test_slack.project1.repository.IPhuongTienRepository;
import test_slack.project1.repository.OtoRepository;
import test_slack.project1.repository.XeMayRepository;
import test_slack.project1.repository.XeTaiRepository;
import test_slack.project1.service.IPhuongTienService;
import test_slack.project1.service.PhuongTienService;
import test_slack.project1.view.PhuongTienView;

public class Main {
    public static void main(String[] args) {
        IHangSanXuatRepository hangRepo = new HangSanXuatRepository();
        IPhuongTienRepository<XeTai> xeTaiRepo = new XeTaiRepository();
        IPhuongTienRepository<Oto> otoRepo = new OtoRepository();
        IPhuongTienRepository<XeMay> xeMayRepo = new XeMayRepository();

        IPhuongTienService service = new PhuongTienService(xeTaiRepo, otoRepo, xeMayRepo, hangRepo);
        khoiTaoDuLieuMau(service, hangRepo);

        PhuongTienView view = new PhuongTienView();
        PhuongTienController controller = new PhuongTienController(service, view);
        controller.chay();
    }

    // Dữ liệu mẫu để test nhanh chức năng hiển thị / xóa
    private static void khoiTaoDuLieuMau(IPhuongTienService service, IHangSanXuatRepository hangRepo) {
        HangSanXuat hyundai = hangRepo.findByMa("HSX-002");
        HangSanXuat toyota = hangRepo.findByMa("HSX-001");
        HangSanXuat honda = hangRepo.findByMa("HSX-003");

        service.themXeTai(new XeTai("43C-12345", hyundai, 2019, "Võ A Sâm", 3.5));
        service.themOto(new Oto("43A-67890", toyota, 2021, "Nguyễn Văn B", 5, "Du lịch"));
        service.themXeMay(new XeMay("43B1-11111", honda, 2022, "Trần Thị C", 125));
    }
}
