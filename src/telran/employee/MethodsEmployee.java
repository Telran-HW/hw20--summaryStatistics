package telran.employee;

import java.util.ArrayList;
import java.util.IntSummaryStatistics;
import java.util.List;

public class MethodsEmployee {

//	employees.add(new Employee(1, "name1", "company1", 10900));
//	employees.add(new Employee(2, "name2", "company2", 13600));
//	employees.add(new Employee(3, "name3", "company3", 14530));
//	employees.add(new Employee(4, "name4", "company4", 20370));
//	employees.add(new Employee(5, "name5", "company5", 22000));
//	employees.add(new Employee(6, "name6", "company6", 7000));

	public static void displayAverageMinMaxSalary(List<Employee> employees) {

		IntSummaryStatistics stats = employees.stream().mapToInt(e -> e.salary).summaryStatistics();

		System.out.println("Average of salary = " + stats.getAverage());
		System.out.println("Minimal of salary = " + stats.getMin());
		System.out.println("Maximal of salary = " + stats.getMax());

	}

	public static void displayAverageSalary(List<Employee> employees, String company) {

		double salaryAvg = employees.stream().mapMultiToDouble((employee, consumer) -> {
			if (employee.company.equals(company))
				consumer.accept(employee.salary);
		}).average().getAsDouble();

		System.out.println(salaryAvg);

	}

	public static void displayEmployeesAvgSalary(List<Employee> employees) {

		double avg = employees.stream().mapToInt(e -> e.salary).average().getAsDouble();

		employees.stream().mapMulti((employee, consumer) -> {
			if (employee.salary > avg)
				consumer.accept(new EmployeeNameSalary(employee.name, employee.salary));
		}).toList().forEach(System.out::println);

	}

}
