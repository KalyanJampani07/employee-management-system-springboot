package com.kalyan.employeemanagementsystem;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
@Table(name="Employee_Management")

public class EmployeeManagementEntity 
{
 
	  @Id
	  @GeneratedValue (strategy = GenerationType.IDENTITY)
	  private Long employeeId;
	
	  @Column(name="Employee_Name")
	  private String name;
	  
	  @Column(name="Employee_Email")
	  private String email;
	  
	  @Column(name="Employee_Salary")
	  private Double salary;
	  
	  @Column(name="Employee_Department")
	  private String department;
	
	
}

