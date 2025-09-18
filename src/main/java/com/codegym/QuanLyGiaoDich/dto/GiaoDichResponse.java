package com.codegym.QuanLyGiaoDich.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GiaoDichResponse {

    private String maGiaoDich;
    private String tenKhachHang;
    private String soDienThoai;
    private String email;
    private String loaiDichVu;
    private LocalDate ngayGiaoDich;
    private Double donGia;
    private Double dienTich;


}