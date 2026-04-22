import java.util.Arrays;
import java.util.List;
import java.util.stream.*;

void main() {
    // int type array to Integer type stream
    int[] arr = { 1, 2, 3, 4, 5 };
    IntStream stream = Arrays.stream(arr);
    Stream<Integer> boxed = Arrays.stream(arr).boxed();
    Integer[] array = Arrays.stream(arr).boxed().toArray(Integer[]::new);
    List<Integer> list = Arrays.stream(arr).boxed().toList();

    // List of Integer to array of int
    List<Integer> list2 = List.of(1, 2, 3, 4, 5);
    int[] intArray = list2.stream().mapToInt(Integer::intValue).toArray();
    Integer[] arr2 = { 1, 2, 3 };
    int[] arr3 = Arrays.stream(arr2).mapToInt(Integer::intValue).toArray();

    // nested list of strings to single list of strings
    List<List<String>> nested = List.of(
            List.of("A", "B"),
            List.of("C", "D"));
    List<String> list1 = nested.stream().flatMap(List::stream).toList();
    System.out.println(list1);

    List<Integer> list3 = List.of(1, 2, 3, 4, 5);
    list3.stream().takeWhile(x -> x < 4).forEach(System.out::println);
    list3.stream().dropWhile(x -> x < 4).forEach(System.out::print);

    System.out.println();

    // reduce function
    List<Integer> list4 = List.of(1, 2, 3, 4, 5);
    Integer reduce = list4.stream().reduce(0, Integer::sum);
    System.out.println(reduce);

}
