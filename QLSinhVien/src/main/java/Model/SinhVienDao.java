package Model;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

import Controller.DBConnection;

public class SinhVienDao {

    public static boolean insert(SinhVien sv, TotNghiep tn) {
        // Khai báo đúng kiểu java.sql.Connection để tránh phải ép kiểu nhiều lần
        Connection conn = null;
        PreparedStatement psSinhVien = null;
        PreparedStatement psTotNghiep = null;

        String sqlSinhVien =
            "INSERT INTO SINHVIEN(SoCMND, HoTen, Email, SoDT, DiaChi) " +
            "VALUES (?, ?, ?, ?, ?)";

        String sqlTotNghiep =
            "INSERT INTO TOT_NGHIEP(SoCMND, MaTruong, MaNganh, HeTN, NgayTN, LoaiTN) " +
            "VALUES (?, ?, ?, ?, ?, ?)";

        try {
            conn = DBConnection.getConnection();
            if (conn == null) return false;

            // Bật chế độ Transaction
            conn.setAutoCommit(false); 

            // 1. Insert bảng SINHVIEN
            psSinhVien = conn.prepareStatement(sqlSinhVien);
            psSinhVien.setString(1, sv.getSoCMND());
            psSinhVien.setString(2, sv.getHoTen());
            psSinhVien.setString(3, sv.getEmail());
            psSinhVien.setString(4, sv.getSoDT());
            psSinhVien.setString(5, sv.getDiaChi());
            psSinhVien.executeUpdate();

            // 2. Insert bảng TOT_NGHIEP
            psTotNghiep = conn.prepareStatement(sqlTotNghiep);
            psTotNghiep.setString(1, tn.getSoCMND());
            psTotNghiep.setString(2, tn.getMaTruong());
            psTotNghiep.setString(3, tn.getMaNganh());
            psTotNghiep.setString(4, tn.getHeTN());

            // Xử lý Ngày tốt nghiệp (Chuyển đổi từ LocalDate sang java.sql.Date)
            if (tn.getNgayTN() != null) {
                // Sử dụng Date.valueOf để chuyển đổi an toàn từ LocalDate sang java.sql.Date
                psTotNghiep.setDate(5, Date.valueOf(tn.getNgayTN()));
            } else {
                psTotNghiep.setNull(5, java.sql.Types.DATE);
            }

            psTotNghiep.setString(6, tn.getLoaiTN());
            psTotNghiep.executeUpdate();

            // Xác nhận hoàn tất transaction
            conn.commit();
            return true;

        } catch (Exception e) {
            // Nếu có lỗi, thực hiện Rollback để bảo toàn dữ liệu
            try {
                if (conn != null) conn.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
            return false;

        } finally {
            // Đóng resource để tránh leak bộ nhớ
            try {
                if (psTotNghiep != null) psTotNghiep.close();
                if (psSinhVien != null) psSinhVien.close();
                if (conn != null) {
                    conn.setAutoCommit(true); // Trả lại trạng thái mặc định
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}