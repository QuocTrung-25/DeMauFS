package Model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import Controller.DBConnection;
import Model.Truong;

public class TruongDAO {

    public static List<Truong> getAll() {
        List<Truong> list = new ArrayList<>();

        String sql = "SELECT MaTruong, TenTruong, DiaChi, SoDT FROM TRUONG";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {
            while (rs.next()) {
                Truong t = new Truong();
                t.setMaTruong(rs.getString("MaTruong"));
                t.setTenTruong(rs.getString("TenTruong"));
                t.setDiaChi(rs.getString("DiaChi"));
                t.setSoDT(rs.getString("SoDT"));

                list.add(t);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}