package employee.Controller;

import employee.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import employee.entity.Employee;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "http://localhost:3000")
public class EmployeeController {

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService aEmployeeService) {
        employeeService = aEmployeeService;
    }

    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeService.addEmployee(employee);
    }

    @PutMapping("/{employeeID}")
    public Employee updateEmployee(@PathVariable Long employeeID, @RequestBody Employee employee) {
        return employeeService.updateEmployee(employeeID, employee);
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    @GetMapping("/{employeeID}")
    public Employee getEmployeeByID(@PathVariable Long employeeID) {
        return employeeService.getEmployeeByID(employeeID);
    }

    @DeleteMapping("/{employeeID}")
    public void deleteEmployee(@PathVariable Long employeeID) {
        employeeService.deleteEmployee(employeeID);
    }
}
