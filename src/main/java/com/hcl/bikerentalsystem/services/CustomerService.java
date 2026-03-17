package com.hcl.bikerentalsystem.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hcl.bikerentalsystem.model.Customer;
import com.hcl.bikerentalsystem.model.CustomerDetails;
import com.hcl.bikerentalsystem.repository.CustomerRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerService {
	
	@Autowired
	private final CustomerRepo customerRepo;
	@Autowired
	private final CustomeDefineMethods customeDefineMethods;
	
	public CustomerDetails saveCustomer(Customer c)
	{   
		CustomerDetails cd=new CustomerDetails();
		cd.setName(c.name());
		cd.setAddress(c.address());
		cd.setDrivingLicense(c.drivingLicense());
		cd.setDays(c.days());
		cd.setWeekName(c.weekName());
		cd.setUniqueId(customeDefineMethods.gernateId(c.name()));
		cd.setRentTime(customeDefineMethods.timeFormate());
		cd.setRentDate(customeDefineMethods.dateFormate());
		customerRepo.save(cd);
		return cd;
	}
	
	public String getBill(String id)
	{
		return customeDefineMethods.gernateBill(id);
	}

}
