package com.spring.config;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.zaxxer.hikari.HikariDataSource;

@Configuration
@ComponentScan("com.spring")
@EnableTransactionManagement
public class AppConfig{
	
	
	@Bean
	
	public DataSource dataSource() {
		
		HikariDataSource hds = new HikariDataSource();
		hds.setDriverClassName("com.mysql.cj.jdbc.Driver");
		hds.setJdbcUrl("jdbc:mysql://localhost:3306/spring330");
		hds.setUsername("root");
		hds.setPassword("root");
		
		return hds;
	}
	
	@Bean
	
	public JdbcTemplate jdbcTemplate(DataSource ds) {
		
		return new JdbcTemplate (ds);
		
		
	}
	
	
	@Bean
	
	public DataSourceTransactionManager dataSourceTransactionManager(DataSource ds) {
		
		return new DataSourceTransactionManager(ds);
	}
	
	
	
	
}