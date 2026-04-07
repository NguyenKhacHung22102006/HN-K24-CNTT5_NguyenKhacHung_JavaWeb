package re.miniproject.controller;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import re.miniproject.model.Employee;

@Controller
public class EmployeeController {

    @GetMapping({"/", "/employees"})
    public String showEmployees(Model model) {
        model.addAttribute("employees", createMockEmployees());
        return "employee-list";
    }

    private List<Employee> createMockEmployees() {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "Nguyen Minh Anh", "Dao tao", 12000));
        employees.add(new Employee(2, "Tran Bao Chau", "Dao tao", 9500));
        employees.add(new Employee(3, "Le Quoc Dat", "Dao tao", 15000));
        return employees;
    }
}
