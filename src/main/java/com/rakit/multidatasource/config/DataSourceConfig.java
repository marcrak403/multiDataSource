package com.rakit.multidatasource.config;

import com.rakit.multidatasource.service.DatabaseSelector;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableTransactionManagement
public class DataSourceConfig {

    private DataSource createH2DataSource(String dbName) {
        // Parametr INIT wykonuje skrypt schema.sql przy każdym nowym połączeniu do bazy in-memory
        return DataSourceBuilder.create()
                .url("jdbc:h2:mem:" + dbName + ";DB_CLOSE_DELAY=-1;INIT=runscript from 'classpath:schema.sql'")
                .driverClassName("org.h2.Driver")
                .username("sa")
                .password("")
                .build();
    }

    @Bean public DataSource db1DataSource() { return createH2DataSource("db1"); }
    @Bean public DataSource db2DataSource() { return createH2DataSource("db2"); }
    @Bean public DataSource db3DataSource() { return createH2DataSource("db3"); }

    @Bean
    @Primary
    public DataSource routingDataSource() {
        TransactionRoutingDataSource routingDataSource = new TransactionRoutingDataSource();
        
        Map<Object, Object> dataSourceMap = new HashMap<>();
        dataSourceMap.put(DatabaseSelector.DB1, db1DataSource());
        dataSourceMap.put(DatabaseSelector.DB2, db2DataSource());
        dataSourceMap.put(DatabaseSelector.DB3, db3DataSource());
        
        routingDataSource.setTargetDataSources(dataSourceMap);
        routingDataSource.setDefaultTargetDataSource(db1DataSource());
        return routingDataSource;
    }

    @Bean
    public LocalContainerEntityManagerFactoryBean entityManagerFactory() {
        LocalContainerEntityManagerFactoryBean em = new LocalContainerEntityManagerFactoryBean();
        em.setDataSource(routingDataSource());
        em.setPackagesToScan("com.rakit.multidatasource.model");
        
        HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
        vendorAdapter.setGenerateDdl(false); // Wyłączamy ddl-auto, bo mamy własny schema.sql
        em.setJpaVendorAdapter(vendorAdapter);
        
        Map<String, Object> properties = new HashMap<>();
        properties.put("hibernate.dialect", "org.hibernate.dialect.H2Dialect");
        // Wyłączamy automatyczne tworzenie tabel przez Hibernate, by nie kolidowało z INIT w H2
        properties.put("hibernate.hbm2ddl.auto", "none");
        em.setJpaPropertyMap(properties);
        
        return em;
    }

    @Bean
    public PlatformTransactionManager transactionManager() {
        JpaTransactionManager transactionManager = new JpaTransactionManager();
        transactionManager.setEntityManagerFactory(entityManagerFactory().getObject());
        return transactionManager;
    }
}
