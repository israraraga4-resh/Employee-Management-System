package com.college.employee;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.time.LocalDate;
import java.math.BigDecimal;
@org.springframework.stereotype.Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {
 List<Employee> findByEmpNameStartingWithIgnoreCase(String letter);
 List<Employee> findByDojBefore(LocalDate cutoffDate);
 List<Employee> findByBsalaryGreaterThanEqual(BigDecimal salary);
}
