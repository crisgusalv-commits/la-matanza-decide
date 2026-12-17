package ar.com.lamatanza.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;
@Configuration
public class CorsConfig {
 @Bean WebMvcConfigurer corsConfigurer() {
  return new WebMvcConfigurer() {
   @Override public void addCorsMappings(CorsRegistry r) {
    r.addMapping("/api/**").allowedOrigins("http://localhost:5173").allowedMethods("GET","POST","OPTIONS").allowedHeaders("*");
   }
  };
 }
}
