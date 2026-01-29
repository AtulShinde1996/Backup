package com.example.demo.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Product;

import jakarta.persistence.EntityManager;
import jakarta.validation.Valid;

@Repository
public class ProductServiceImpl implements ProductService {

	private final EntityManager entityManager;
	private final SessionFactory sessionfactory;

	public ProductServiceImpl(EntityManager entityManager, SessionFactory sessionfactory) {
		super();
		this.entityManager = entityManager;
		this.sessionfactory = sessionfactory;
	}

	// using hql
	@Override
	public Product addProduct(@Valid Product product) {
		Session session = null;
		Transaction txn = null;

		try {
			session = entityManager.unwrap(Session.class);
			txn = session.beginTransaction();

			session.persist(product); // ORM save
			txn.commit();

			return product;

		} catch (Exception e) {
			if (txn != null)
				txn.rollback();
			throw e;
		} finally {
			if (session != null)
				session.close();
		}
	}

	// using native sql query
	public List<Product> getAllProduct() {
		Session openSession = null;
		try {
			openSession = sessionfactory.openSession();
			String sql = "select * from product";
			Query<Product> query = openSession.createNativeQuery(sql, Product.class);
			List<Product> resultList = query.getResultList();
			openSession.close();
			return resultList;
		} catch (Exception e) {
			// TODO: handle exception
			return null;
		}
	}

	// JPQL
	public Product updateProduct(Product product) {
		try {
			Session session = entityManager.unwrap(Session.class);
			Transaction txn = session.beginTransaction();
			String jpql = "UPDATE Product p SET p.price=:price WHERE  p.id = :id";
			Query<?> query = session.createQuery(jpql);
			query.setParameter("price", product.getPrice());
			query.setParameter("id", product.getId());
			query.executeUpdate();
			txn.commit();
			
			Product updatedProduct = session.get(Product.class, product.getId());
			session.close();
			return updatedProduct;
		} catch (Exception e) {
			// TODO: handle exception
			return null;
		}
	}
	
	//Dynamic JPQL Update (Append Approach)
	public Product updateProductDynamic(Product product) {

	    Session session = entityManager.unwrap(Session.class);
	    Transaction txn = session.beginTransaction();

	    StringBuilder jpql = new StringBuilder("UPDATE Product p SET ");
	    Map<String, Object> params = new HashMap<>();

	    if (product.getName() != null) {
	        jpql.append("p.name = :name, ");
	        params.put("name", product.getName());
	    }

	    if (product.getPrice() != null) {
	        jpql.append("p.price = :price, ");
	        params.put("price", product.getPrice());
	    }


	    // ❌ Remove last comma
	    jpql.setLength(jpql.length() - 2);

	    // WHERE clause
	    jpql.append(" WHERE p.id = :id");
	    params.put("id", product.getId());

	    Query query = session.createQuery(jpql.toString());

	    // Set all parameters dynamically
	    for (Map.Entry<String, Object> entry : params.entrySet()) {
	        query.setParameter(entry.getKey(), entry.getValue());
	    }

	    query.executeUpdate();
	    txn.commit();

	    Product updatedProduct = session.get(Product.class, product.getId());
	    session.close();

	    return updatedProduct;
	}

	
//	🔁 Alternative (BEST PRACTICE)
//	✔ Hibernate-Recommended Way (No Dynamic JPQL)
	
	public Product updateProductBESTWay(Product product) {
	    Session session = entityManager.unwrap(Session.class);
	    Transaction txn = session.beginTransaction();

	    Product existing = session.get(Product.class, product.getId());

	    if (product.getName() != null)
	        existing.setName(product.getName());

	    if (product.getPrice() != null)
	        existing.setPrice(product.getPrice());


	    txn.commit();
	    session.close();
	    return existing;
	}
	
	public String deleteProduct(Product product) {
		Transaction txn=null;
		try(Session session=sessionfactory.openSession()){
			//Product existingProduct = session.get(Product.class, product.getId());
			 txn = session.beginTransaction();
			session.delete(product.getId());
			txn.commit();
			return product.getName()+" is delete Sucessfully";
		}catch(Exception e) {
			if (txn != null)
				txn.rollback();
			return null;
		}
	}

}
