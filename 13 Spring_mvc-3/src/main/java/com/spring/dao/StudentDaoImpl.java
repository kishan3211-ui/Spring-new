package com.spring.dao;
import java.util.List;

import org.springframework.stereotype.Repository;
import com.spring.entity.StudentEntity;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
public class StudentDaoImpl implements StudentDao{
	
	@PersistenceContext
	EntityManager em;
	
	@Override
	public void addStudent(StudentEntity student) {
		em.persist(student);
	}
	@Override
	public void updateStudent(StudentEntity student) {
		em.merge(student);
	}
	@Override
	public void deleteStudent(int sid) {
		StudentEntity studObj = em.find(StudentEntity.class, sid);
		if(studObj!=null)
			em.remove(studObj);
	}
	@Override
	public StudentEntity getStudentById(int sid) {
		return em.find(StudentEntity.class, sid);
	}
	@Override
	public List<StudentEntity> getAllStudentList(){
		return em.createQuery("from StudentEntity", StudentEntity.class).getResultList();
	}
}