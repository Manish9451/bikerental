package com.hcl.bikerentalsystem.services;

import java.awt.BufferCapabilities;
import java.security.PrivateKey;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.hcl.bikerentalsystem.repository.CustomerRepo;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class CustomeDefineMethods {
	
	@Autowired
	private CustomerRepo customerRepo;
	
	public String gernateId(String name)
	{   
		String custName=name.substring(0,3);
		LocalDate date=LocalDate.now();
		DateTimeFormatter dateTimeFormatter=DateTimeFormatter.ofPattern("dd:MM:yyyy");
        String d=date.format(dateTimeFormatter);
        String dd=d.substring(0,2);
        String mm=d.substring(3,5);
       Long seq=customerRepo.getseqNo();
   
       String uniqueId=custName+dd+mm+String.format("%03d",seq);
        
		return uniqueId;
		
	}
	public String timeFormate()
	{
		
		LocalTime time=LocalTime.now();
		DateTimeFormatter timeformate=DateTimeFormatter.ofPattern("hh:mm:ss");
		String t=time.format(timeformate);
		return t;
	}
	public String dateFormate()
	{
		LocalDate date=LocalDate.now();
		DateTimeFormatter dateTimeFormatter=DateTimeFormatter.ofPattern("dd:MM:yyyy");
        String d=date.format(dateTimeFormatter);
		return d;
		
	}
	
	public String gernateBill(String id)
	{
		int days=customerRepo.getNoOfDays(id);
		String weekday=customerRepo.getweekName(id).toLowerCase();
		//String rentingtime=customerRepo.getTime();
		String name=customerRepo.getName(id);
	
		double dailyRent=days*500;
		int sundayCharge=weekday.equals("sunday")?120:0;
		double subtotle=dailyRent+sundayCharge;
		double gst=subtotle*0.05;
		
     	LocalTime time=LocalTime.now();
		DateTimeFormatter timeformate=DateTimeFormatter.ofPattern("HH:mm:ss");
		String d=time.format(timeformate);
		int hr=Integer.parseInt(d.substring(0,2));
      	int lateFee=0;
		if(hr>20)
		{
			lateFee=120;
		}
		double totalBill=subtotle+gst+lateFee;
		
		String total=""" 
				Name: %s
				DailyRent: %.2f
				SundayCharge: %d
				GstCharge: %.2f
				LateFee: %d
				--------------------
				GrandTotal: %.2f
				""".formatted(name,dailyRent,sundayCharge,gst,lateFee,totalBill);
		return total;
		
		
		
		
	}
	
	
	

}
