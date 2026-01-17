package com.spring.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.dao.StudentDao;
import com.spring.entity.StudentEntity;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class StudentServiceImpl implements StudentService{
	@Autowired
	StudentDao studentDao;
	
	@Override
	public void addStudent(StudentEntity student) {
		studentDao.addStudent(student);
	}
	@Override
	public void updateStudent(StudentEntity student) {
		studentDao.updateStudent(student);
	}
	@Override
	public void deleteStudent(int sid) {
		studentDao.deleteStudent(sid);
	}
	@Override
	public StudentEntity getStudentById(int sid) {
		return studentDao.getStudentById(sid);
	}
	@Override
	public List<StudentEntity> getAllStudentList(){
		return studentDao.getAllStudentList();
	}
}