package Controller;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Model.NganhDAO;
import Model.SinhVienDao;
import Model.TruongDAO;
import Model.SinhVien;
import Model.TotNghiep;

@WebServlet("/SinhVienController") 
public class SinhVienController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Hiển thị form
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Model.Truong> truongs = TruongDAO.getAll();
        List<Model.Nganh> nganhs = NganhDAO.getAll();

        request.setAttribute("truongs", truongs);
        request.setAttribute("nganhs", nganhs);

        request.getRequestDispatcher("/TrangNhapTT.jsp")
               .forward(request, response);
    }

    // Lưu dữ liệu
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        // 1. Lấy dữ liệu từ Request
        String soCMND = request.getParameter("soCMND");
        String hoTen = request.getParameter("hoTen");
        String email = request.getParameter("email");
        String soDT = request.getParameter("soDT");
        String diaChi = request.getParameter("diaChi");

        String maTruong = request.getParameter("maTruong");
        String maNganh = request.getParameter("maNganh");
        String heTN = request.getParameter("heTN");
        String ngayTNStr = request.getParameter("ngayTN");
        String loaiTN = request.getParameter("loaiTN");

        // 2. Kiểm tra các trường bắt buộc
        if (soCMND == null || soCMND.trim().isEmpty()
                || maTruong == null || maTruong.trim().isEmpty()
                || maNganh == null || maNganh.trim().isEmpty()) {

            response.getWriter().println("<h3>Lỗi: Thiếu dữ liệu bắt buộc (Số CMND, Trường, Ngành)!</h3>");
            return;
        }

        // 3. Xử lý và kiểm tra ngày tốt nghiệp
        LocalDate ngayTN = null;
        if (ngayTNStr != null && !ngayTNStr.trim().isEmpty()) {
            try {
                ngayTN = LocalDate.parse(ngayTNStr);

                // Kiểm tra ngày không được ở tương lai
                if (ngayTN.isAfter(LocalDate.now())) {
                    response.getWriter().println("<h3>Lỗi: Ngày tốt nghiệp không thể sau ngày hiện tại!</h3>");
                    return;
                }
            } catch (DateTimeParseException e) {
                response.getWriter().println("<h3>Lỗi: Định dạng ngày không hợp lệ!</h3>");
                return;
            }
        }

        // 4. Tạo đối tượng SinhVien
        SinhVien sv = new SinhVien();
        sv.setSoCMND(soCMND);
        sv.setHoTen(hoTen);
        sv.setEmail(email);
        sv.setSoDT(soDT);
        sv.setDiaChi(diaChi);

        // 5. Tạo đối tượng TotNghiep
        TotNghiep tn = new TotNghiep();
        tn.setSoCMND(soCMND);
        tn.setMaTruong(maTruong);
        tn.setMaNganh(maNganh);
        tn.setHeTN(heTN);
        tn.setNgayTN(ngayTN); 
        tn.setLoaiTN(loaiTN);

        // 6. Lưu vào DB thông qua DAO
        boolean result = SinhVienDao.insert(sv, tn);

        // 7. Phản hồi kết quả
        if (result) {
            response.getWriter().println("<h2>Lưu thành công sinh viên: " + hoTen + "</h2>");
            response.getWriter().println("<a href='" + request.getContextPath() + "/TrangNhapTT.html'>Quay lại nhập tiếp</a>");
        } else {
            response.getWriter().println("<h2>Lỗi: Lưu vào cơ sở dữ liệu thất bại!</h2>");
            response.getWriter().println("<a href='javascript:history.back()'>Quay lại thử lại</a>");
        }
    }
}