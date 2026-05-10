<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Nhập Thông Tin Sinh Viên</title>
    <style>
        /* Tổng thể trang */
        body { 
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; 
            background-color: #f4f7f9; 
            display: flex; 
            justify-content: center; 
            padding: 40px;
        }

        /* Khung chứa Form */
        .form-container {
            background-color: #ffffff;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.1);
            width: 100%;
            max-width: 450px;
        }

        h2 { 
            color: #333; 
            text-align: center; 
            margin-bottom: 25px;
            text-transform: uppercase;
            font-size: 1.5rem;
        }

        /* Các dòng nhập liệu */
        .form-group {
            margin-bottom: 15px;
        }

        input[type="text"], 
        input[type="email"], 
        input[type="date"], 
        select { 
            width: 100%; 
            padding: 12px; 
            border: 1px solid #ccc; 
            border-radius: 5px; 
            box-sizing: border-box; /* Đảm bảo padding không làm tràn chiều rộng */
            font-size: 14px;
            outline: none;
            transition: border-color 0.3s;
        }

        /* Hiệu ứng khi nhấn vào ô nhập */
        input:focus, select:focus {
            border-color: #007bff;
        }

        /* Tùy chỉnh select */
        select {
            background-color: #fff;
            cursor: pointer;
        }

        /* Nút Lưu */
        button { 
            width: 100%;
            padding: 12px; 
            background-color: #007bff; 
            color: white; 
            border: none; 
            border-radius: 5px; 
            font-size: 16px; 
            font-weight: bold;
            cursor: pointer; 
            margin-top: 10px;
            transition: background-color 0.3s;
        }

        button:hover { 
            background-color: #0056b3; 
        }

        /* Placeholder màu nhạt hơn */
        ::placeholder {
            color: #aaa;
        }
    </style>
</head>
<body>

<div class="form-container">
    <h2>Nhập thông tin sinh viên</h2>

    <form action="SinhVienController" method="post">
        
        <div class="form-group">
            <input type="text" name="soCMND" placeholder="Số CMND (Bắt buộc)" required>
        </div>

        <div class="form-group">
            <input type="text" name="hoTen" placeholder="Họ và tên">
        </div>

        <div class="form-group">
            <input type="email" name="email" placeholder="Địa chỉ Email">
        </div>

        <div class="form-group">
            <input type="text" name="soDT" placeholder="Số điện thoại">
        </div>

        <div class="form-group">
            <input type="text" name="diaChi" placeholder="Địa chỉ liên hệ">
        </div>

		        <!-- Phần chọn Trường -->
		<div class="form-group">
		    <select name="maTruong" required>
		        <option value="">-- Chọn trường tốt nghiệp --</option>
		        <option value="DHQN">Đại học Quy Nhơn</option>
		        <option value="BKDN">Đại học Bách Khoa Đà Nẵng</option>
		        <option value="DHH">Đại học Huế</option>
		        <option value="DHNL">Đại học Nông Lâm TP.HCM</option>
		        <option value="KHTN">Đại học Khoa học Tự nhiên</option>
		    </select>
		</div>
		
		<!-- Phần chọn Ngành -->
		<div class="form-group">
		    <select name="maNganh" required>
		        <option value="">-- Chọn ngành học --</option>
		        <option value="CNTT">Công nghệ thông tin</option>
		        <option value="KTOAN">Kế toán</option>
		        <option value="NNANH">Ngôn ngữ Anh</option>
		        <option value="DTVT">Điện tử viễn thông</option>
		        <option value="QTRK">Quản trị kinh doanh</option>
		    </select>
		</div>

        <div class="form-group">
            <input type="text" name="heTN" placeholder="Hệ đào tạo (VD: Chính quy)">
        </div>

        <div class="form-group">
            <input type="date" name="ngayTN" title="Ngày tốt nghiệp">
        </div>

        <div class="form-group">
            <input type="text" name="loaiTN" placeholder="Xếp loại (VD: Giỏi)">
        </div>

        <button type="submit">Lưu thông tin</button>
    </form>
</div>

</body>
</html>