package com.example.datn.controller;

import com.example.datn.entity.NhanVien;
import com.example.datn.repository.ChucVuRepository;
import com.example.datn.repository.NhanVienRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/nhan-vien")
public class NhanVienController {

    @Autowired
    private NhanVienRepository nhanVienRepository;

    @Autowired
    private ChucVuRepository chucVuRepository;
    @GetMapping({"", "/", "/index"})
    public String defaultRedirect() {
        return "redirect:/nhan-vien/hien-thi";
    }
    @GetMapping("/hien-thi")
    public String hienThi(Model model) {
        model.addAttribute("listNhanVien", nhanVienRepository.findAll());
        return "nhanvien/hien-thi";
    }

    @GetMapping("/add")
    public String viewAdd(Model model) {
        model.addAttribute("nhanVien", new NhanVien());
        model.addAttribute("listChucVu", chucVuRepository.findAll());
        return "nhanvien/form-add";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute("nhanVien") NhanVien nv) {
        nhanVienRepository.save(nv);
        return "redirect:/nhan-vien/hien-thi";
    }

    @GetMapping("/edit/{id}")
    public String viewEdit(@PathVariable("id") Long id, Model model) {
        NhanVien nv = nhanVienRepository.findById(id).orElse(null);
        model.addAttribute("nhanVien", nv);
        model.addAttribute("listChucVu", chucVuRepository.findAll());
        return "nhanvien/form-update";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute("nhanVien") NhanVien nv) {
        nhanVienRepository.save(nv);
        return "redirect:/nhan-vien/hien-thi";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        nhanVienRepository.deleteById(id);
        return "redirect:/nhan-vien/hien-thi";
    }
}
