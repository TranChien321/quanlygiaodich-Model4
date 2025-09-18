package com.codegym.QuanLyGiaoDich.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "giao_dich")
public class GiaoDich {

    @Id
    @Column(name = "ma_giao_dich", nullable = false, unique = true)
    private String maGiaoDich;  // Ví dụ: MGD-0001

    @ManyToOne
    @JoinColumn(name = "khach_hang_id", nullable = false)
    private KhachHang khachHang;

    @Column(name = "ngay_giao_dich", nullable = false)
    private LocalDate ngayGiaoDich;

    @Column(name = "loai_dich_vu", nullable = false)
    private String loaiDichVu;  // "Đất" hoặc "Nhà và đất"

    @Column(name = "don_gia", nullable = false)
    private Double donGia;  // VND/m2

    @Column(name = "dien_tich", nullable = false)
    private Double dienTich; // m2
    
}
