package task_slack.service;

import task_slack.entity.Sach;
import task_slack.entity.SachGiaoKhoa;
import task_slack.entity.SachThamKhao;
import task_slack.exception.NotFoundBookException;
import task_slack.repository.ISachRepository;

import java.util.ArrayList;
import java.util.List;

public class SachService implements ISachService {
    private static final String THONG_BAO_KHONG_TON_TAI = "Mã sách không tồn tại.";

    private final ISachRepository repository;

    public SachService(ISachRepository repository) {
        this.repository = repository;
    }

    @Override
    public void themSach(Sach sach) {
        List<Sach> danhSach = repository.docTatCa();
        danhSach.add(sach);
        repository.ghiTatCa(danhSach);
    }

    @Override
    public boolean daTonTai(String maSach) {
        for (Sach sach : repository.docTatCa()) {
            if (sach.getMaSach().equalsIgnoreCase(maSach)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public List<Sach> layDanhSachGiaoKhoa() {
        List<Sach> ketQua = new ArrayList<>();
        for (Sach sach : repository.docTatCa()) {
            if (sach instanceof SachGiaoKhoa) {
                ketQua.add(sach);
            }
        }
        return ketQua;
    }

    @Override
    public List<Sach> layDanhSachThamKhao() {
        List<Sach> ketQua = new ArrayList<>();
        for (Sach sach : repository.docTatCa()) {
            if (sach instanceof SachThamKhao) {
                ketQua.add(sach);
            }
        }
        return ketQua;
    }

    @Override
    public List<Sach> timKiem(String tuKhoa) {
        String khoa = tuKhoa.trim().toLowerCase();
        List<Sach> ketQua = new ArrayList<>();
        for (Sach sach : repository.docTatCa()) {
            if (sach.getMaSach().toLowerCase().contains(khoa)
                    || sach.getTenSach().toLowerCase().contains(khoa)) {
                ketQua.add(sach);
            }
        }
        return ketQua;
    }

    @Override
    public Sach timTheoMa(String maSach) throws NotFoundBookException {
        for (Sach sach : repository.docTatCa()) {
            if (sach.getMaSach().equalsIgnoreCase(maSach)) {
                return sach;
            }
        }
        throw new NotFoundBookException(THONG_BAO_KHONG_TON_TAI);
    }

    @Override
    public void xoa(String maSach) throws NotFoundBookException {
        List<Sach> danhSach = repository.docTatCa();
        boolean daXoa = danhSach.removeIf(sach -> sach.getMaSach().equalsIgnoreCase(maSach));
        if (!daXoa) {
            throw new NotFoundBookException(THONG_BAO_KHONG_TON_TAI);
        }
        repository.ghiTatCa(danhSach);
    }
}