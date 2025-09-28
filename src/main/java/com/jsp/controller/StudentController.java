package com.jsp.controller;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.jsp.model.Student;

public class StudentController {
	
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
	EntityManager em = emf.createEntityManager();
	EntityTransaction et = em.getTransaction();
	
	public void saveStudent(Student s) {
		
		et.begin();
		em.persist(s);
		et.commit();
	}

	public void findStudentById(int stuId) {
		
		Student s = em.find(Student.class, stuId);
		
		if(s != null) {
			System.out.println(s.getId() + "  " + s.getName() + "  " + s.getEmail() + "  " + s.getPassword() + "  " + s.getDob() + "  " + s.getGender() + "  " + s.getAddress() + "  " + s.getMob() + "  " + s.getRelationShipStatus());
		}
		else {
			System.out.println("Record Not Found");
		}
	}

	public void updateStudentById(int stuId, String newRelationShipStatus) {
		
		Student s = em.find(Student.class, stuId);
		
		if(s != null) {
			et.begin();
			s.setRelationShipStatus(newRelationShipStatus);
			em.merge(s);
			et.commit();
			
			System.out.println("Record Updated");
		}
		else {
			System.out.println("Record Not Found");
		}
	}

	public void deleteStudentById(int stuId) {
		
		Student s = em.find(Student.class, stuId);
		
		if(s != null) {
			et.begin();
			em.remove(s);
			et.commit();
			
			System.out.println("Record Deleted");
		}
		else {
			System.out.println("Record Not Found");
		}
	}

	public void findAllStudent() {

		Query q = em.createQuery("select s from Student s");
		
		List<Student> l = q.getResultList();
		
		if(! l.isEmpty()) {
			for(Student s : l) {
				System.out.println(s.getId() + "  " + s.getName() + "  " + s.getEmail() + "  " + s.getPassword() + "  " + s.getDob() + "  " + s.getGender() + "  " + s.getAddress() + "  " + s.getMob() + "  " + s.getRelationShipStatus());
			}
		}
		
	}

}
