package Model;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import Controller.DBConnection;
import Model.Nganh;

public class NganhDAO {

    public static List<Nganh> getAll() {
        List<Nganh> list = new ArrayList<>();

        String sql = "SELECT MaNganh, TenNganh, LoaiNganh FROM NGANH";

        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {
            while (rs.next()) {
                Nganh n = new Nganh();
                n.setMaNganh(rs.getString("MaNganh"));
                n.setTenNganh(rs.getString("TenNganh"));
                n.setLoaiNganh(rs.getString("LoaiNganh"));

                list.add(n);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
