package com.sam.jpa.learning;

import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.hibernate.*;
import com.sam.jpa.learning.util.*;
import com.sam.jpa.learning.entities.*;
import org.hibernate.query.criteria.HibernateCriteriaBuilder;
import java.util.List;

public class StudentService {

	private SessionFactory sessionFactory = HibernateUtil.getSessionFactory();

	public void saveStudent(Student student) {
		try (Session session = sessionFactory.openSession()) {
			Transaction beginTransaction = session.beginTransaction();
			session.persist(student);
			beginTransaction.commit();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}

	//get by ID
	public Student getById(long studentId) {
		try (Session session = sessionFactory.openSession()) {
			Student student = session.find(Student.class, studentId);
			return student;
		}
		catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	//update

	public Student updateStudent(long studentId, Student student) {
		try (Session session = sessionFactory.openSession()) {
			Transaction transaction = session.beginTransaction();
			Student oldStudent = session.find(Student.class, studentId);
			if(oldStudent != null) {
				oldStudent.setName(student.getName());
				oldStudent.setFatherName(student.getFatherName());

				Student merge = session.merge(oldStudent);
			}
			transaction.commit();
			return oldStudent;
		}
	}


	// delete

	public void deleteStudent (long studentId) {
		try (Session session = sessionFactory.openSession()){
			Transaction transaction = session.beginTransaction();
			Student student = session.find(Student.class, studentId);
			if(student != null) session.remove(student);
			transaction.commit();
		}
	}


	// HQL [JPA]

	public List<Student> getAllStudents() {
		try (Session session = sessionFactory.openSession()) {
			String hql = "FROM Student";
			org.hibernate.query.Query<Student> query = session.createQuery(hql, Student.class);
//			return (List<Student>) ((org.hibernate.query.Query<?>) query).list();
			return query.getResultList();
		}
	}


	public Student getStudentByName(String name) {
		try (Session session = sessionFactory.openSession()){
			String getbyName = "FROM Student WHERE name = :studentName";
			org.hibernate.query.Query<Student> query = session.createQuery(getbyName, Student.class);
			query.setParameter("studentName", name);
			return (Student) ((org.hibernate.query.Query<?>) query).uniqueResult();
		}
	}


	// Criteria API

	public List<Student> getStudentsByCriteria(String college) {
		try (Session session = sessionFactory.openSession()) {
			HibernateCriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
			CriteriaQuery<Student> criteriaQuery = criteriaBuilder.createQuery(Student.class);
			Root<Student> studentRoot = criteriaQuery.from(Student.class);
			criteriaQuery.select(studentRoot).where(criteriaBuilder.equal(studentRoot.get("college"), college));
			return session.createQuery(criteriaQuery).getResultList();
		}
	}

	public List<Student> getStudentWithPagination(int pageNo, int pageSize) {
		try (Session session = sessionFactory.openSession()) {
			String hql = "FROM Student";
			org.hibernate.query.Query<Student> query = session.createQuery(hql, Student.class);
			query.setFirstResult((pageNo - 1) * pageSize);
			query.setMaxResults(pageSize);
			return query.getResultList();
		}
	}

}
