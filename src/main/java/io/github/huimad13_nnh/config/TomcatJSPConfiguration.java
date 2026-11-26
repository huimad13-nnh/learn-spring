package io.github.huimad13_nnh.config;

import org.springframework.boot.tomcat.servlet.TomcatServletWebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TomcatJSPConfiguration {

	// Spring Boot 4: TomcatServletWebServerFactory nằm ở package org.springframework.boot.tomcat.servlet
	@Bean
	WebServerFactoryCustomizer<TomcatServletWebServerFactory> staticResourceCustomizer() {
		return factory -> factory.addContextCustomizers(
				context -> context.addLifecycleListener(new JSPStaticResourceConfigurer(context)));
	}
}
