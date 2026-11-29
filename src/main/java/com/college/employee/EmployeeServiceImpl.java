package com.college.employee;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;
import java.time.LocalDate;
import java.math.BigDecimal;
@Service @Transactional
public class EmployeeServiceImpl implements EmployeeService {
 private final EmployeeRepository repo;
 public EmployeeServiceImpl(EmployeeRepository repo){this.repo=repo;}
 private Employee find(Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Employee not found"));}
 private void validate(EmployeeDTO d){if(d.empName()==null||d.empName().isBlank()||d.doj()==null||d.doj().isAfter(LocalDate.now())||d.bsalary()==null||d.bsalary().signum()<=0)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid name, joining date or salary");}
 private List<EmployeeDTO> map(List<Employee> list){return list.stream().map(Employee::dto).toList();}
 public EmployeeDTO add(EmployeeDTO d){validate(d);return repo.save(new Employee(d)).dto();}
 public List<EmployeeDTO> all(){return map(repo.findAll());}
 public EmployeeDTO get(Long id){return find(id).dto();}
 public EmployeeDTO update(Long id,EmployeeDTO d){validate(d);Employee e=find(id);e.update(d);return repo.save(e).dto();}
 public void delete(Long id){repo.delete(find(id));}
 public List<EmployeeDTO> prefix(String letter){if(letter.isBlank())throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Prefix required");return map(repo.findByEmpNameStartingWithIgnoreCase(letter.trim()));}
 public List<EmployeeDTO> experience(int years){if(years<0||years>100)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Years must be 0 to 100");return map(repo.findByDojBefore(LocalDate.now().minusYears(years)));}
 public List<EmployeeDTO> salary(BigDecimal minSalary){if(minSalary.signum()<0)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Salary cannot be negative");return map(repo.findByBsalaryGreaterThanEqual(minSalary));}
}
