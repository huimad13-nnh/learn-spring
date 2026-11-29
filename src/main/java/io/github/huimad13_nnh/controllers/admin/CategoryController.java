package io.github.huimad13_nnh.controllers.admin;

import java.util.Optional;
import java.util.stream.IntStream;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import io.github.huimad13_nnh.entity.Category;
import io.github.huimad13_nnh.services.CategoryService;

@Controller
@RequestMapping("/admin/categories")
public class CategoryController {

	private static final String LIST = "redirect:/admin/categories/searchpaginated";

	private final CategoryService categoryService;

	public CategoryController(CategoryService categoryService) {
		this.categoryService = categoryService;
	}

	@GetMapping("/add")
	public String add(ModelMap model) {
		model.addAttribute("category", new Category());
		return "admin/category/form";
	}

	@GetMapping("/edit/{id}")
	public String edit(ModelMap model, @PathVariable Long id, RedirectAttributes ra) {
		Optional<Category> category = categoryService.findById(id);
		if (category.isEmpty()) {
			ra.addFlashAttribute("message", "Category không tồn tại");
			return LIST;
		}
		model.addAttribute("category", category.get());
		return "admin/category/form";
	}

	// checkbox status không gửi khi bỏ chọn -> boolean mặc định false
	@PostMapping("/save")
	public String save(ModelMap model, @ModelAttribute Category category, RedirectAttributes ra) {
		if (!StringUtils.hasText(category.getName())) {
			model.addAttribute("category", category);
			model.addAttribute("error", "Tên category không được để trống");
			return "admin/category/form";
		}
		category.setName(category.getName().trim());
		boolean isNew = category.getId() == null;
		categoryService.save(category);
		ra.addFlashAttribute("message", isNew ? "Thêm category thành công" : "Cập nhật category thành công");
		return LIST;
	}

	@PostMapping("/delete/{id}")
	public String delete(@PathVariable Long id, RedirectAttributes ra) {
		categoryService.deleteById(id);
		ra.addFlashAttribute("message", "Xóa category thành công");
		return LIST;
	}

	@GetMapping("/searchpaginated")
	public String search(ModelMap model, @RequestParam(name = "name", required = false) String name,
			@RequestParam("page") Optional<Integer> page, @RequestParam("size") Optional<Integer> size) {
		int currentPage = Math.max(1, page.orElse(1)); // chặn page<=0 làm PageRequest ném lỗi
		int pageSize = Math.max(1, size.orElse(3));

		Pageable pageable = PageRequest.of(currentPage - 1, pageSize, Sort.by("name"));
		Page<Category> resultPage;

		if (StringUtils.hasText(name)) {
			resultPage = categoryService.findByNameContaining(name, pageable);
			model.addAttribute("name", name);
		} else {
			resultPage = categoryService.findAll(pageable);
		}

		model.addAttribute("pageNumbers", pageNumbers(currentPage, resultPage.getTotalPages()));
		model.addAttribute("categoryPage", resultPage);
		return "admin/category/list";
	}

	// tối đa 5 số trang quanh trang hiện tại
	static int[] pageNumbers(int currentPage, int totalPages) {
		return IntStream.rangeClosed(Math.max(1, currentPage - 2), Math.min(currentPage + 2, totalPages)).toArray();
	}
}
