package interview.concept;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.Set;

class Employee {
	private int id;
	private String name;
	private String dept;

	public Employee(int id, String name, String dept) {
		super();
		this.id = id;
		this.name = name;
		this.dept = dept;
	}

	public Employee(int id, String name) {
		super();
		this.id = id;
		this.name = name;
		this.dept = "IT";
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null || getClass() != o.getClass())
			return false; // null or different type
		Employee other = (Employee) o;
		return id == other.id && name == other.name; // our definition: same id && name = same employee
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, name); // built only from the field(s) used in equals()
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDept() {
		return dept;
	}

	public void setDept(String dept) {
		this.dept = dept;
	}

}

public class HashMapConcept {

	public static void main(String[] args) {
		Employee e1 = new Employee(101, "Guru", "IT");
		Employee e2 = new Employee(101, "Guru", "IT");
		Employee e3 = e1;

		System.out.println(e1.equals(e2));
		System.out.println(e1.equals(e3));
		System.out.println(e1.hashCode() == e2.hashCode());
		System.out.println(e1.hashCode());
		System.out.println(e2.hashCode());
		System.out.println(e1 == e2);
		System.out.println(e1 == e3);

		System.out.println("----------------------------");
		Map<Integer, Employee> empMap = new HashMap<>();

		empMap.put(101, new Employee(101, "Guru"));
		empMap.put(101, new Employee(101, "Leo"));
		empMap.put(102, new Employee(102, "Guru"));

		System.out.println(empMap.containsKey(101));
		System.out.println(empMap.containsValue(new Employee(101, "Leo")));

		Collection<Employee> values = empMap.values();
		Set<Integer> keys = empMap.keySet();
		System.out.println(values);
		System.out.println(keys);
		for (Entry<Integer, Employee> emp : empMap.entrySet()) {
			System.out.println(emp.getKey() + " || " + emp.getValue().getName());
		}

	}
}
