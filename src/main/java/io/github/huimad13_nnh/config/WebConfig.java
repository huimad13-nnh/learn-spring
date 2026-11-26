package io.github.huimad13_nnh.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import io.github.huimad13_nnh.controllers.AuthController;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Configuration
public class WebConfig implements WebMvcConfigurer {

	// Chưa đăng nhập thì không vào được /admin
	@Override
	public void addInterceptors(InterceptorRegistry registry) {
		registry.addInterceptor(new HandlerInterceptor() {
			@Override
			public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
					throws Exception {
				HttpSession session = request.getSession(false);
				if (session != null && session.getAttribute(AuthController.SESSION_ACCOUNT) != null) return true;
				response.sendRedirect(request.getContextPath() + "/login");
				return false;
			}
		}).addPathPatterns("/admin", "/admin/**");
	}
}
