package com.codegym.QuanLyGiaoDich.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GiaoDichDTO {

    @NotBlank(message = "Mã giao dịch không được để trống")
    private String maGiaoDich;

    @NotNull(message = "Vui lòng chọn khách hàng")
    private Long khachHangId;

    @NotBlank(message = "Vui lòng chọn loại dịch vụ")
    private String loaiDichVu;

    @NotNull(message = "Ngày giao dịch không được để trống")
    @PastOrPresent(message = "Ngày giao dịch không được ở tương lai")
    private LocalDate ngayGiaoDich;

    @NotNull(message = "Đơn giá không được để trống")
    @Min(value = 500000, message = "Đơn giá tối thiểu là 500.000 VND/m²")
    private Double donGia;

    @NotNull(message = "Diện tích không được để trống")
    @Min(value = 20, message = "Diện tích tối thiểu là 20 m²")
    private Double dienTich;
}