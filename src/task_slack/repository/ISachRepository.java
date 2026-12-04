package task_slack.repository;

import task_slack.entity.Sach;

import java.util.List;
public interface ISachRepository {
    List<Sach> docTatCa();

    void ghiTatCa(List<Sach> danhSach);
}
