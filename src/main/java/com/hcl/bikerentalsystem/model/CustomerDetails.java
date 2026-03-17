package com.hcl.bikerentalsystem.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "customers")
@Data
public class CustomerDetails {
	    
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer id;
	    private String uniqueId;
	    private String name;
	    private String address;
	    private String drivingLicense;
	    private int days;
	    private String weekName;
	    private String rentTime;
	    private String rentDate;

}
