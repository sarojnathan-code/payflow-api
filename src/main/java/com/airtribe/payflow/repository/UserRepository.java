package com.airtribe.payflow.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.airtribe.payflow.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User,Long>{
	
	public User findUserByUpiId(String upiId);
	
	@Query("select u from User u where u.balance = ?1")
	  public List<User> userWithBalanceGreaterThan(Double amount);

}
