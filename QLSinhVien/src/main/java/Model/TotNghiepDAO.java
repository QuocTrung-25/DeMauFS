package Model;

import java.sql.Connection;
import java.sql.Date; // Thêm import này
import java.sql.PreparedStatement;
import java.sql.SQLException;

import Controller.DBConnection;

public class TotNghiepDAO {

    public static boolean insert(TotNghiep tn) {
        String sql = "INSERT INTO TOT_NGHIEP "
                   + "(SoCMND, MaTruong, MaNganh, HeTN, NgayTN, LoaiTN) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        // Sử dụng try-with-resources để tự động đóng connection
        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            if (conn == null) return false;

            // Gán dữ liệu
            ps.setString(1, tn.getSoCMND());
            ps.setString(2, tn.getMaTruong());
            ps.setString(3, tn.getMaNganh());
            ps.setString(4, tn.getHeTN());

            // Xử lý Ngày tốt nghiệp: Chuyển từ LocalDate sang java.sql.Date
            if (tn.getNgayTN() != null) {
                // Sửa lỗi ép kiểu ở đây bằng cách dùng Date.valueOf()
                ps.setDate(5, Date.valueOf(tn.getNgayTN()));
            } else {
                ps.setNull(5, java.sql.Types.DATE);
            }

            ps.setString(6, tn.getLoaiTN());

            // Thực thi
            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}