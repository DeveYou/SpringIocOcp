package config;

import dao.DaoApi;
import dao.DaoImpl;
import dao.DaoImpl2;
import dao.IDao;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DaoAliasConfig {
    // This bean creates an alias "dao" for the active IDao implementation (either DaoApi or DaoFile)
    @Bean(name = "dao")
    public IDao daoAlias(DaoImpl target) {
        return target;
    }
}
