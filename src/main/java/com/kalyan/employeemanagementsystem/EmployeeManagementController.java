package com.kalyan.employeemanagementsystem;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/empControl")
public class EmployeeManagementController 

{
    @Autowired EmployeeManagementService empService;
	 
    @PostMapping("saveData")
    public String saveData(@Valid @RequestBody EmployeeManagementDTO empDTO )
    {	
    	return empService.saveData(empDTO);
    }
	
    
    @GetMapping("toGetData")
    public List<EmployeeManagementEntity> toReadData()
    {
    	return empService.toReadData();
    }
    
    @GetMapping("/{id}")
    public Object toReadDataById( Long Id)
    {
    	return empService.toReadDataById(Id);
    }
    
    @PutMapping("update")
    public Object updateEmployee (Long Id,  EmployeeManagementDTO dto)
    {
    	return empService.updateEmployee(Id,dto);
    }
    
    @DeleteMapping("deleteEmployee")
    public Object deletedEmploye(Long Id)
    {
    	return empService.deletedEmploye(Id);
    }
	
}
