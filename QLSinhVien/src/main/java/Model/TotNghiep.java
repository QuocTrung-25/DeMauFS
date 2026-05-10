package Model;

import java.time.LocalDate;

public class TotNghiep {
	private String soCMND;
    private String maTruong;
    private String maNganh;
    private String heTN;
    private LocalDate ngayTN;
    private String loaiTN;
	public TotNghiep(String soCMND, String maTruong, String maNganh, String heTN, LocalDate ngayTN, String loaiTN) {
		super();
		this.soCMND = soCMND;
		this.maTruong = maTruong;
		this.maNganh = maNganh;
		this.heTN = heTN;
		this.ngayTN = ngayTN;
		this.loaiTN = loaiTN;
	}
    public TotNghiep() {
    	
    }
	public String getSoCMND() {
		return soCMND;
	}
	public void setSoCMND(String soCMND) {
		this.soCMND = soCMND;
	}
	public String getMaTruong() {
		return maTruong;
	}
	public void setMaTruong(String maTruong) {
		this.maTruong = maTruong;
	}
	public String getMaNganh() {
		return maNganh;
	}
	public void setMaNganh(String maNganh) {
		this.maNganh = maNganh;
	}
	public String getHeTN() {
		return heTN;
	}
	public void setHeTN(String heTN) {
		this.heTN = heTN;
	}
	public LocalDate getNgayTN() {
		return ngayTN;
	}
	public void setNgayTN(LocalDate ngayTN) {
		this.ngayTN = ngayTN;
	}
	public String getLoaiTN() {
		return loaiTN;
	}
	public void setLoaiTN(String loaiTN) {
		this.loaiTN = loaiTN;
	}
    
}
