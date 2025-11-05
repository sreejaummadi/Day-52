package com.codegnan.utilstreams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ProcessingMethodCustomExample {

	public static void main(String[] args) {
		List<Employee>employee=Arrays.asList(
				new Employee(101,"Ravi",55000,"IT"),
		new Employee(102,"Priya",35000,"HR"),
		new Employee(103,"Arjun",45000,"Finance"),
		new Employee(104,"Deepa",65000,"IT"),
		new Employee(105,"Anil",75000,"Admin")
);
List<Employee>highEarner=employee.stream().filter(e->e.salary>40000).collect(Collectors.toList());
System.out.println("High Earners : "+highEarner);
List<Employee>itdepartment=employee.stream().filter(e->e.department.equalsIgnoreCase("IT")).collect(Collectors.toList());
System.out.println("Employees in IT Department : "+itdepartment);
System.out.println("Employees in IT Department : "+employee.stream().filter(e->e.department.equalsIgnoreCase("it")).count());
List<Employee>sortedEmployee=employee.stream().sorted(Comparator.comparingDouble(e->e.salary)).collect(Collectors.toList());
System.out.println("Sorted Order based on salary : "+sortedEmployee);
List<Employee>DesEmployee=employee.stream().sorted((e1,e2)->-Double.compare(e1.salary,e2.salary)).collect(Collectors.toList());
System.out.println("Descending Order based on salary : "+DesEmployee);


	}

}
