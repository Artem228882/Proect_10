package web.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// @EnableWebMvc — НЕ НУЖЕН в Spring Boot (авто-конфигация)
@Configuration  // Аннотация остаётся
public class WebConfig implements WebMvcConfigurer {  // Импорт: Alt+Enter если красный

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // CORS: Разрешает запросы из любого источника (замените на конкретные для безопасности)
        registry.addMapping("/**")  // Все пути
                .allowedOrigins("*")  // Или "http://localhost:8080"
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")  // Методы
                .allowedHeaders("*")  // Заголовки: * — звёздачка для всех
                .allowCredentials(true);  // Cookies/credentials
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Статические ресурсы: CSS/JS для Thymeleaf (если не авто)
        registry.addResourceHandler("/static/**")  // URL-pattern
                .addResourceLocations("/resources/static/");  // Физический путь: src/main/resources/static/
    }

    // Другие переопределения (если нужны):
    // @Override
    // public void addInterceptors(InterceptorRegistry registry) { ... }  // Для логирования/фильтров
}