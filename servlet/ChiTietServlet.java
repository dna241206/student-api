package com.example.polyshop.servlet;

import com.example.polyshop.dao.ChiTietSPDAO;
import com.example.polyshop.entity.ChiTietSP;
import com.example.polyshop.dao.SanPhamDAO;
import com.example.polyshop.entity.SanPham;
import com.example.polyshop.dao.NSXDAO;
import com.example.polyshop.entity.NSX;
import com.example.polyshop.dao.MauSacDAO;
import com.example.polyshop.entity.MauSac;
import com.example.polyshop.dao.DongSPDAO;
import com.example.polyshop.entity.DongSP;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "ChiTietSPServlet", value = {
        "/admin/chi-tiet-sp/hien-thi",
        "/admin/chi-tiet-sp/add",
        "/admin/chi-tiet-sp/update",
        "/admin/chi-tiet-sp/remove",
        "/admin/chi-tiet-sp/detail"
})
public class ChiTietSPServlet extends HttpServlet {
    private ChiTietSPDAO dao = new ChiTietSPDAO();
    private SanPhamDAO sanPhamDAO = new SanPhamDAO();
    private NSXDAO nsxDAO = new NSXDAO();
    private MauSacDAO mauSacDAO = new MauSacDAO();
    private DongSPDAO dongSPDAO = new DongSPDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/hien-thi")) {
            List<ChiTietSP> lst = dao.getAll();
            request.setAttribute("lst", lst);
            request.setAttribute("sanPhamDAO", sanPhamDAO);
            request.setAttribute("nsxDAO", nsxDAO);
            request.setAttribute("mauSacDAO", mauSacDAO);
            request.setAttribute("dongSPDAO", dongSPDAO);
            request.getRequestDispatcher("/admin/chitietsp-list.jsp").forward(request, response);
        } else if (uri.contains("/add")) {
            List<SanPham> sanPhamList = sanPhamDAO.getAll();
            List<NSX> nsxList = nsxDAO.getAll();
            List<MauSac> mauSacList = mauSacDAO.getAll();
            List<DongSP> dongSPList = dongSPDAO.getAll();
            request.setAttribute("sanPhamList", sanPhamList);
            request.setAttribute("nsxList", nsxList);
            request.setAttribute("mauSacList", mauSacList);
            request.setAttribute("dongSPList", dongSPList);
            request.getRequestDispatcher("/admin/chitietsp-add.jsp").forward(request, response);
        } else if (uri.contains("/update")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                ChiTietSP ct = dao.getById(Integer.parseInt(id));
                List<SanPham> sanPhamList = sanPhamDAO.getAll();
                List<NSX> nsxList = nsxDAO.getAll();
                List<MauSac> mauSacList = mauSacDAO.getAll();
                List<DongSP> dongSPList = dongSPDAO.getAll();
                request.setAttribute("chiTietSP", ct);
                request.setAttribute("sanPhamList", sanPhamList);
                request.setAttribute("nsxList", nsxList);
                request.setAttribute("mauSacList", mauSacList);
                request.setAttribute("dongSPList", dongSPList);
                request.getRequestDispatcher("/admin/chitietsp-update.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "ID không hợp lệ!");
                request.setAttribute("lst", dao.getAll());
                request.setAttribute("sanPhamDAO", sanPhamDAO);
                request.setAttribute("nsxDAO", nsxDAO);
                request.setAttribute("mauSacDAO", mauSacDAO);
                request.setAttribute("dongSPDAO", dongSPDAO);
                request.getRequestDispatcher("/admin/chitietsp-list.jsp").forward(request, response);
            }
        } else if (uri.contains("/remove")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                dao.delete(Integer.parseInt(id));
            }
            response.sendRedirect("/admin/chi-tiet-sp/hien-thi");
        } else if (uri.contains("/detail")) {
            String id = request.getParameter("id");
            if (id != null && !id.isEmpty()) {
                ChiTietSP ct = dao.getById(Integer.parseInt(id));
                request.setAttribute("chiTietSP", ct);
                request.setAttribute("sanPhamDAO", sanPhamDAO);
                request.setAttribute("nsxDAO", nsxDAO);
                request.setAttribute("mauSacDAO", mauSacDAO);
                request.setAttribute("dongSPDAO", dongSPDAO);
                request.getRequestDispatcher("/admin/chitietsp-detail.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "ID không hợp lệ!");
                request.setAttribute("lst", dao.getAll());
                request.setAttribute("sanPhamDAO", sanPhamDAO);
                request.setAttribute("nsxDAO", nsxDAO);
                request.setAttribute("mauSacDAO", mauSacDAO);
                request.setAttribute("dongSPDAO", dongSPDAO);
                request.getRequestDispatcher("/admin/chitietsp-list.jsp").forward(request, response);
            }
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String uri = request.getRequestURI();
        if (uri.contains("/add")) {
            String idSP = request.getParameter("idSP");
            String idNSX = request.getParameter("idNSX");
            String idMauSac = request.getParameter("idMauSac");
            String idDongSP = request.getParameter("idDongSP");
            String namBH = request.getParameter("namBH");
            String moTa = request.getParameter("moTa");
            String soLuongTon = request.getParameter("soLuongTon");
            String giaNhap = request.getParameter("giaNhap");
            String giaBan = request.getParameter("giaBan");

            if (idSP == null || idSP.isEmpty() || idNSX == null || idNSX.isEmpty() || idMauSac == null || idMauSac.isEmpty() ||
                    idDongSP == null || idDongSP.isEmpty() || soLuongTon == null || soLuongTon.isEmpty() ||
                    giaNhap == null || giaNhap.isEmpty() || giaBan == null || giaBan.isEmpty()) {
                request.setAttribute("error", "Vui lòng nhập đầy đủ thông tin bắt buộc!");
                List<SanPham> sanPhamList = sanPhamDAO.getAll();
                List<NSX> nsxList = nsxDAO.getAll();
                List<MauSac> mauSacList = mauSacDAO.getAll();
                List<DongSP> dongSPList = dongSPDAO.getAll();
                request.setAttribute("sanPhamList", sanPhamList);
                request.setAttribute("nsxList", nsxList);
                request.setAttribute("mauSacList", mauSacList);
                request.setAttribute("dongSPList", dongSPList);
                request.getRequestDispatcher("/admin/chitietsp-add.jsp").forward(request, response);
                return;
            }

            try {
                ChiTietSP ct = new ChiTietSP();
                ct.setIdSP(Integer.parseInt(idSP));
                ct.setIdNSX(Integer.parseInt(idNSX));
                ct.setIdMauSac(Integer.parseInt(idMauSac));
                ct.setIdDongSP(Integer.parseInt(idDongSP));
                ct.setNamBH(namBH != null && !namBH.isEmpty() ? Integer.parseInt(namBH) : 0);
                ct.setMoTa(moTa != null ? moTa : "");
                ct.setSoLuongTon(Integer.parseInt(soLuongTon));
                ct.setGiaNhap(Double.parseDouble(giaNhap));
                ct.setGiaBan(Double.parseDouble(giaBan));

                if (dao.add(ct)) {
                    response.sendRedirect("/admin/chi-tiet-sp/hien-thi");
                } else {
                    request.setAttribute("error", "Thêm chi tiết sản phẩm thất bại!");
                    List<SanPham> sanPhamList = sanPhamDAO.getAll();
                    List<NSX> nsxList = nsxDAO.getAll();
                    List<MauSac> mauSacList = mauSacDAO.getAll();
                    List<DongSP> dongSPList = dongSPDAO.getAll();
                    request.setAttribute("sanPhamList", sanPhamList);
                    request.setAttribute("nsxList", nsxList);
                    request.setAttribute("mauSacList", mauSacList);
                    request.setAttribute("dongSPList", dongSPList);
                    request.getRequestDispatcher("/admin/chitietsp-add.jsp").forward(request, response);
                }
            } catch (Exception e) {
                request.setAttribute("error", "Lỗi định dạng dữ liệu!");
                List<SanPham> sanPhamList = sanPhamDAO.getAll();
                List<NSX> nsxList = nsxDAO.getAll();
                List<MauSac> mauSacList = mauSacDAO.getAll();
                List<DongSP> dongSPList = dongSPDAO.getAll();
                request.setAttribute("sanPhamList", sanPhamList);
                request.setAttribute("nsxList", nsxList);
                request.setAttribute("mauSacList", mauSacList);
                request.setAttribute("dongSPList", dongSPList);
                request.getRequestDispatcher("/admin/chitietsp-add.jsp").forward(request, response);
            }
        } else if (uri.contains("/update")) {
            String id = request.getParameter("id");
            String idSP = request.getParameter("idSP");
            String idNSX = request.getParameter("idNSX");
            String idMauSac = request.getParameter("idMauSac");
            String idDongSP = request.getParameter("idDongSP");
            String namBH = request.getParameter("namBH");
            String moTa = request.getParameter("moTa");
            String soLuongTon = request.getParameter("soLuongTon");
            String giaNhap = request.getParameter("giaNhap");
            String giaBan = request.getParameter("giaBan");

            if (id == null || id.isEmpty() || idSP == null || idSP.isEmpty() || idNSX == null || idNSX.isEmpty() ||
                    idMauSac == null || idMauSac.isEmpty() || idDongSP == null || idDongSP.isEmpty() ||
                    soLuongTon == null || soLuongTon.isEmpty() || giaNhap == null || giaNhap.isEmpty() ||
                    giaBan == null || giaBan.isEmpty()) {
                request.setAttribute("error", "Vui lòng nhập đầy đủ thông tin!");
                ChiTietSP ct = new ChiTietSP();
                ct.setId(id != null && !id.isEmpty() ? Integer.parseInt(id) : 0);
                ct.setIdSP(idSP != null && !idSP.isEmpty() ? Integer.parseInt(idSP) : 0);
                ct.setIdNSX(idNSX != null && !idNSX.isEmpty() ? Integer.parseInt(idNSX) : 0);
                ct.setIdMauSac(idMauSac != null && !idMauSac.isEmpty() ? Integer.parseInt(idMauSac) : 0);
                ct.setIdDongSP(idDongSP != null && !idDongSP.isEmpty() ? Integer.parseInt(idDongSP) : 0);
                ct.setNamBH(namBH != null && !namBH.isEmpty() ? Integer.parseInt(namBH) : 0);
                ct.setMoTa(moTa);
                ct.setSoLuongTon(soLuongTon != null && !soLuongTon.isEmpty() ? Integer.parseInt(soLuongTon) : 0);
                ct.setGiaNhap(giaNhap != null && !giaNhap.isEmpty() ? Double.parseDouble(giaNhap) : 0);
                ct.setGiaBan(giaBan != null && !giaBan.isEmpty() ? Double.parseDouble(giaBan) : 0);
                request.setAttribute("chiTietSP", ct);
                List<SanPham> sanPhamList = sanPhamDAO.getAll();
                List<NSX> nsxList = nsxDAO.getAll();
                List<MauSac> mauSacList = mauSacDAO.getAll();
                List<DongSP> dongSPList = dongSPDAO.getAll();
                request.setAttribute("sanPhamList", sanPhamList);
                request.setAttribute("nsxList", nsxList);
                request.setAttribute("mauSacList", mauSacList);
                request.setAttribute("dongSPList", dongSPList);
                request.getRequestDispatcher("/admin/chitietsp-update.jsp").forward(request, response);
                return;
            }

            try {
                ChiTietSP ct = new ChiTietSP();
                ct.setId(Integer.parseInt(id));
                ct.setIdSP(Integer.parseInt(idSP));
                ct.setIdNSX(Integer.parseInt(idNSX));
                ct.setIdMauSac(Integer.parseInt(idMauSac));
                ct.setIdDongSP(Integer.parseInt(idDongSP));
                ct.setNamBH(namBH != null && !namBH.isEmpty() ? Integer.parseInt(namBH) : 0);
                ct.setMoTa(moTa != null ? moTa : "");
                ct.setSoLuongTon(Integer.parseInt(soLuongTon));
                ct.setGiaNhap(Double.parseDouble(giaNhap));
                ct.setGiaBan(Double.parseDouble(giaBan));

                if (dao.update(ct)) {
                    response.sendRedirect("/admin/chi-tiet-sp/hien-thi");
                } else {
                    request.setAttribute("error", "Cập nhật thất bại!");
                    request.setAttribute("chiTietSP", ct);
                    List<SanPham> sanPhamList = sanPhamDAO.getAll();
                    List<NSX> nsxList = nsxDAO.getAll();
                    List<MauSac> mauSacList = mauSacDAO.getAll();
                    List<DongSP> dongSPList = dongSPDAO.getAll();
                    request.setAttribute("sanPhamList", sanPhamList);
                    request.setAttribute("nsxList", nsxList);
                    request.setAttribute("mauSacList", mauSacList);
                    request.setAttribute("dongSPList", dongSPList);
                    request.getRequestDispatcher("/admin/chitietsp-update.jsp").forward(request, response);
                }
            } catch (Exception e) {
                request.setAttribute("error", "Lỗi định dạng dữ liệu!");
                request.setAttribute("chiTietSP", dao.getById(Integer.parseInt(id)));
                List<SanPham> sanPhamList = sanPhamDAO.getAll();
                List<NSX> nsxList = nsxDAO.getAll();
                List<MauSac> mauSacList = mauSacDAO.getAll();
                List<DongSP> dongSPList = dongSPDAO.getAll();
                request.setAttribute("sanPhamList", sanPhamList);
                request.setAttribute("nsxList", nsxList);
                request.setAttribute("mauSacList", mauSacList);
                request.setAttribute("dongSPList", dongSPList);
                request.getRequestDispatcher("/admin/chitietsp-update.jsp").forward(request, response);
            }
        }
    }
}
