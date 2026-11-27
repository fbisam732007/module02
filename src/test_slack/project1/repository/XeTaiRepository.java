package test_slack.project1.repository;

import test_slack.project1.entity.XeTai;

import java.util.ArrayList;
import java.util.List;

public class XeTaiRepository implements IPhuongTienRepository<XeTai> {
    private final List<XeTai> xeTai = new ArrayList<>();

    @Override
    public List<XeTai> findAll() {
        return xeTai;
    }

    @Override
    public XeTai findByBienSo(String bienSo) {
        for (XeTai p : xeTai) {
            if (p.getBienKiemSoat().equalsIgnoreCase(bienSo)) {
                return p;
            }
        }
        return null;
    }

    @Override
    public void save(XeTai phuongTien) {
        xeTai.add(phuongTien);
    }

    @Override
    public boolean deleteByBienSo(String bienSo) {
        XeTai p = findByBienSo(bienSo);
        return p != null && xeTai.remove(p);
    }
}
