package com.codegym.QuanLyGiaoDich.controllers;

import com.codegym.QuanLyGiaoDich.models.KhachHang;
import com.codegym.QuanLyGiaoDich.services.KhachHangService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/khachhang")
public class KhachHangController {

    private final KhachHangService khachHangService;

    public KhachHangController(KhachHangService khachHangService) {
        this.khachHangService = khachHangService;
    }

    // 📌 Danh sách khách hàng
    @GetMapping
    public String listKhachHang(Model model) {
        model.addAttribute("khachHangList", khachHangService.getAllKhachHang());
        return "khachhang/list"; // templates/khachhang/list.html
    }

    // 📌 Hiển thị form thêm khách hàng
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("khachHang", new KhachHang());
        return "khachhang/form"; // templates/khachhang/form.html
    }

    // 📌 Lưu khách hàng mới
    @PostMapping("/save")
    public String saveKhachHang(@ModelAttribute("khachHang") @Valid KhachHang khachHang,
                                BindingResult result,
                                Model model) {
        if (result.hasErrors()) {
            return "khachhang/form"; // quay lại form nếu có lỗi
        }
        khachHangService.addKhachHang(khachHang);
        return "redirect:/khachhang";
    }
}
