package com.spring.dbConfig;

import java.util.Properties;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.zaxxer.hikari.HikariDataSource;
import jakarta.persistence.EntityManagerFactory;

@Configuration
@EnableTransactionManagement
@ComponentScan("com.spring")
public class HibernateConfig{
	
	@Bean
	
	public DataSource dataSource(){
	HikariDataSource hds = new HikariDataSource();
	
	hds.setDriverClassName("com.mysql.cj.jdbc.Driver");
	hds.setJdbcUrl("jdbc:mysql://localhost:3306/spring330");
	hds.setUsername("root");
	hds.setPassword("root");
	
	return hds;
	
	}
	
	@Bean
	
	public LocalContainerEntityManagerFactoryBean entityManagerFactoryBean(DataSource ds) {
		
		LocalContainerEntityManagerFactoryBean lcmb = new LocalContainerEntityManagerFactoryBean();
		
		lcmb.setDataSource(ds);
		lcmb.setPackagesToScan("com.spring.model");
		lcmb.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
		
		Properties pps = new Properties();
		
		pps.put("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");
		pps.put("hibernatehbm2ddl", "update");
		pps.put("hibernate.show_sql", "true");
		pps.put("hibernate.format_sql", "true");
		
		
		lcmb.setJpaProperties(pps);
		
		return lcmb;
		
	}
	
	@Bean
	
	public JpaTransactionManager jpaTransactionManager(EntityManagerFactory lcmb) {
		
		return new JpaTransactionManager(lcmb);
		
	}
	
	
}