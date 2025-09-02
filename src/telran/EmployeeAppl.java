package telran;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import telran.employee.Employee;
import telran.employee.MethodsEmployee;

public class EmployeeAppl {

	public static void main(String[] args) {
		
		List<Employee> employees = new ArrayList<Employee>();
		employees.add(new Employee(1, "name1", "company1", 10900));
		employees.add(new Employee(2, "name2", "company2", 13600));
		employees.add(new Employee(3, "name61", "company6", 14530));
		employees.add(new Employee(4, "name4", "company4", 20370));
		employees.add(new Employee(5, "name5", "company5", 22000));
		employees.add(new Employee(6, "name62", "company6", 7000));
		employees.add(new Employee(7, "name3", "company3", 16000));
		employees.add(new Employee(8, "name63", "company6", 11900));

		MethodsEmployee.displayAverageMinMaxSalary(employees);
		MethodsEmployee.displayAverageSalary(employees, "company6");
		MethodsEmployee.displayEmployeesAvgSalary(employees);
		
		
		int[] ar = {-9,0,5,6,7,89,10020};
		displayShuffledArray(ar);
		
		int min = 1;
		int max = 49;
		int numberDigits = 7;
		sportLoto(min, max, numberDigits);
				
				
	}

	private static void sportLoto(int min, int max, int numberDigits) {
		
		Random rnd = new Random();
		
		int[] arr = IntStream.generate(() -> rnd.nextInt(min, max)).distinct().limit(numberDigits).toArray();
		System.out.println(Arrays.toString(arr));
		
	}

	private static void displayShuffledArray(int[] ar) {
		
		List<Integer> list = Arrays.stream(ar).boxed().collect(Collectors.toList());
		Collections.shuffle(list);
		System.out.println(list);
		
	}

	
	
	
	
	
	
	
	
	
	
	
	
}
