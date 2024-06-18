package day38_backend.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class EnableCORS implements WebMvcConfigurer {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(@SuppressWarnings("null") CorsRegistry registry) {
                registry.addMapping("/**").allowedOrigins("*");
            }
        };
    }

    // @Value("${cors.path}")
    // final String path;

    // @Value("${cors.origins}")
    // final String origins;

    // public EnableCORS(String path, String origins){
    // this.path = path;
    // this.origins = origins;
    // }

    // @Override
    // public void addCorsMappings(@SuppressWarnings("null") CorsRegistry registry){
    // registry.addMapping(path).allowedOrigins(origins);
    // }

}
