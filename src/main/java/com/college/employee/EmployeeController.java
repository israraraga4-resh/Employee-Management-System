package com.college.employee;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;
import java.util.List;
import java.math.BigDecimal;
@RestController @RequestMapping("/api/v1/employees")
public class EmployeeController {
 private final EmployeeService service;
 public EmployeeController(EmployeeService service){this.service=service;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public EmployeeDTO add(@Valid @RequestBody EmployeeDTO d){return service.add(d);}
 @GetMapping public List<EmployeeDTO> all(){return service.all();}
 @GetMapping("/{empNo}") public EmployeeDTO get(@PathVariable Long empNo){return service.get(empNo);}
 @PutMapping("/{empNo}") public EmployeeDTO update(@PathVariable Long empNo,@Valid @RequestBody EmployeeDTO d){return service.update(empNo,d);}
 @DeleteMapping("/{empNo}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long empNo){service.delete(empNo);}
 @GetMapping("/reports/prefix") public List<EmployeeDTO> prefix(@RequestParam String letter){return service.prefix(letter);}
 @GetMapping("/reports/experience") public List<EmployeeDTO> experience(@RequestParam int years){return service.experience(years);}
 @GetMapping("/reports/salary") public List<EmployeeDTO> salary(@RequestParam BigDecimal minSalary){return service.salary(minSalary);}
}
