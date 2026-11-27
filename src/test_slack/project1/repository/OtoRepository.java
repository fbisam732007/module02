package test_slack.project1.repository;

import test_slack.project1.entity.Oto;

import java.util.ArrayList;
import java.util.List;

public class OtoRepository implements IPhuongTienRepository<Oto> {
    private final List<Oto> oto = new ArrayList<>();

    @Override
    public List<Oto> findAll() {
        return oto;
    }

    @Override
    public Oto findByBienSo(String bienSo) {
        for (Oto p : oto) {
            if (p.getBienKiemSoat().equalsIgnoreCase(bienSo)) {
                return p;
            }
        }
        return null;
    }

    @Override
    public void save(Oto phuongTien) {
        oto.add(phuongTien);
    }

    @Override
    public boolean deleteByBienSo(String bienSo) {
        Oto p = findByBienSo(bienSo);
        return p != null && oto.remove(p);
    }
}
