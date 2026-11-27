package test_slack.project1.repository;

import test_slack.project1.entity.PhuongTien;

import java.util.List;

public interface IPhuongTienRepository<T extends PhuongTien> {
    List<T> findAll();

    T findByBienSo(String bienSo);

    void save(T phuongTien);

    boolean deleteByBienSo(String bienSo);
}
