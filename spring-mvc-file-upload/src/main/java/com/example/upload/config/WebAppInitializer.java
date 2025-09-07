package com.example.upload.config;

import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;
import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRegistration;

public class WebAppInitializer implements WebApplicationInitializer {

	/* 
	# TMP folder is used by the server to temporarily store uploaded files
	# Required by MultipartConfigElement
	# Without it, file upload fails with IOException
	# Default: System.getProperty("java.io.tmpdir")
	# You DON'T need to manually create it if using default*/

	private static final String TMP_FOLDER = System.getProperty("java.io.tmpdir");
	private static final int MAX_UPLOAD_SIZE = 12 * 1024 * 1024;

	@Override
	public void onStartup(ServletContext sc) throws ServletException {
		AnnotationConfigWebApplicationContext context = new AnnotationConfigWebApplicationContext();
		context.setConfigLocation("com.example.upload.config");
		  context.register(AppConfig.class); 

		ServletRegistration.Dynamic appServlet = sc.addServlet("dispatcher", new DispatcherServlet(context));
		appServlet.setLoadOnStartup(1);
		appServlet.addMapping("/");

		MultipartConfigElement multipartConfigElement = new MultipartConfigElement(TMP_FOLDER, MAX_UPLOAD_SIZE,
				MAX_UPLOAD_SIZE * 2L, MAX_UPLOAD_SIZE / 2);
		appServlet.setMultipartConfig(multipartConfigElement);
	}
}
