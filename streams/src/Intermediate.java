import utils.Employee;
import utils.Person;

import java.util.Comparator;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Intermediate {
    static void main() {

        Employee e1 = new Employee(1, "John", "HR", 10);
        Employee e2 = new Employee(2, "Nil", "IT", 20);
        Employee e3 = new Employee(3, "Raj", "MANAGEMENT", 30);
        Employee e4 = new Employee(4, "Rahul", "HR", 40);
        Employee e5 = new Employee(5, "Rivu", "MANAGEMENT", 50);

        Person p1 = new Person("John", 10);
        Person p2 = new Person("Jane", 20);
        Person p3 = new Person("Jane", 30);
        Person p4 = new Person("Jane", 40);
        Person p5 = new Person("Jane", 50);

        List<Employee> employees = List.of(e1, e2, e3, e4, e5);
        List<Person> persons = List.of(p1, p2, p3, p4, p5);
        List<Integer> integers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 7, 7, 7, 8, 8, 8, 9);


        // sort list of employees by salary
        System.out.println(employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).toList());

        // average age of a list of persons
        System.out.println(persons.stream().mapToInt(Person::getAge).average().orElse(0));

        // group employees by department
        System.out.println(employees.stream().collect(
                Collectors.groupingBy(
                        Employee::getDepartment
                )
        ));

        // employee count by department
        System.out.println(employees.stream().collect(
                Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.counting()
                )
        ));

        // avg salary by department
        System.out.println(employees.stream().collect(
                Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)
                )
        ));

        // highest salary by department
        System.out.println(employees.stream().collect(
                Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.maxBy(Comparator.comparing(Employee::getSalary))
                )
        ));

        // department wise total salary
        System.out.println(employees.stream().collect(
                Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.summingDouble(Employee::getSalary)
                )
        ));


        // partition numbers in even and odd list
        System.out.println(integers.stream().distinct().collect(Collectors.partitioningBy(i -> i % 2 == 0, Collectors.counting())));
        System.out.println(integers.stream().distinct().collect(Collectors.groupingBy(i -> i % 2 == 0 ? "Even" : "Odd")));
        System.out.println(integers.stream().distinct().collect(Collectors.groupingBy(i -> i % 2 == 0 ? "Even" : "Odd", Collectors.counting())));

        // count occurances of each element in a list
        System.out.println(integers.stream().collect(
                Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                )
        ));

        // find departments having more than 2 employee
        System.out.println(employees.stream().collect(
                        Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.counting()
                        )
                ).entrySet().stream().filter(e -> e.getValue() > 1).toList()
        );

        // find department having highest average salary
        System.out.println(employees.stream().collect(
                        Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.averagingDouble(Employee::getSalary)
                        )
                ).entrySet().stream()
//                .sorted((a,b) -> b.getValue().intValue() - a.getValue().intValue()).findFirst().get());
                .max(Map.Entry.comparingByValue()).get());


        // find most frequent character in a string
        String s = "aaaaaabbbbbbbbbbbbbbbbbbccccccccccccccccccccccccccccc";
        System.out.println(s.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(
                Function.identity(), Collectors.counting()
        )).entrySet().stream().max(Map.Entry.comparingByValue()).get());

        // find first non repeating character in a string
        String s1 = "abccdeeafg";
        System.out.println(s1.chars().mapToObj(c->(char) c).collect(
                Collectors.groupingBy(
                        Function.identity(),
//                        LinkedHashMap::new,
                       () -> new LinkedHashMap<>(),
                        Collectors.counting()
                )
        ).entrySet().stream().filter(elem -> elem.getValue() == 1).findFirst().get().getKey());

    }
}
