package config;

import dao.DaoApi;
import dao.DaoFile;
import dao.DaoImpl;
import dao.DaoImpl2;
import dao.IDao;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.Profile;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;

import java.util.HashMap;
import java.util.Map;

@Configuration
@Profile("default")
@PropertySource("classpath:app.properties")
public class PropertyDrivenConfig {

    private final ApplicationContext context;

    @Value("${dao.target:dao}")
    private String target;

    public PropertyDrivenConfig(ApplicationContext context) {
        this.context = context;
    }

    @Bean(name = "dao")
    @DependsOn("propertySourcesPlaceholderConfigurer")
    public IDao selectedDao() {
        Map<String, IDao> candidates = new HashMap<>(context.getBeansOfType(IDao.class));
        if (candidates.isEmpty()) {
            candidates.put("dao", new DaoImpl());
            candidates.put("dao2", new DaoImpl2());
            candidates.put("daoFile", new DaoFile());
            candidates.put("daoApi", new DaoApi());
        }
        IDao bean = candidates.get(target);
        if (bean == null) {
            throw new IllegalArgumentException("Implémentation inconnue: " + target + " (dao|dao2|daoFile|daoApi)");
        }
        return bean;
    }

    @Bean
    public static PropertySourcesPlaceholderConfigurer propertySourcesPlaceholderConfigurer() {
        return new PropertySourcesPlaceholderConfigurer();
    }
}
