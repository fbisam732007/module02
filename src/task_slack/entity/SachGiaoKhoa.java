package task_slack.entity;

public class SachGiaoKhoa extends Sach {
    private String monHoc;
    private int khoiLop;

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String maSach, String tenSach, double giaBan, String monHoc, int khoiLop) {
        super(maSach, tenSach, giaBan);
        this.monHoc = monHoc;
        this.khoiLop = khoiLop;
    }

    public String getMonHoc() {
        return monHoc;
    }

    public void setMonHoc(String monHoc) {
        this.monHoc = monHoc;
    }

    public int getKhoiLop() {
        return khoiLop;
    }

    public void setKhoiLop(int khoiLop) {
        this.khoiLop = khoiLop;
    }

    @Override
    public String getThongTinRieng() {return "Môn học: " + monHoc + " | Khối lớp: " + khoiLop;
    }

    @Override
    public String toCsvLine() {
        return String.join(",", "GIAOKHOA", getMaSach(), getTenSach(), dinhDangGia(),
                monHoc, String.valueOf(khoiLop), "", "");}
}
