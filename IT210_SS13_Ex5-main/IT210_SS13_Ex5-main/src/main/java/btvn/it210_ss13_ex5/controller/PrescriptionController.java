package btvn.it210_ss13_ex5.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/prescriptions")
public class PrescriptionController {

    private final PrescriptionService service;

    public PrescriptionController(PrescriptionService service) {
        this.service = service;
    }

    // 1. Xem danh sách & Tìm kiếm
    @GetMapping
    public String list(@RequestParam(required = false) String searchCode, Model model) {
        if (searchCode != null && !searchCode.trim().isEmpty()) {
            model.addAttribute("prescriptions", service.search(searchCode));
        } else {
            model.addAttribute("prescriptions", service.getAll());
        }
        return "prescription-list";
    }

    // 2. Form thêm mới
    @GetMapping("/new")
    public String showForm(Model model) {
        Prescription prescription = new Prescription();
        // Thêm sẵn 1 dòng detail trống để user nhập trên giao diện
        prescription.addDetail(new PrescriptionDetail());
        model.addAttribute("prescription", prescription);
        return "prescription-form";
    }

    // 3. Xử lý lưu và Validate số lượng không âm
    @PostMapping("/save")
    public String save(@ModelAttribute("prescription") Prescription prescription,
                       RedirectAttributes redirectAttributes, Model model) {

        // Validate logic: Kiểm tra số lượng thuốc
        for (PrescriptionDetail detail : prescription.getDetails()) {
            if (detail.getQuantity() != null && detail.getQuantity() <= 0) {
                model.addAttribute("errorMessage", "Lỗi: Số lượng thuốc phải lớn hơn 0!");
                return "prescription-form"; // Trả lại form kèm thông báo lỗi
            }
        }

        try {
            service.save(prescription);
            redirectAttributes.addFlashAttribute("successMessage", "Lưu đơn thuốc thành công!");
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Lỗi hệ thống khi lưu: " + e.getMessage());
            return "prescription-form";
        }

        return "redirect:/prescriptions";
    }
}
