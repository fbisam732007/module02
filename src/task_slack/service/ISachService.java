package task_slack.service;

import task_slack.entity.Sach;
import task_slack.exception.NotFoundBookException;

import java.util.List;

public interface ISachService {
    void themSach(Sach sach);

    boolean daTonTai(String maSach);

    List<Sach> layDanhSachGiaoKhoa();

    List<Sach> layDanhSachThamKhao();

    List<Sach> timKiem(String tuKhoa);

    Sach timTheoMa(String maSach) throws NotFoundBookException;

    void xoa(String maSach) throws NotFoundBookException;
}
