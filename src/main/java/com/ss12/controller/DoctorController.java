package com.ss12.controller;

import com.ss12.model.Doctor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/doctors")
public class DoctorController {
    private static List<Doctor> doctorList = new ArrayList<>();

    static {
        doctorList.add(new Doctor("DOC01", "Mr.Quynh", "Công nghệ thông tin", 2, "0123456789", "Hà Nội", "2024-01-01", "quynh_avatar.png"));
    }

    @GetMapping("/list")
    public String listDoctors(Model model) {
        model.addAttribute("doctors", doctorList);
        return "doctor-list";
    }

    @GetMapping("/search")
    public String searchDoctor(@RequestParam String phone, Model model) {
        List<Doctor> results = doctorList.stream()
                .filter(d -> d.getPhone().contains(phone))
                .toList();
        model.addAttribute("doctors", results);
        return "doctor-list";
    }
}