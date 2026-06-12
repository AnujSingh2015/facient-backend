package com.facient.user.utils.config;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(
        basePackages = "com.facient.user.repository.postgress",
        entityManagerFactoryRef = "postgresEntityManagerFactory",
        transactionManagerRef = "postgresTransactionManager"
)
@EntityScan(basePackages = "com.facient.user.model.entity.postgres")
public class UserPostgresJpaConfig {
    //pg_ctl.exe start -D C:\development\Software\PostgreSQL\data
}
