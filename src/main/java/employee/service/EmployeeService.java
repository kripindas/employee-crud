package employee.service;

import employee.entity.Employee;

import java.util.List;

public interface EmployeeService {

    Employee addEmployee(Employee employee);

    Employee updateEmployee(Long employeeID, Employee employee);

    List<Employee> getAllEmployees();

    Employee getEmployeeByID(long aEmployeeID);

    void deleteEmployee(long aEmployeeID);
}
