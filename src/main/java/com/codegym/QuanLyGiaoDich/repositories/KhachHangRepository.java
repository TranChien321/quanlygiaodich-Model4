package com.codegym.QuanLyGiaoDich.repositories;


import com.codegym.QuanLyGiaoDich.models.KhachHang;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KhachHangRepository extends JpaRepository<KhachHang, Long> {
    // Có thể thêm các method tìm kiếm nếu cần, ví dụ:
    KhachHang findByEmail(String email);
}
