package com.example.demo.streams;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeStreamExample {

    public static void main(String[] args) {


        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(new Employee(101, "Doremon", 24, 51000));
        employeeList.add(new Employee(102, "Nobitha", 22, 32000));
        employeeList.add(new Employee(103, "Shinchan", 23, 47000));
        employeeList.add(new Employee(104, "Chota Bheem", 24, 90000));

        // sorting the list by salary

        List<Employee> sortedListUsingSalary = employeeList.stream().sorted(new Comparator<Employee>() {

            @Override
            public int compare(Employee o1, Employee o2) {
                return (int) (o1.getEmpSalary() - o2.getEmpSalary());
            }
        }).collect(Collectors.toList());

        System.out.println(sortedListUsingSalary);

        //lambda implementation
        employeeList.stream().sorted((Employee o1, Employee o2) -> (int)
                (o1.getEmpSalary() - o2.getEmpSalary())).collect(Collectors.toList()).forEach(System.out::println);


        employeeList.stream().sorted((Employee o1, Employee o2) -> (int)  (o2.getEmpSalary() - o1.getEmpSalary())).collect(Collectors.toList())
                .forEach(System.out::println);
        //using comparingLong()

        List<Employee> sortedListUsingComparingMethod =
        employeeList.stream().sorted(Comparator.comparingLong(Employee::getEmpSalary))
                .collect(Collectors.toList());
        System.out.println(sortedListUsingComparingMethod);

        //descending Order
        List<Employee> sortedListUsingComparingMethodDesc =
                employeeList.stream().sorted(Comparator.comparingLong(Employee::getEmpSalary).reversed())
                        .collect(Collectors.toList());
        List<Employee> so = employeeList.stream().sorted(Comparator.comparing(Employee::getEmpAge).reversed()).collect(Collectors.toList());
        System.out.println(so + " age of employess");
        System.out.println(sortedListUsingComparingMethodDesc);

        //sorting by age of employee

        List<Employee> sortedListUsingComparingIntMethodForAge =
                employeeList.stream().sorted(Comparator.comparingInt(Employee::getEmpAge))
                        .collect(Collectors.toList());
        System.out.println(sortedListUsingComparingIntMethodForAge);

        //descending order
        List<Employee> sortedListUsingComparingIntMethodForAgeDesc =
                employeeList.stream().sorted(Comparator.comparingInt(Employee::getEmpAge).reversed())
                        .collect(Collectors.toList());
        System.out.println(sortedListUsingComparingIntMethodForAgeDesc);

        // sorting using name

        List<Employee> sortedListUsingComparingMethodByName =
                employeeList.stream().sorted(Comparator.comparing(Employee::getEmpName))
                        .collect(Collectors.toList());
        System.out.println(sortedListUsingComparingMethodByName);

        //descending order
        List<Employee> sortedListUsingComparingMethodByNameDesc =
                employeeList.stream().sorted(Comparator.comparing(Employee::getEmpName).reversed())
                        .collect(Collectors.toList());
        System.out.println(sortedListUsingComparingMethodByNameDesc);



    }
}
