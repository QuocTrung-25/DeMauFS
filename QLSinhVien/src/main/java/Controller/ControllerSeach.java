package Controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Model.SinhVien;
import Model.SinhVienDetail;
import Model.SeachDAO;

@WebServlet("/SeachSV")
public class ControllerSeach extends HttpServlet {
    
    private SeachDAO svDao = new SeachDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Lay tham so tu Client
        String keyword = request.getParameter("keyword");
        
        // 2. Goi Model xu ly
        List<SinhVien> list = svDao.timKiemSV(keyword);
        
        // 3. Gui du lieu sang View
        request.setAttribute("ketQua", list);
        
        // Luu y: Phai chuyen den file .jsp moi hien thi duoc EL ${...}
        request.getRequestDispatcher("SeachSV.jsp").forward(request, response);
    }
}