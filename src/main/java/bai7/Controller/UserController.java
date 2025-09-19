package bai7.Controller;

import bai7.Controller.*;
import bai7.entity.*;
import bai7.service.CategoryService;
import bai7.service.UserService;

import bai7.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/users")
public class UserController {

    @Autowired
    private UserService userService;

    // Danh sách
    @GetMapping
    public String list(@RequestParam(value = "page", defaultValue = "0") int page,
                       @RequestParam(value = "size", defaultValue = "5") int size,
                       Model model) {
        Pageable pageable = PageRequest.of(page, size);
        Page<User> userPage = userService.findAll(pageable);

        model.addAttribute("title", "Quản lý User");
        model.addAttribute("users", userPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", userPage.getTotalPages());
        model.addAttribute("totalElements", userPage.getTotalElements());
        model.addAttribute("size", size);
        return "admin/users/listuser"; // -> templates/admin/users/listuser.html
    }

    // Form thêm
    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("title", "Thêm User");
        model.addAttribute("user", new User());
        return "admin/users/addusers"; // -> templates/admin/users/addusers.html
    }

    // Lưu hoặc cập nhật
    @PostMapping("/saveOrUpdate")
    public String saveOrUpdate(@ModelAttribute User user, RedirectAttributes redirect) {
        // Set createDate nếu là user mới
        if (user.getId() == 0) {
            user.setCreateDate(new java.util.Date());
        }
        
        // Set default values nếu null
        if (user.getIsAdmin() == null) user.setIsAdmin(false);
        if (user.getIsActive() == null) user.setIsActive(true);
        
        userService.save(user);
        redirect.addFlashAttribute("message", "User saved successfully!");
        return "redirect:/admin/users";
    }

    // Sửa
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Integer id, Model model) {
        User user = userService.findById(id).orElse(new User());
        model.addAttribute("title", "Sửa User");
        model.addAttribute("user", user);
        return "admin/users/addusers"; // Dùng lại form thêm để sửa
    }

    // Xóa
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id, RedirectAttributes redirect) {
        userService.deleteById(id);
        redirect.addFlashAttribute("message", "User deleted successfully!");
        return "redirect:/admin/users";
    }

    // Tìm kiếm theo username
    @GetMapping("/search")
    public String search(@RequestParam("keyword") String keyword, 
                        @RequestParam(value = "type", defaultValue = "username") String type,
                        @RequestParam(value = "page", defaultValue = "0") int page,
                        @RequestParam(value = "size", defaultValue = "5") int size,
                        Model model) {
        Pageable pageable = PageRequest.of(page, size);
        Page<User> userPage;
        
        model.addAttribute("title", "Kết quả tìm kiếm User");
        model.addAttribute("keyword", keyword);
        model.addAttribute("searchType", type);
        
        switch (type.toLowerCase()) {
            case "username":
                userPage = userService.findByUsernameContaining(keyword, pageable);
                break;
            case "fullname":
                userPage = userService.findByFullnameContaining(keyword, pageable);
                break;
            case "email":
                userPage = userService.findByEmailContaining(keyword, pageable);
                break;
            default:
                userPage = userService.findByUsernameContaining(keyword, pageable);
                break;
        }
        
        model.addAttribute("users", userPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", userPage.getTotalPages());
        model.addAttribute("totalElements", userPage.getTotalElements());
        model.addAttribute("size", size);
        
        return "admin/users/listuser";
    }
}
