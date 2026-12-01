package prep;

public class Employee {

	private String name;
	private int age;
	private String category;
	private double salary;

	public Employee(String name, int age, String category, double salary) {
		this.name = name;
		this.age = age;
		this.category = category;
		this.salary = salary;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getCategory() {
		return category;
	}

	public double getSalary() {
		return salary;
	}

	@Override
	public String toString() {
		return "Employee{" + "name='" + name + '\'' + ", age=" + age + ", category='" + category + '\'' + ", salary="
				+ salary + '}';
	}
}