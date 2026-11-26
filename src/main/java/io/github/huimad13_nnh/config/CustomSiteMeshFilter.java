package io.github.huimad13_nnh.config;

import org.sitemesh.builder.SiteMeshFilterBuilder;
import org.sitemesh.config.ConfigurableSiteMeshFilter;

public class CustomSiteMeshFilter extends ConfigurableSiteMeshFilter {

	// Tên decorator tính từ /WEB-INF/decorators/
	@Override
	protected void applyCustomConfiguration(SiteMeshFilterBuilder builder) {
		builder.addDecoratorPath("/*", "web.jsp")
				.addDecoratorPath("/admin", "admin.jsp")
				.addDecoratorPath("/admin/*", "admin.jsp")
				.addExcludedPath("/WEB-INF/decorators/*")
				.addExcludedPath("/login*").addExcludedPath("/login/*")
				.addExcludedPath("/alogin*").addExcludedPath("/alogin/*")
				.addExcludedPath("/api/**");
	}
}
