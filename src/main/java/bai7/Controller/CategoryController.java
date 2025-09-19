package bai7.Controller;

import bai7.entity.Category;
import bai7.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
@RequestMapping("/admin/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    // 📌 Danh sách category (có phân trang)
    @GetMapping
    public String list(@RequestParam(value = "page", defaultValue = "0") int page,
                       @RequestParam(value = "size", defaultValue = "5") int size,
                       Model model) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Category> categoryPage = categoryService.findAll(pageable);

        model.addAttribute("title", "Quản lý Category");
        model.addAttribute("categories", categoryPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", categoryPage.getTotalPages());
        model.addAttribute("totalElements", categoryPage.getTotalElements());
        model.addAttribute("size", size);

        return "admin/categories/listcategories";  // ✅ đúng với thư mục templates/admin/categories
    }

    // 📌 Form thêm mới
    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("title", "Thêm Category");
        model.addAttribute("category", new Category());
        return "admin/categories/addcategories";  // ✅ đúng với addcategories.html
    }

    // 📌 Lưu hoặc cập nhật
    @PostMapping("/saveOrUpdate")
    public String saveOrUpdate(@ModelAttribute("category") Category category,
                               RedirectAttributes redirect) {
        categoryService.save(category);
        redirect.addFlashAttribute("message", "Category saved successfully!");
        return "redirect:/admin/categories";
    }

    // 📌 Sửa
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Integer id, Model model) {
        Category category = categoryService.findById(id).orElse(new Category());
        model.addAttribute("title", "Sửa Category");
        model.addAttribute("category", category);
        return "admin/categories/addcategories";  // ✅ dùng lại form add
    }

    // 📌 Xóa
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id,
                         RedirectAttributes redirect) {
        categoryService.deleteById(id);
        redirect.addFlashAttribute("message", "Category deleted successfully!");
        return "redirect:/admin/categories";
    }

    // 📌 Tìm kiếm theo tên
    @GetMapping("/search")
    public String search(@RequestParam("keyword") String keyword,
                         @RequestParam(value = "page", defaultValue = "0") int page,
                         @RequestParam(value = "size", defaultValue = "5") int size,
                         Model model) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Category> categoryPage = categoryService.findByCategoryNameContaining(keyword, pageable);

        model.addAttribute("title", "Kết quả tìm kiếm Category");
        model.addAttribute("keyword", keyword);
        model.addAttribute("categories", categoryPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", categoryPage.getTotalPages());
        model.addAttribute("totalElements", categoryPage.getTotalElements());
        model.addAttribute("size", size);

        return "admin/categories/listcategories";  // ✅ đúng file
    }
}
