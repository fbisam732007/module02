package test_slack.project1.repository;

import test_slack.project1.entity.HangSanXuat;

import java.util.List;

public interface IHangSanXuatRepository {
    List<HangSanXuat> findAll();

    HangSanXuat findByMa(String maHang);
}
