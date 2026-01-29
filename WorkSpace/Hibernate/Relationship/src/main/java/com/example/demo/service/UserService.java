package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Profile;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class UserService {

	@Autowired
	UserRepository userRepository;

	@Autowired
	SessionFactory sessionFactory;

	public User newUser(User user) {

		return userRepository.save(user);
	}

	public List<User> search(String userName, int proId) {
		try {
			Session session = sessionFactory.getCurrentSession();
			CriteriaBuilder cb = session.getCriteriaBuilder();
			CriteriaQuery<User> criteriaQuery = cb.createQuery(User.class);
			Root<User> root = criteriaQuery.from(User.class);

			// JOIN user → profile
			Join<User, Profile> profileJoin = root.join("profile", JoinType.LEFT);

			List<Predicate> predicate = new ArrayList<>();

			if (userName != null && !userName.isEmpty()) {
				Predicate p1 = cb.equal(root.get("userName"), userName);
				predicate.add(p1);
			}
			if (proId > 0) {
				Predicate p2 = cb.equal(profileJoin.get("proId"), proId);
				predicate.add(p2);
			}

			criteriaQuery.where(predicate.toArray(new Predicate[0]));
			List<User> resultList = session.createQuery(criteriaQuery).getResultList();
			return resultList;
		} catch (Exception e) {
			// TODO: handle exception
			return null;
		}
	}

}
