import java.util.*;

class Employee implements Comparable<Employee>
 {
    int id;
    String name;
    double salary;


    Employee(int id, String name, double salary)

 {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

        @Override
    public int compareTo(Employee other)
 {
        return Double.compare(this.salary, other.salary);
    }

    @Override
    public String toString()
 {
        return "ID: " + id + ", Name: " + name + ", Salary: " + salary;
    }
}


class NameComparator implements Comparator<Employee>
 {
    @Override
    public int compare(Employee e1, Employee e2)
 {
        return e1.name.compareTo(e2.name);
    }
}

public class ComparableComparatorExample 
{
    public static void main(String[] args)
 {

        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "Ravi", 50000));
        employees.add(new Employee(102, "Anjali", 60000));
        employees.add(new Employee(103, "Kiran", 45000));
        employees.add(new Employee(104, "Meena", 70000));
        employees.add(new Employee(105, "Suresh", 55000));


        Collections.sort(employees);
        System.out.println("Employees sorted by Salary (Comparable):");
        for (Employee e : employees)
 {
            System.out.println(e);
        }


        Collections.sort(employees, new NameComparator());
        System.out.println("\nEmployees sorted by Name (Comparator):");
        for (Employee e : employees) 
{
            System.out.println(e);
        }
    }
}
