package com.kodnest.Spring;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface ProjectRepo extends JpaRepository<Product, Integer> {
	List<Product> findByCategoryId(int categoryId);   // ✅ works
	void deleteByPid(int pid);
}
