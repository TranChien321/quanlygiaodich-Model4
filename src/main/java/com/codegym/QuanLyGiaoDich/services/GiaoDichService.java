package com.codegym.QuanLyGiaoDich.services;


import com.codegym.QuanLyGiaoDich.dto.GiaoDichResponse;
import org.springframework.stereotype.Service;
import com.codegym.QuanLyGiaoDich.models.GiaoDich;
import com.codegym.QuanLyGiaoDich.models.KhachHang;
import com.codegym.QuanLyGiaoDich.repositories.GiaoDichRepository;
import com.codegym.QuanLyGiaoDich.repositories.KhachHangRepository;
import com.codegym.QuanLyGiaoDich.dto.GiaoDichDTO;


import java.util.List;
import java.util.stream.Collectors;

@Service
public class GiaoDichService {

   private final GiaoDichRepository giaoDichRepository;
   private final KhachHangRepository khachHangRepository;

   public GiaoDichService(GiaoDichRepository giaoDichRepository, KhachHangRepository khachHangRepository) {
      this.giaoDichRepository = giaoDichRepository;
      this.khachHangRepository = khachHangRepository;
   }

   // Lấy tất cả giao dịch
   public List<GiaoDichResponse> getAllGiaoDich() {
      return giaoDichRepository.findAll()
              .stream().map(this::convertToResponse)
              .collect(Collectors.toList());
   }

   // Lấy chi tiết theo mã
   public GiaoDichResponse getGiaoDichById(String maGiaoDich) {
      return giaoDichRepository.findById(maGiaoDich)
              .map(this::convertToResponse)
              .orElse(null);
   }


   // Thêm mới
   public void addGiaoDich(GiaoDichDTO dto) {
      KhachHang khachHang = khachHangRepository.findById(dto.getKhachHangId())
              .orElseThrow(() -> new RuntimeException("Khách hàng không tồn tại"));

      GiaoDich giaoDich = new GiaoDich();
      giaoDich.setMaGiaoDich(dto.getMaGiaoDich());
      giaoDich.setKhachHang(khachHang);
      giaoDich.setLoaiDichVu(dto.getLoaiDichVu());
      giaoDich.setNgayGiaoDich(dto.getNgayGiaoDich());
      giaoDich.setDonGia(dto.getDonGia());
      giaoDich.setDienTich(dto.getDienTich());

      giaoDichRepository.save(giaoDich);
   }

   // Xóa
   public void deleteGiaoDich(String maGiaoDich) {
      if (!giaoDichRepository.existsById(maGiaoDich)) {
         throw new RuntimeException("Không tìm thấy giao dịch để xoá");
      }
      giaoDichRepository.deleteById(maGiaoDich);
   }

   // Tìm kiếm
   public List<GiaoDichResponse> searchGiaoDich(String tenKhachHang, String loaiDichVu) {
      List<GiaoDich> list;

      if (tenKhachHang != null && !tenKhachHang.isEmpty() &&
              loaiDichVu != null && !loaiDichVu.isEmpty()) {
         list = giaoDichRepository.findByKhachHang_TenKhachHangContainingIgnoreCaseAndLoaiDichVu(
                 tenKhachHang, loaiDichVu);
      } else if (tenKhachHang != null && !tenKhachHang.isEmpty()) {
         list = giaoDichRepository.findByKhachHang_TenKhachHangContainingIgnoreCase(tenKhachHang);
      } else if (loaiDichVu != null && !loaiDichVu.isEmpty()) {
         list = giaoDichRepository.findByLoaiDichVu(loaiDichVu);
      } else {
         list = giaoDichRepository.findAll();
      }

      return list.stream().map(this::convertToResponse).collect(Collectors.toList());
   }

   // Convert Entity -> Response
   private GiaoDichResponse convertToResponse(GiaoDich gd) {
      GiaoDichResponse res = new GiaoDichResponse();
      res.setMaGiaoDich(gd.getMaGiaoDich());
      res.setTenKhachHang(gd.getKhachHang().getTenKhachHang());
      res.setSoDienThoai(gd.getKhachHang().getSoDienThoai());
      res.setEmail(gd.getKhachHang().getEmail());
      res.setLoaiDichVu(gd.getLoaiDichVu());
      res.setNgayGiaoDich(gd.getNgayGiaoDich());
      res.setDonGia(gd.getDonGia());
      res.setDienTich(gd.getDienTich());
      return res;
   }
}
