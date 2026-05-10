package Model;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import Controller.DBConnection;
import Model.CongViec;

public class CongViecDAO {

 // Thêm công việc
 public static boolean insert(CongViec cv) {
     String sql = "INSERT INTO CONG_VIEC "
                + "(SoCMND, NgayVaoCongTy, MaNganh, "
                + "TenCongViec, TenCongTy, DiaChiCongTy, ThoiGianLamViec) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

     try (
         Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)
     ) {
         ps.setString(1, cv.getSoCMND());

		if (cv.getNgayVaoCongTy() != null) {
		    ps.setDate(2, java.sql.Date.valueOf(cv.getNgayVaoCongTy()));
		} else {
		    ps.setNull(2, java.sql.Types.DATE);
		}
         ps.setString(3, cv.getMaNganh());
         ps.setString(4, cv.getTenCongViec());
         ps.setString(5, cv.getTenCongTy());
         ps.setString(6, cv.getDiaChiCongTy());

         // Thời gian làm việc có thể null
         if (cv.getThoiGianLamViec() != null) {
             ps.setString(7, cv.getThoiGianLamViec());
         } else {
             ps.setNull(7, java.sql.Types.VARCHAR);
         }

         return ps.executeUpdate() > 0;

     } catch (Exception e) {
         e.printStackTrace();
         return false;
     }
 }

 // Lấy danh sách tất cả công việc
 public static List<CongViec> getAll() {
     List<CongViec> list = new ArrayList<>();

     String sql = "SELECT SoCMND, NgayVaoCongTy, MaNganh, "
                + "TenCongViec, TenCongTy, DiaChiCongTy, ThoiGianLamViec "
                + "FROM CONG_VIEC";

     try (
         Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()
     ) {
         while (rs.next()) {
             CongViec cv = new CongViec();

             cv.setSoCMND(rs.getString("SoCMND"));

			if (cv.getNgayVaoCongTy() != null) {
			    ps.setDate(2, java.sql.Date.valueOf(cv.getNgayVaoCongTy()));
			} else {
			    ps.setNull(2, java.sql.Types.DATE);
			}
             cv.setMaNganh(rs.getString("MaNganh"));
             cv.setTenCongViec(rs.getString("TenCongViec"));
             cv.setTenCongTy(rs.getString("TenCongTy"));
             cv.setDiaChiCongTy(rs.getString("DiaChiCongTy"));
             cv.setThoiGianLamViec(rs.getString("ThoiGianLamViec"));

             list.add(cv);
         }
     } catch (Exception e) {
         e.printStackTrace();
     }

     return list;
 }

 // Tìm danh sách công việc theo số CMND
 public static List<CongViec> getBySoCMND(String soCMND) {
     List<CongViec> list = new ArrayList<>();

     String sql = "SELECT SoCMND, NgayVaoCongTy, MaNganh, "
                + "TenCongViec, TenCongTy, DiaChiCongTy, ThoiGianLamViec "
                + "FROM CONG_VIEC "
                + "WHERE SoCMND = ?";

     try (
         Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)
     ) {
         ps.setString(1, soCMND);

         try (ResultSet rs = ps.executeQuery()) {
             while (rs.next()) {
                 CongViec cv = new CongViec();

                 cv.setSoCMND(rs.getString("SoCMND"));

				if (cv.getNgayVaoCongTy() != null) {
				    ps.setDate(2, java.sql.Date.valueOf(cv.getNgayVaoCongTy()));
				} else {
				    ps.setNull(2, java.sql.Types.DATE);
				}
                 cv.setMaNganh(rs.getString("MaNganh"));
                 cv.setTenCongViec(rs.getString("TenCongViec"));
                 cv.setTenCongTy(rs.getString("TenCongTy"));
                 cv.setDiaChiCongTy(rs.getString("DiaChiCongTy"));
                 cv.setThoiGianLamViec(rs.getString("ThoiGianLamViec"));

                 list.add(cv);
             }
         }

     } catch (Exception e) {
         e.printStackTrace();
     }

     return list;
 }
}