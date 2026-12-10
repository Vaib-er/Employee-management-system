import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmployeeService {
    private final List<Employee> employees = new ArrayList<>();
    private int nextId = 101;

    public Employee addEmployee(String name, String department, String role, double salary) {
        Employee emp = new Employee(nextId++, name, department, role, salary);
        employees.add(emp);
        return emp;
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }

    public Optional<Employee> findById(int id) {
        return employees.stream()
                .filter(emp -> emp.getId() == id)
                .findFirst();
    }

    public boolean updateEmployee(int id, String name, String department, String role, Double salary) {
        Optional<Employee> match = findById(id);
        if (match.isEmpty()) {
            return false;
        }
        Employee emp = match.get();
        if (name != null && !name.isBlank()) emp.setName(name);
        if (department != null && !department.isBlank()) emp.setDepartment(department);
        if (role != null && !role.isBlank()) emp.setRole(role);
        if (salary != null) emp.setSalary(salary);
        return true;
    }

    public boolean deleteEmployee(int id) {
        return employees.removeIf(emp -> emp.getId() == id);
    }
}
