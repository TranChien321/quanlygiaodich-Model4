package com.codegym.QuanLyGiaoDich.controllers;

import com.codegym.QuanLyGiaoDich.dto.GiaoDichDTO;
import com.codegym.QuanLyGiaoDich.services.GiaoDichService;
import com.codegym.QuanLyGiaoDich.services.KhachHangService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/giaodich")
public class GiaoDichController {

    private final GiaoDichService giaoDichService;
    private final KhachHangService khachHangService;

    public GiaoDichController(GiaoDichService giaoDichService, KhachHangService khachHangService) {
        this.giaoDichService = giaoDichService;
        this.khachHangService = khachHangService;
    }

    // 📌 1. Danh sách giao dịch
    @GetMapping
    public String listGiaoDich(Model model) {
        model.addAttribute("giaodichList", giaoDichService.getAllGiaoDich());
        return "giaodich/list"; // resources/templates/giaodich/list.html
    }

    // 📌 2. Hiển thị form thêm mới
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("giaoDich", new GiaoDichDTO());
        model.addAttribute("khachHangList", khachHangService.getAllKhachHang());
        return "giaodich/form"; // resources/templates/giaodich/form.html
    }

    // 📌 3. Lưu giao dịch mới
    @PostMapping("/save")
    public String saveGiaoDich(@ModelAttribute("giaoDich") @Valid GiaoDichDTO dto,
                               BindingResult result,
                               Model model) {
        if (result.hasErrors()) {
            model.addAttribute("khachHangList", khachHangService.getAllKhachHang());
            return "giaodich/form"; // quay lại form nếu có lỗi
        }
        giaoDichService.addGiaoDich(dto);
        return "redirect:/giaodich";
    }


    // 📌 4. Xem chi tiết giao dịch
    @GetMapping("/{id}")
    public String viewDetail(@PathVariable("id") String maGiaoDich, Model model) {
        try {
            model.addAttribute("giaoDich", giaoDichService.getGiaoDichById(maGiaoDich));
            return "giaodich/detail";
        } catch (RuntimeException e) {
            model.addAttribute("errorMessage", "Không tìm thấy giao dịch: " + maGiaoDich);
            model.addAttribute("giaodichList", giaoDichService.getAllGiaoDich());
            return "giaodich/list";
        }
    }


    // 📌 5. Xóa giao dịch
    @GetMapping("/delete/{id}")
    public String deleteGiaoDich(@PathVariable("id") String maGiaoDich,
                                 RedirectAttributes redirectAttributes) {
        try {
            giaoDichService.deleteGiaoDich(maGiaoDich);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Đã xoá giao dịch có mã: " + maGiaoDich);
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Xoá thất bại: " + e.getMessage());
        }
        return "redirect:/giaodich";
    }


    // 📌 6. Tìm kiếm giao dịch
    @GetMapping("/search")
    public String searchGiaoDich(@RequestParam(value = "tenKhachHang", required = false) String tenKhachHang,
                                 @RequestParam(value = "loaiDichVu", required = false) String loaiDichVu,
                                 Model model) {
        model.addAttribute("giaodichList", giaoDichService.searchGiaoDich(tenKhachHang, loaiDichVu));
        return "giaodich/list";
    }
}
