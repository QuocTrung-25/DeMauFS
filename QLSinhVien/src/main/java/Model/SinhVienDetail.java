package Model;



public class SinhVienDetail {
    // Thong tin tu bang SINHVIEN
    private String soCMND;
    private String hoTen;
    
    // Thong tin tu bang TOT_NGHIEP
    private String maNganhTN;
    private String maTruongTN;
    
    // Thong tin tu bang CONG_VIEC
    private String maNganhCV;
    private String tenCongTy;
    private String thoiGianLamViec;

    public SinhVienDetail() {
    }



    public String getSoCMND() {
        return soCMND;
    }

    public void setSoCMND(String soCMND) {
        this.soCMND = soCMND;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getMaNganhTN() {
        return maNganhTN;
    }

    public void setMaNganhTN(String maNganhTN) {
        this.maNganhTN = maNganhTN;
    }

    public String getMaTruongTN() {
        return maTruongTN;
    }

    public void setMaTruongTN(String maTruongTN) {
        this.maTruongTN = maTruongTN;
    }

    public String getMaNganhCV() {
        return maNganhCV;
    }

    public void setMaNganhCV(String maNganhCV) {
        this.maNganhCV = maNganhCV;
    }

    public String getTenCongTy() {
        return tenCongTy;
    }

    public void setTenCongTy(String tenCongTy) {
        this.tenCongTy = tenCongTy;
    }

    public String getThoiGianLamViec() {
        return thoiGianLamViec;
    }

    public void setThoiGianLamViec(String thoiGianLamViec) {
        this.thoiGianLamViec = thoiGianLamViec;
    }
}