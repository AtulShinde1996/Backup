package com.example.demo.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.School;
import com.example.demo.entity.Student;

@Service
public class StudentService {

	private final CustomerService customerService;
//
//	@Autowired
//	StudentRepository studentRepository;

	@Autowired
	SessionFactory sessionFactory;

	StudentService(CustomerService customerService) {
		this.customerService = customerService;
	}

	public List<Student> getAllStudentdetails() {

		try (Session session = sessionFactory.openSession();) {
			// HQL query
			String hql = "From Student";
			Query<Student> query = session.createQuery(hql, Student.class);
			List<Student> resultList = query.getResultList();
			return resultList;
		} catch (HibernateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return List.of();
		}

	}

	public Long totalStudentCount() {
		try (Session session = sessionFactory.openSession()) {
			String hql = "select count(s) from Student s";
			Query<Long> query = session.createQuery(hql, Long.class);
			Long count = query.uniqueResult();
			return count;
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return null;
		}
	}

	public int updateStudent(int stuid, String name) {
		try (Session session = sessionFactory.openSession()) {
			Transaction txn = session.beginTransaction();
			String hql = "Update Student s set s.stuName=:name where s.stuId=:id";
			Query<Student> query = session.createQuery(hql);
			query.setParameter("name", name);
			query.setParameter("id", stuid);

			int updateRows = query.executeUpdate();
			txn.commit();
			return updateRows;
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return 0;
		}
	}

	// INNER JOIN (Get students with schools)

	public Map<String, String> usingJoin() {

		Transaction txn = null;
		try (Session session = sessionFactory.openSession()) {
			txn = session.beginTransaction();
			String hql = "select s.stuName,sc.schoolName From Student " + "INNER join School sc"
					+ "WHERE sc.schoolName = :schoolName";
			Query<Object[]> query = session.createQuery(hql, Object[].class);
			List<Object[]> resultList = query.getResultList();
			Map<String, String> map = new HashMap<>();
			for (Object[] obj : resultList) {
				map.put(obj[0].toString(), obj[1].toString());
			}
			txn.commit();
			return map;
		} catch (Exception e) {
			if (txn != null) {
				txn.rollback();
			}
			return null;
		}
	}
	/*
	 * 2️⃣ LEFT JOIN (Get all students, even without schools)
	 * 
	 * String hql ="SELECT s.stuName, sc.schoolName " + "FROM Student s " +
	 * "LEFT JOIN s.school sc"; Query<Object[]> query = session.createQuery(hql);
	 * List<Object[]> result = query.getResultList();
	 * 
	 */

	/*
	 * RIGHT JOIN (Get all schools, even without students) String hql =
	 * "SELECT s.stuName, sc.schoolName " + "FROM Student s " +
	 * "RIGHT JOIN s.school sc";
	 */

	/*
	 * JOIN FETCH (Avoid Lazy Loading) String hql =
	 * "FROM Student s JOIN FETCH s.school"; List<Student> students =
	 * session.createQuery(hql, Student.class).getResultList();
	 * 
	 */
	
	// ==============================================================
	//  Native SQL Query
	// ==============================================================
	
	public List<Student> getAllData(){
		Session session=null;
		Transaction txn =null;
		try {
			 session = sessionFactory.openSession();
			 txn = session.beginTransaction();
			String sql="Select s.stuName,sc.schoolName From  Student s join"+
			"School sc ON s.stuId=sc.schoolId";
			Query<Student> query = session.createQuery(sql,Student.class);
			List<Student> resultList = query.getResultList();
			txn.commit();
			return resultList;
		} catch (Exception e) {
			return null;
		}finally {
			if(session!=null ) 
				session.close();
			
		}
	}
	//================================================================================
	//   Pagination in Hibernate
	//=====================================================================
		
		public List<Student> pagination(int startPosition, int maxResults) {
		    List<Student> students = new ArrayList<>();

		    // Open session
		    try (Session session = sessionFactory.openSession()) {
		        Transaction tx = session.beginTransaction();

		        // HQL query to fetch all students
		        String hql = "FROM Student"; // HQL uses entity names, not table names

		        // Create query and apply pagination
		        students = session.createQuery(hql, Student.class)
		                .setFirstResult(startPosition) // starting index (0-based)
		                .setMaxResults(maxResults)     // number of rows to fetch
		                .getResultList();

		        tx.commit();
		    } catch (Exception e) {
		        e.printStackTrace();
		    }

		    return students;
		}
	


		
	}

