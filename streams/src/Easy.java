import java.util.Collection;
import java.util.Comparator;
import java.util.List;

public class Easy {
    static void main() {

        // average of numbers in a list
        List<Integer> integers = List.of(-5, 2, 3, 8, 7, 9, 10);
        System.out.println(integers.stream().mapToInt(Integer::intValue).average().orElse(0));

        // sort list of integers in asc and desc
        System.out.println(integers.stream().sorted().toList());
        System.out.println(integers.stream().sorted(Comparator.reverseOrder()).toList());

        // check if all elements are positive or not
        System.out.println(integers.stream().allMatch(x -> x >= 0));

        // check if any number is divisible by 3
        System.out.println(integers.stream().anyMatch(x -> x % 3 == 0));

        // flatten list of lists
        List<List<Integer>> lists = List.of(
                List.of(1, 2, 3),
                List.of(4, 5, 6)
        );
        System.out.println(lists.stream().flatMap(List::stream).toList());

        // find first non empty string in a list
        List<String> strings = List.of("", "", "Nil");
        System.out.println(strings.stream().filter(elem -> !elem.isEmpty()).findFirst().get());

        // find second highest number in list
        System.out.println(integers.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().get());
    }
}
