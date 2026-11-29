package io.github.huimad13_nnh.controllers.admin;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import io.github.huimad13_nnh.controllers.AuthController;
import io.github.huimad13_nnh.entity.User;
import io.github.huimad13_nnh.services.PasswordHasher;
import io.github.huimad13_nnh.services.UserService;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin/users")
public class UserController {

	private static final String LIST = "redirect:/admin/users/searchpaginated";

	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	@GetMapping("/add")
	public String add(ModelMap model) {
		model.addAttribute("user", new User());
		return "admin/user/form";
	}

	@GetMapping("/edit/{id}")
	public String edit(ModelMap model, @PathVariable Long id, RedirectAttributes ra) {
		Optional<User> user = userService.findById(id);
		if (user.isEmpty()) {
			ra.addFlashAttribute("message", "User không tồn tại");
			return LIST;
		}
		model.addAttribute("user", user.get());
		return "admin/user/form";
	}

	// không bind thẳng vào entity để mật khẩu luôn đi qua PasswordHasher
	@PostMapping("/save")
	public String save(ModelMap model, RedirectAttributes ra, HttpSession session,
			@RequestParam(required = false) Long id, @RequestParam String username,
			@RequestParam(required = false) String fullname, @RequestParam(required = false) String password) {
		boolean isNew = id == null;
		User user = isNew ? new User() : userService.findById(id).orElse(null);
		if (user == null) {
			ra.addFlashAttribute("message", "User không tồn tại");
			return LIST;
		}
		username = username.trim();
		boolean changePassword = StringUtils.hasLength(password); // sửa user: để trống = giữ mật khẩu cũ

		String error = null;
		if (!username.matches("[A-Za-z0-9_]{3,50}"))
			error = "Tên đăng nhập 3-50 ký tự, chỉ gồm chữ, số, dấu _";
		else if (!username.equals(user.getUsername()) && userService.existsByUsername(username))
			error = "Tên đăng nhập đã tồn tại";
		else if ((isNew || changePassword) && (password == null || password.length() < 6))
			error = "Mật khẩu tối thiểu 6 ký tự";

		user.setUsername(username);
		user.setFullname(fullname);
		if (error != null) {
			model.addAttribute("user", user);
			model.addAttribute("error", error);
			return "admin/user/form";
		}
		if (changePassword) user.setPassword(PasswordHasher.hash(password));
		userService.save(user);

		// sửa chính mình thì cập nhật lại tài khoản trong session (header)
		User account = (User) session.getAttribute(AuthController.SESSION_ACCOUNT);
		if (account != null && account.getId().equals(user.getId()))
			session.setAttribute(AuthController.SESSION_ACCOUNT, user);

		ra.addFlashAttribute("message", isNew ? "Thêm user thành công" : "Cập nhật user thành công");
		return LIST;
	}

	@PostMapping("/delete/{id}")
	public String delete(@PathVariable Long id, RedirectAttributes ra, HttpSession session) {
		User account = (User) session.getAttribute(AuthController.SESSION_ACCOUNT);
		if (account != null && account.getId().equals(id)) {
			ra.addFlashAttribute("message", "Không thể xóa tài khoản đang đăng nhập");
			return LIST;
		}
		userService.deleteById(id);
		ra.addFlashAttribute("message", "Xóa user thành công");
		return LIST;
	}

	@GetMapping("/searchpaginated")
	public String search(ModelMap model, @RequestParam(name = "keyword", required = false) String keyword,
			@RequestParam("page") Optional<Integer> page, @RequestParam("size") Optional<Integer> size) {
		int currentPage = Math.max(1, page.orElse(1));
		int pageSize = Math.max(1, size.orElse(5));

		Pageable pageable = PageRequest.of(currentPage - 1, pageSize, Sort.by("username"));
		Page<User> resultPage;
		if (StringUtils.hasText(keyword)) {
			resultPage = userService.search(keyword.trim(), pageable);
			model.addAttribute("keyword", keyword);
		} else {
			resultPage = userService.findAll(pageable);
		}

		model.addAttribute("pageNumbers", CategoryController.pageNumbers(currentPage, resultPage.getTotalPages()));
		model.addAttribute("userPage", resultPage);
		return "admin/user/list";
	}
}
