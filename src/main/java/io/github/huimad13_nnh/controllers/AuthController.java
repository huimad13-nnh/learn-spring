package io.github.huimad13_nnh.controllers;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import io.github.huimad13_nnh.entity.User;
import io.github.huimad13_nnh.services.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {

	public static final String SESSION_ACCOUNT = "account";

	private final UserService userService;

	public AuthController(UserService userService) {
		this.userService = userService;
	}

	@GetMapping("/register")
	public String registerForm() {
		return "auth/register";
	}

	@PostMapping("/register")
	public String register(ModelMap model, RedirectAttributes ra, @RequestParam String username,
			@RequestParam String password, @RequestParam String confirmPassword,
			@RequestParam(required = false) String fullname) {
		username = username.trim();
		String error = null;
		if (!username.matches("[A-Za-z0-9_]{3,50}"))
			error = "Tên đăng nhập 3-50 ký tự, chỉ gồm chữ, số, dấu _";
		else if (password.length() < 6)
			error = "Mật khẩu tối thiểu 6 ký tự";
		else if (!password.equals(confirmPassword))
			error = "Mật khẩu nhập lại không khớp";
		else if (userService.existsByUsername(username))
			error = "Tên đăng nhập đã tồn tại";

		if (error != null) {
			model.addAttribute("error", error);
			model.addAttribute("username", username);
			model.addAttribute("fullname", fullname);
			return "auth/register";
		}
		userService.register(username, password, fullname);
		ra.addFlashAttribute("message", "Đăng ký thành công, mời đăng nhập");
		return "redirect:/login";
	}

	@GetMapping("/login")
	public String loginForm() {
		return "auth/login";
	}

	@PostMapping("/login")
	public String login(ModelMap model, HttpServletRequest request, @RequestParam String username,
			@RequestParam String password) {
		Optional<User> user = userService.login(username.trim(), password);
		if (user.isEmpty()) {
			model.addAttribute("error", "Sai tên đăng nhập hoặc mật khẩu");
			model.addAttribute("username", username);
			return "auth/login";
		}
		request.getSession(); // đảm bảo có session trước khi đổi id
		request.changeSessionId(); // chống session fixation
		request.getSession().setAttribute(SESSION_ACCOUNT, user.get());
		return "redirect:/admin";
	}

	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/login";
	}
}
