package com.kalyan.employeemanagementsystem;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.validation.Valid;

@Service

public class EmployeeManagementService

{
     @Autowired EmployeeManagementRepository empRepo;

	 public String saveData(@Valid EmployeeManagementDTO empDTO)
	 {
		EmployeeManagementEntity empEntityManage=new EmployeeManagementEntity();
		
		empEntityManage.setName(empDTO.getName());
		empEntityManage.setEmail(empDTO.getEmail());
		empEntityManage.setDepartment(empDTO.getDepartment());
		empEntityManage.setSalary(empDTO.getSalary());
		empRepo.save(empEntityManage);	
		return "Employee Details Saved Sucessfully";
	 }
	 
	 public List<EmployeeManagementEntity> toReadData() 
	 {
			return empRepo.findAll();
	 }

	 public Object toReadDataById(Long Id)
	 {
		Optional<EmployeeManagementEntity> empOpt=empRepo.findById(Id);
		
		if(empOpt.isPresent())
		{
			return empOpt.get();
					
		}
		
		return "Employee Not Found";
	 }
	 
	 public Object updateEmployee (Long Id,EmployeeManagementDTO dto)
	 {
		 Optional<EmployeeManagementEntity> empOpt=empRepo.findById(Id);
			
			if(empOpt.isPresent())
			{
				EmployeeManagementEntity empEntityManage=empOpt.get();
				
				empEntityManage.setName(dto.getName());
				empEntityManage.setEmail(dto.getEmail());
				empEntityManage.setDepartment(dto.getDepartment());
				empEntityManage.setSalary(dto.getSalary());
				empRepo.save(empEntityManage);	
				return "Employee Details Updated Sucessfully";
						
			}
			else  
		              return "Employee Not Found";
	 }

	 public Object deletedEmploye(Long Id)
	 {
		 Optional<EmployeeManagementEntity> empOpt=empRepo.findById(Id);
			
			if(empOpt.isPresent())
			{
				empRepo.deleteById(Id);
				
				return "Employee Deleted Sucessfully";
			}
				
				return"Employee Not Found";
	 } 
	 
     		 
}
