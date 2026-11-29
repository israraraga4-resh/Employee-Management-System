package com.college.employee;
import java.util.List;
import java.math.BigDecimal;
public interface EmployeeService {
 EmployeeDTO add(EmployeeDTO d); List<EmployeeDTO> all(); EmployeeDTO get(Long id); EmployeeDTO update(Long id,EmployeeDTO d); void delete(Long id);
 List<EmployeeDTO> prefix(String letter); List<EmployeeDTO> experience(int years); List<EmployeeDTO> salary(BigDecimal minSalary);
}
