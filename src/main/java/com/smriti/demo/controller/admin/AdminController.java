    package com.smriti.demo.controller.admin;

    import com.smriti.demo.entity.user.User;
    import com.smriti.demo.entity.user.Student;
    import com.smriti.demo.entity.user.Teacher;
    import com.smriti.demo.entity.user.UserRole;
    import com.smriti.demo.service.UserService;
    import com.smriti.demo.service.StudentService;
    import com.smriti.demo.service.TeacherService;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.security.access.prepost.PreAuthorize;
    import org.springframework.stereotype.Controller;
    import org.springframework.ui.Model;
    import org.springframework.web.bind.annotation.*;
    import org.springframework.web.servlet.mvc.support.RedirectAttributes;

    import java.util.List;

    @Controller
    @RequestMapping("school/admin")
    // @PreAuthorize("hasAuthority('ADMIN')")
    public class AdminController {

        @Autowired
        private UserService userService;

        @Autowired
        private StudentService studentService;

        @Autowired
        private TeacherService teacherService;

        @GetMapping("/dashboard")
        public String dashboard(Model model) {
            try {
                List<Student> students = studentService.getAllStudents();
                List<Teacher> teachers = teacherService.getAllTeachers();
                List<User> activeUsers = userService.getUsersByRole(UserRole.STUDENT);
                activeUsers.addAll(userService.getUsersByRole(UserRole.TEACHER));
                
                model.addAttribute("totalStudents", students.size());
                model.addAttribute("totalTeachers", teachers.size());
                model.addAttribute("activeUsers", activeUsers.size());
            } catch (Exception e) {
                model.addAttribute("totalStudents", 0);
                model.addAttribute("totalTeachers", 0);
                model.addAttribute("activeUsers", 0);
            }
            return "admin/dashboard";
        }

        @GetMapping("/users")
        public String listUsers(Model model) {
            List<User> users = userService.getAllUsers();
            model.addAttribute("users", users);
            return "admin/users";
        }

        @GetMapping("/users/create")
        public String createUserForm(Model model) {
            model.addAttribute("user", new User());
            model.addAttribute("roles", UserRole.values());
            return "admin/create-user";
        }

        @PostMapping("/users/create")
        public String createUser(@ModelAttribute User user, RedirectAttributes redirectAttributes) {
            try {
                userService.createUser(user);
                redirectAttributes.addFlashAttribute("success", "User created successfully!");
            } catch (Exception e) {
                redirectAttributes.addFlashAttribute("error", "Error creating user: " + e.getMessage());
            }
            return "redirect:/admin/users";
        }

        @GetMapping("/users/{id}/edit")
        public String editUserForm(@PathVariable Long id, Model model) {
            User user = userService.getUserById(id).orElseThrow(() -> 
                new RuntimeException("User not found with id: " + id));
            model.addAttribute("user", user);
            model.addAttribute("roles", UserRole.values());
            return "admin/edit-user";
        }

        @PostMapping("/users/{id}/edit")
        public String editUser(@PathVariable Long id, @ModelAttribute User user, RedirectAttributes redirectAttributes) {
            try {
                user.setId(id);
                userService.updateUser(user);
                redirectAttributes.addFlashAttribute("success", "User updated successfully!");
            } catch (Exception e) {
                redirectAttributes.addFlashAttribute("error", "Error updating user: " + e.getMessage());
            }
            return "redirect:/admin/users";
        }

        @PostMapping("/users/{id}/deactivate")
        public String deactivateUser(@PathVariable Long id, RedirectAttributes redirectAttributes) {
            try {
                userService.deactivateUser(id);
                redirectAttributes.addFlashAttribute("success", "User deactivated successfully!");
            } catch (Exception e) {
                redirectAttributes.addFlashAttribute("error", "Error deactivating user: " + e.getMessage());
            }
            return "redirect:/admin/users";
        }

        @PostMapping("/users/{id}/delete")
        public String deleteUser(@PathVariable Long id, RedirectAttributes redirectAttributes) {
            try {
                userService.deleteUser(id);
                redirectAttributes.addFlashAttribute("success", "User deleted successfully!");
            } catch (Exception e) {
                redirectAttributes.addFlashAttribute("error", "Error deleting user: " + e.getMessage());
            }
            return "redirect:/admin/users";
        }

        @GetMapping("/students")
        public String listStudents(Model model) {
            List<Student> students = studentService.getAllStudents();
            model.addAttribute("students", students);
            return "admin/students";
        }

        @GetMapping("/teachers")
        public String listTeachers(Model model) {
            List<Teacher> teachers = teacherService.getAllTeachers();
            model.addAttribute("teachers", teachers);
            return "admin/teachers";
        }

        @GetMapping("/reports")
        public String reports(Model model) {
            return "admin/reports";
        }
    }