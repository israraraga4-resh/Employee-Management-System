package com.college.employee;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.math.BigDecimal;
@Entity @Table(name="Employee")
public class Employee {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="Empno",columnDefinition="INT") Long empNo;
 @NotBlank @Size(max=100) @Pattern(regexp="[A-Za-z ]+", message="Employee name must contain only letters and spaces") @Column(name="EmpName",nullable=false,length=100) String empName;
 @NotNull @PastOrPresent @Column(name="DoJ",nullable=false) LocalDate doj;
 @NotBlank @Size(max=10) @Column(name="Gender",nullable=false,length=10) String gender;
 @NotNull @DecimalMin("0.01") @Digits(integer=8,fraction=2) @Column(name="Bsalary",nullable=false,precision=10,scale=2) BigDecimal bsalary;
 protected Employee() {}
 Employee(EmployeeDTO d){update(d);}
 void update(EmployeeDTO d){empName=d.empName().trim();doj=d.doj();gender=d.gender().trim();bsalary=d.bsalary();}
 EmployeeDTO dto(){return new EmployeeDTO(empNo,empName,doj,gender,bsalary);}
}
