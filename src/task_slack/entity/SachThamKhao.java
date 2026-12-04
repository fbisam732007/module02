package task_slack.entity;

public class SachThamKhao extends Sach {
    private String chuDe;
    private String tenTacGia;

    public SachThamKhao() {
    }

    public SachThamKhao(String maSach, String tenSach, double giaBan, String chuDe, String tenTacGia) {
        super(maSach, tenSach, giaBan);
        this.chuDe = chuDe;
        this.tenTacGia = tenTacGia;
    }

    public String getChuDe() {
        return chuDe;
    }

    public void setChuDe(String chuDe) {
        this.chuDe = chuDe;
    }

    public String getTenTacGia() {
        return tenTacGia;
    }

    public void setTenTacGia(String tenTacGia) {
        this.tenTacGia = tenTacGia;
    }

    @Override
    public String getThongTinRieng() {
        return "Chủ đề: " + chuDe + " | Tác giả: " + tenTacGia;
    }

    @Override
    public String toCsvLine() {
        return String.join(",", "THAMKHAO", getMaSach(), getTenSach(), dinhDangGia(),
                "", "", chuDe, tenTacGia);
    }
}
