package test_slack.project1.repository;

import test_slack.project1.entity.XeMay;

import java.util.ArrayList;
import java.util.List;

public class XeMayRepository implements IPhuongTienRepository<XeMay> {
    private final List<XeMay> xeMay = new ArrayList<>();

    @Override
    public List<XeMay> findAll() {
        return xeMay;
    }

    @Override
    public XeMay findByBienSo(String bienSo) {
        for (XeMay p : xeMay) {
            if (p.getBienKiemSoat().equalsIgnoreCase(bienSo)) {
                return p;
            }
        }
        return null;
    }

    @Override
    public void save(XeMay phuongTien) {
        xeMay.add(phuongTien);
    }

    @Override
    public boolean deleteByBienSo(String bienSo) {
        XeMay p = findByBienSo(bienSo);
        return p != null && xeMay.remove(p);
    }
}
