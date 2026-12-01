package prep;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class CompareTwoFields {

	public static void main(String[] arg) {
		String pri = "Sales";
		String Sec = "Salary";
		// less -> -1 | equal -> 0 | high -> 1
		Comparator<Employee> comparator = new Comparator<>() {
			@Override
			public int compare(Employee a, Employee b) {
				int val = Integer.compare(a.getAge(), b.getAge());
				val = a.getCategory().compareTo(b.getCategory());

				if (val == 0) {
					return Double.compare(b.getSalary(), a.getSalary());
				}
				return val;
//				return a.getAge() > b.getAge() ? 1 : -1;
			}

		};
		List<Employee> employes = new ArrayList<>();
		employes.add(new Employee("Guru", 22, "Market", 40000d));
		employes.add(new Employee("Pra", 22, "Sales", 30000d));
		employes.add(new Employee("Leo", 22, "Sales", 50000d));
		employes.add(new Employee("kash", 26, "Sales", 20000d));

		Iterator<Employee> it = employes.iterator();

		while (it.hasNext()) {
			System.out.println(it.next());
		}

		employes.stream().filter(a -> a.getCategory().equalsIgnoreCase(pri)).sorted(comparator)
				.forEach(System.out::println);

		// employes.stream().forEach(System.out::println);

	}
}
