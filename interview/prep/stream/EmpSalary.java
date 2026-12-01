package interview.prep.stream;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

record Employee(String name, String dept, double salary, int age) {
}

public class EmpSalary {

	public static void main(String[] args) {
		List<Employee> emps = List.of(new Employee("Asha", "IT", 90000, 30), new Employee("Ravi", "IT", 75000, 26),
				new Employee("Meena", "HR", 60000, 35), new Employee("Karthik", "HR", 65000, 40),
				new Employee("Divya", "Finance", 80000, 29));

		emps.stream().filter(a -> a.salary() > 70000).map(a -> a.name()).sorted(Comparator.reverseOrder())
				.collect(Collectors.toList()).forEach(System.out::println);

		emps.stream().filter(a -> a.salary() > 70000).map(a -> a.name()).sorted(Comparator.reverseOrder())
				.collect(Collectors.toList()).forEach(System.out::println);

		emps.stream().collect(Collectors.groupingBy(Employee::dept))
				.forEach((dept, list) -> System.out.println(dept + " | " + list));

		emps.stream().collect(Collectors.groupingBy(Employee::dept, Collectors.averagingDouble(Employee::salary)))
				.forEach((dept, salary) -> System.out.println(dept + " | " + salary));
	}
}
