package com.hcl.bikerentalsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hcl.bikerentalsystem.model.CustomerDetails;

public interface CustomerRepo extends JpaRepository<CustomerDetails, Integer> {
	
	@Query(value = "select nextval('user_seq')",nativeQuery = true)
	Long getseqNo();
	
	@Query(value = "select days from customers  WHERE unique_id = :id", nativeQuery = true)
	int getNoOfDays(@Param("id") String id);
	
	@Query(value = "select rent_time from customers WHERE unique_id = :id", nativeQuery = true)
	String getTime(@Param("id") String id);
	
	@Query(value = "select week_name from customers WHERE unique_id = :id", nativeQuery = true)
	String getweekName(@Param("id") String id);
	

@Query(value = "SELECT name FROM customers WHERE unique_id = :id", nativeQuery = true)
    String getName(@Param("id") String id);


}
