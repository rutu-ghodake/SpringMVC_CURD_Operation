package org.techhub.config;

import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRegistration;

public class WebAppInitializer  implements WebApplicationInitializer
{
  @Override
  public void onStartup(ServletContext servletContext) throws ServletException{
	  AnnotationConfigWebApplicationContext context =new AnnotationConfigWebApplicationContext();
	  context.register(MVCConfig.class);
	  DispatcherServlet ds =new DispatcherServlet(context);

	  ServletRegistration.Dynamic servlet =servletContext.addServlet("dispatcher", ds);
	  servlet.setLoadOnStartup(1);
      servlet.addMapping("/");

      MultipartConfigElement multipartConfig =
    	        new MultipartConfigElement(
    	                System.getProperty("java.io.tmpdir"),
    	                10 * 1024 * 1024,
    	                20 * 1024 * 1024,
    	                1024 * 1024);

      servlet.setMultipartConfig(multipartConfig);
      servlet.setLoadOnStartup(1);
      servlet.addMapping("/");
  }
}
