package task_slack.entity;

import java.math.BigDecimal;

public abstract class Sach {
    private String maSach;
    private String tenSach;
    private double giaBan;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, double giaBan) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.giaBan = giaBan;
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public double getGiaBan() {
        return giaBan;
    }

    public void setGiaBan(double giaBan) {
        this.giaBan = giaBan;
    }

    protected String dinhDangGia() {
        return BigDecimal.valueOf(giaBan).stripTrailingZeros().toPlainString();
    }

    public abstract String getThongTinRieng();

    public abstract String toCsvLine();

    @Override
    public String toString() {
        return String.format("Mã sách: %s | Tên sách: %s | Giá bán: %s | %s",
                maSach, tenSach, dinhDangGia(), getThongTinRieng());
    }
}
