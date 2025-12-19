import com.home.javabasics.models.Employee;
import com.home.javabasics.services.EmployeeService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        EmployeeService employeeService = new EmployeeService();

        Employee employee1 = employeeService.getEmployeeByType("FTE");
        process(employee1);

        Employee employee2 = employeeService.getEmployeeByType("PTE");
        process(employee2);
    }

    public static void process(Employee employee){
        employee.calculateSalary();
        System.out.println(employee);
    }
}