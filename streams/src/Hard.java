import utils.Employee;
import utils.Transaction;
import utils.WorkRecord;

import java.time.LocalDate;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Hard {
    static void main() {

        Employee e1 = new Employee(1, "John", "HR", 10);
        Employee e2 = new Employee(2, "Nil", "IT", 20);
        Employee e3 = new Employee(3, "Raj", "MANAGEMENT", 30);
        Employee e4 = new Employee(4, "Rahul", "HR", 40);
        Employee e5 = new Employee(5, "Rivu", "MANAGEMENT", 50);

        List<Employee> employees = List.of(e1, e2, e3, e4, e5);

        List<Transaction> transactions = Arrays.asList(
                new Transaction("T1", LocalDate.of(2024, 1, 1), 300),
                new Transaction("T2", LocalDate.of(2024, 1, 1), 200),
                new Transaction("T3", LocalDate.of(2024, 1, 2), 500),
                new Transaction("T4", LocalDate.of(2024, 1, 2), 300),
                new Transaction("T5", LocalDate.of(2024, 1, 3), 100)
        );

        List<WorkRecord> records = List.of(
                new WorkRecord("John", "IT"),
                new WorkRecord("John", "Finance"),
                new WorkRecord("John", "HR"),
                new WorkRecord("Alice", "IT"),
                new WorkRecord("Alice", "HR"),
                new WorkRecord("Bob", "Finance"),
                new WorkRecord("David", "IT"),
                new WorkRecord("David", "Finance"),
                new WorkRecord("David", "HR"),
                new WorkRecord("David", "Admin")
        );


        // find the most common first letter among all employee names
        System.out.println(employees.stream().map(elem -> elem.getName().charAt(0)).collect(
                Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                )
        ).entrySet().stream().max(Map.Entry.comparingByValue()).get());

        // from a list of integers compute the average of every 3 elements
        // later


        // find the longest word in a sentence ignoring case and punctuation
        String sentence = "The quick, brown fox jumped over the lazy dog!";
        System.out.println(Arrays.stream(sentence.toLowerCase().replaceAll("[^a-z\\s]", "").split("\\s+")).collect(
                Collectors.toMap(
                        Function.identity(),
                        String::length,
                        (existing, replacement) -> existing,
                        LinkedHashMap::new
                )
        ).entrySet().stream().max(Map.Entry.comparingByValue()).get());

        System.out.println(Arrays.stream
                (sentence.toLowerCase().replaceAll("[^a-z\\s]", "").split("\\s+")).max(Comparator.comparing(String::length)).get());

        // top 3 frequent words in paragraph
        String paragraph = "Java is great great is. Java is object oriented. Java streams are powerful, and Java is fun!";
        System.out.println(Arrays.stream(paragraph.toLowerCase().replaceAll("[^a-z\\s]", "").split("\\s+"))
                .collect(
                        Collectors.groupingBy(
                                Function.identity(),
                                LinkedHashMap::new,
                                Collectors.counting()
                        )
                ).entrySet().stream()
                .sorted((a, b) -> b.getValue().intValue() - a.getValue().intValue()).limit(3).toList()
        );

        // reverse each word in sentence - VERY HARD
        String s3 = "Java streams are powerful";
        System.out.println(Arrays.stream(s3.replaceAll("[^a-zA-Z\\s]", "").split("\\s+")).map(
                elem -> Arrays.stream(elem.split("")).reduce("", (c, rev) -> rev + c)
        ).collect(Collectors.joining(" ")));

        String rev = "Java";
        System.out.println(Arrays.stream(rev.split("")).reduce((c, r) -> r + c).stream().collect(Collectors.joining(" ")));

        // from the list of transactions find the day with highest transaction
        System.out.println(transactions.stream().collect(
                Collectors.groupingBy(
                        Transaction::getDate,
                        Collectors.summingDouble(Transaction::getAmount)
                )
        ).entrySet().stream().max(Map.Entry.comparingByValue()).get());

        // categorize employees based on their salary
        System.out.println(employees.stream().collect(
                Collectors.groupingBy(
                        emp -> getSalaryRange(emp.getSalary())
                )
        ));

        // group characters by uppercase,lowercase,digit,other
        List<Character> chars = Arrays.asList(
                'A', 'b', '3', 'Z', 'x', '#', '7', 'm', '@'
        );
        String s = "Ab3Zx#7m@";
        System.out.println(s.chars().mapToObj(c -> (char) c).collect(
                Collectors.groupingBy(
                        Hard::getCharCategory
                )
        ));

        // find all employees who have worked in 3+ departments
        System.out.println(records.stream().collect(
                Collectors.groupingBy(
                        WorkRecord::getEmployeeName,
                        Collectors.counting()
                )
        ).entrySet().stream().filter(e -> e.getValue() > 3).toList());

        // department wise n-th highest salary
        System.out.println(employees.stream().collect(
                Collectors.groupingBy(
                        Employee::getDepartment,
//                        Collectors.maxBy(Comparator.comparing(Employee::getSalary))
                        Collectors.mapping(
                                Employee::getSalary,
                                Collectors.collectingAndThen(
                                        Collectors.toSet(), // remove duplicates
                                        salaries -> salaries.stream()
                                                .sorted(Comparator.reverseOrder())
                                                .skip(1)
                                                .findFirst()
                                                .map(String::valueOf)
                                                .orElse("Not enough employee")
                                )
                        )
                )
        ));
    }

    static String getSalaryRange(Double salary) {
        if (salary <= 10) return "LOW";
        else if (salary <= 30) return "MEDIUM";
        else return "HIGH";
    }

    static String getCharCategory(char ch) {
        if (Character.isDigit(ch)) return "DIGIT";
        else if (Character.isUpperCase(ch)) return "UPPERCASE";
        else if (Character.isLowerCase(ch)) return "LOWERCASE";
        else return "OTHER";
    }
}
