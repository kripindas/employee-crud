package employee.service;

import employee.repository.EmployeeRepository;
import employee.entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository aEmployeeRepository){
        employeeRepository = aEmployeeRepository;
    }

    @Override
    public Employee addEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public Employee updateEmployee(Long employeeID, Employee employee) {
        Employee existingEmployee = employeeRepository.findById(employeeID).orElseThrow();
        existingEmployee.setFirstName(employee.getFirstName());
        existingEmployee.setLastName(employee.getLastName());
        existingEmployee.setEmail(employee.getEmail());
        return employeeRepository.save(existingEmployee);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee getEmployeeByID(long employeeID) {
        return employeeRepository.findById(employeeID).orElseThrow();
    }

    @Override
    public void deleteEmployee(long employeeID) {
        employeeRepository.deleteById(employeeID);
    }
}
