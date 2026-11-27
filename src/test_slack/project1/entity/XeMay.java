package test_slack.project1.entity;

public class XeMay extends PhuongTien {
    private int congSuat;

    public XeMay() {
    }

    public XeMay(String bienKiemSoat, HangSanXuat hangSanXuat, int namSanXuat, String chuSoHuu, int congSuat) {
        super(bienKiemSoat, hangSanXuat, namSanXuat, chuSoHuu);
        this.congSuat = congSuat;
    }

    public int getCongSuat() {
        return congSuat;
    }

    public void setCongSuat(int congSuat) {
        this.congSuat = congSuat;
    }

    @Override
    public String getThongTinRieng() {
        return "Công suất: " + congSuat + " cc";
    }
}
