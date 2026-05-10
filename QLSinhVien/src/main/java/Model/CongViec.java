package Model;

import java.time.LocalDate;

public class CongViec {
	private String SoCMND;
	private LocalDate NgayVaoCongTy;
	private String MaNganh;
	private String TenCongTy;
	private String TenCongViec;
	private String DiaChiCongTy;
	private String ThoiGianLamViec;
	public CongViec() {
		
	}
	public CongViec(String soCMND, LocalDate ngayVaoCongTy, String maNganh, String tenCongTy, String tenCongViec,
			String diaChiCongTy, String thoiGianLamViec) {
		super();
		SoCMND = soCMND;
		NgayVaoCongTy = ngayVaoCongTy;
		MaNganh = maNganh;
		TenCongTy = tenCongTy;
		TenCongViec = tenCongViec;
		DiaChiCongTy = diaChiCongTy;
		ThoiGianLamViec = thoiGianLamViec;
	}
	public String getSoCMND() {
		return SoCMND;
	}
	public void setSoCMND(String soCMND) {
		SoCMND = soCMND;
	}
	public LocalDate getNgayVaoCongTy() {
		return NgayVaoCongTy;
	}
	public void setNgayVaoCongTy(LocalDate ngayVaoCongTy) {
		NgayVaoCongTy = ngayVaoCongTy;
	}
	public String getMaNganh() {
		return MaNganh;
	}
	public void setMaNganh(String maNganh) {
		MaNganh = maNganh;
	}
	public String getTenCongTy() {
		return TenCongTy;
	}
	public void setTenCongTy(String tenCongTy) {
		TenCongTy = tenCongTy;
	}
	public String getTenCongViec() {
		return TenCongViec;
	}
	public void setTenCongViec(String tenCongViec) {
		TenCongViec = tenCongViec;
	}
	public String getDiaChiCongTy() {
		return DiaChiCongTy;
	}
	public void setDiaChiCongTy(String diaChiCongTy) {
		DiaChiCongTy = diaChiCongTy;
	}
	public String getThoiGianLamViec() {
		return ThoiGianLamViec;
	}
	public void setThoiGianLamViec(String thoiGianLamViec) {
		ThoiGianLamViec = thoiGianLamViec;
	}
	
}
