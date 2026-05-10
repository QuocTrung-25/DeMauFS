package Model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import Controller.DBConnection;

public class SeachDAO {
    
    public List<SinhVien> timKiemSV(String keyword) {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM SINHVIEN WHERE HoTen LIKE ? OR SoCMND = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, keyword);
            
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                SinhVien sv = new SinhVien();
                sv.setSoCMND(rs.getString("SoCMND"));
                sv.setHoTen(rs.getString("HoTen"));
                sv.setEmail(rs.getString("Email"));
                sv.setSoDT(rs.getString("SoDT"));
                sv.setDiaChi(rs.getString("DiaChi"));
                list.add(sv);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    public List<SinhVienDetail> timKiemTN(String soCMND) {
        List<SinhVienDetail> listTN = new ArrayList<>();
        String sql = "SELECT sv.SoCMND, sv.HoTen, tn.MaNganh AS MaNganhTN, tn.MaTruong, " +
                     "cv.MaNganh AS MaNganhCV, cv.TenCongTy, cv.ThoiGianLamViec " +
                     "FROM SINHVIEN sv " +
                     "LEFT JOIN TOT_NGHIEP tn ON sv.SoCMND = tn.SoCMND " +
                     "LEFT JOIN CONG_VIEC cv ON sv.SoCMND = cv.SoCMND " +
                     "WHERE sv.SoCMND = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, soCMND);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                SinhVienDetail detail = new SinhVienDetail();
                detail.setSoCMND(rs.getString("SoCMND"));
                detail.setHoTen(rs.getString("HoTen"));
                detail.setMaNganhTN(rs.getString("MaNganhTN"));
                detail.setMaTruongTN(rs.getString("MaTruong"));
                detail.setMaNganhCV(rs.getString("MaNganhCV"));
                detail.setTenCongTy(rs.getString("TenCongTy"));
                detail.setThoiGianLamViec(rs.getString("ThoiGianLamViec"));
                listTN.add(detail);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return listTN;
    }
    
}