package config;

import dao.IDao;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.*;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;

import java.util.Map;

@Configuration
@PropertySource("classpath:app.properties")
public class PropertyDrivenConfig {

    // Inject all beans of type IDao into a map with their bean names as keys
    private final Map<String, IDao> candidates;

    public PropertyDrivenConfig(@Lazy Map<String, IDao> candidates) {
        this.candidates = candidates;
    }

    @Value("${dao.target:dao}")
    private String target; // default value is "dao"

    @Bean(name = "dao")
    @DependsOn("propertySourcesPlaceholderConfigurer")
    public IDao selectDao() {
        IDao bean = candidates.get(target);
        if (bean == null) {
            throw new RuntimeException("No bean found for the specified target: " + target + "(dao|dao2|daoFile|daoApi)");
        }
        return bean;
    }

    // Resolution of placeholders @Value without spring boot
    @Bean
    public static PropertySourcesPlaceholderConfigurer propertySourcesPlaceholderConfigurer() {
        return new PropertySourcesPlaceholderConfigurer();
    }
}
