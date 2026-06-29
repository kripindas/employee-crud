package employee.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import employee.entity.Employee;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
