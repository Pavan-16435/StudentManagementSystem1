package com.stu;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

public class StudentMapper implements RowMapper<Student> {

	@Override
	public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
		Student s = new Student();
		s.setRollno(rs.getString(1));
		s.setName(rs.getString(2));
		s.setMob(rs.getString(3));
		s.setSection(rs.getString(4));
		s.setAddress(rs.getString(5));
		s.setFatherName(rs.getString(6));
		s.setMotherName(rs.getString(7));
		return s;
	}

}
