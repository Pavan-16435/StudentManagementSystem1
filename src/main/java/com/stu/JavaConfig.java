package com.stu;

import java.util.Scanner;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
public class JavaConfig {

	@Bean
	public DriverManagerDataSource dmds() {
		DriverManagerDataSource dmds = new DriverManagerDataSource();
		dmds.setDriverClassName("com.mysql.cj.jdbc.Driver");
		dmds.setUrl("jdbc:mysql://localhost:3306/stu");
		dmds.setUsername("root");
		dmds.setPassword("root");
		return dmds;
	}
	@Bean 
	public JdbcTemplate template() {
		JdbcTemplate template = new JdbcTemplate();
		template.setDataSource(dmds());
		return template;
	}
	
	@Bean
	public Scanner sc() {
		Scanner sc = new Scanner(System.in);
		return sc;
	}
	
	@Bean
	public StudentCrud stu() {
		StudentCrud stu = new StudentCrud();
		return stu;
	}
	
	@Bean
	public Main m() {
		Main m = new Main();
		return m;
	}

}
