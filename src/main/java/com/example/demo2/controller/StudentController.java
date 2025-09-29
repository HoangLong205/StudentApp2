package com.example.demo2.controller;

import com.example.demo2.model.Student;
import com.example.demo2.service.StudentService;
import com.example.demo2.util.PagingHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
@RequestMapping("/students")
public class StudentController {
    @Autowired
    StudentService studentService;

    @GetMapping
    public String list(
            @RequestParam(defaultValue = "") String q,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "asc") String dir,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model) {

        List<Student> students = studentService.findAll(q, sort, dir, page, size);
        int totalItems = studentService.countFiltered(q);
        int totalPages = PagingHelper.totalPages(totalItems, size);

        model.addAttribute("students", students);
        model.addAttribute("q", q);
        model.addAttribute("sort", sort);
        model.addAttribute("dir", dir);
        model.addAttribute("page", page);
        model.addAttribute("size", size);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("totalItems", totalItems);
        return "students/index";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable String id, Model model, RedirectAttributes ra) {
        return studentService.findById(id).map(s -> {
            model.addAttribute("student", s);
            return "students/detail";
        }).orElseGet(() -> {
            ra.addFlashAttribute("message","Sinh viên không tồn tại");
            return "redirect:/students";
        });
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        if (!model.containsAttribute("studentForm")) {
            model.addAttribute("studentForm", new Student());
        }
        return "students/add";
    }

    @PostMapping("/add")
    public String doAdd(@ModelAttribute("studentForm") Student studentForm,
                        RedirectAttributes ra, Model model) {
        // manual validation via service
        Map<String,String> errors = studentService.validateForCreate(studentForm);
        if (!errors.isEmpty()) {
            model.addAttribute("errors", errors);
            model.addAttribute("studentForm", studentForm);
            return "students/add";
        }
        studentService.create(studentForm);
        ra.addFlashAttribute("message","Thêm sinh viên thành công!");
        return "redirect:/students";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable String id, Model model, RedirectAttributes ra) {
        Optional<Student> opt = studentService.findById(id);
        if (opt.isEmpty()) {
            ra.addFlashAttribute("message","Sinh viên không tồn tại");
            return "redirect:/students";
        }
        if (!model.containsAttribute("studentForm")) {
            model.addAttribute("studentForm", opt.get());
        }
        model.addAttribute("id", id);
        return "students/edit";
    }

    @PostMapping("/{id}/edit")
    public String doEdit(@PathVariable String id,
                         @ModelAttribute("studentForm") Student studentForm,
                         Model model,
                         RedirectAttributes ra) {
        Map<String,String> errors = studentService.validateForUpdate(id, studentForm);
        if (!errors.isEmpty()) {
            model.addAttribute("errors", errors);
            model.addAttribute("studentForm", studentForm);
            return "students/edit";
        }
        studentService.update(id, studentForm);
        ra.addFlashAttribute("message","Cập nhật sinh viên thành công!");
        return "redirect:/students";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable String id, RedirectAttributes ra) {
        studentService.delete(id);
        ra.addFlashAttribute("message","Xóa sinh viên thành công!");
        return "redirect:/students";
    }
}