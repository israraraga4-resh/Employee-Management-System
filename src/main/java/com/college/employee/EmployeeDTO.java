package com.college.employee;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.math.BigDecimal;
public record EmployeeDTO(Long empNo,@NotBlank @Size(max=100) @Pattern(regexp="[A-Za-z ]+", message="Employee name must contain only letters and spaces") String empName,@NotNull @PastOrPresent LocalDate doj,@NotBlank @Size(max=10) String gender,@NotNull @DecimalMin("0.01") @Digits(integer=8,fraction=2) BigDecimal bsalary) {}
