package com.hcl.bikerentalsystem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.bikerentalsystem.model.Customer;
import com.hcl.bikerentalsystem.model.CustomerDetails;
import com.hcl.bikerentalsystem.services.CustomerService;

import jakarta.websocket.server.PathParam;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class CustomerController {
	
     @Autowired
	private final CustomerService customerService;
	
	@PostMapping("/save")
	public ResponseEntity<CustomerDetails> saveCust(@RequestBody Customer c)
	{
		return ResponseEntity.status(200).body(customerService.saveCustomer(c));
	}
	
	@GetMapping("/getBill/{id}")
	public ResponseEntity<String> gernateBill(@PathVariable String id)
	{
		return ResponseEntity.status(200).body(customerService.getBill(id));
	}

}
