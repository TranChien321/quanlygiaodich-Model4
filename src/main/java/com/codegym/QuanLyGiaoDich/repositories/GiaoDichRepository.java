package com.codegym.QuanLyGiaoDich.repositories;

import com.codegym.QuanLyGiaoDich.models.GiaoDich;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface GiaoDichRepository extends JpaRepository<GiaoDich, String> {

    // Tìm theo tên khách hàng (tìm tương đối)
    List<GiaoDich> findByKhachHang_TenKhachHangContainingIgnoreCase(String tenKhachHang);

    // Tìm theo loại dịch vụ
    List<GiaoDich> findByLoaiDichVu(String loaiDichVu);

    // Tìm kết hợp cả tên KH + loại dịch vụ
    List<GiaoDich> findByKhachHang_TenKhachHangContainingIgnoreCaseAndLoaiDichVu(
            String tenKhachHang, String loaiDichVu);
}

