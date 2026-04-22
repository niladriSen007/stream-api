import java.util.List;

public class SuperEasy {
    public static void main(String[] args) {
        List<Integer> list = List.of(1, 2, 3, 4);
        // Find even numbers in a list
        list.stream().filter(num -> num % 2 == 0).forEach(System.out::println);

        System.out.println("--------------------");

        // converts numbers to their suqares
        list.stream().map(elem -> elem * elem).forEach(System.out::println);

        System.out.println("--------------------");

        // squaes even numbers from list
        list.stream().filter(elem -> elem % 2 == 0).map(elem -> elem * elem).forEach(System.out::println);

        System.out.println("--------------------");

        // find first number greater than 1 in a list
        // The line `list.stream().filter(elem -> elem > 1).toList().getFirst();` is
        // attempting to find the first number greater than 1 in the list. However,
        // there is a mistake in the code. The `toList()` method does not exist in the
        // Stream API in Java.
        int[] elementArray = list.stream().filter(elem -> elem > 1).mapToInt(Integer::intValue).toArray();
        System.out.println(elementArray[0]);
        Integer number = list.stream().filter(elem -> elem > 1).sorted().findFirst().get();
        System.out.println(number);

        System.out.println("--------------------");

        // count how many numbers greater than 2
        // The line `list.stream().filter(elem -> elem > 2).count();` is counting the
        // number of elements in the list that are greater than 2.
        System.out.println(list.stream().filter(elem -> elem > 2).count());

        System.out.println("--------------------");

        // find the sum & product of all numbers in a list
        System.out.println(list.stream().mapToInt(Integer::intValue).sum());
        System.out.println(list.stream().mapToInt(Integer::intValue).reduce(1, (a, b) -> a * b));

        System.out.println("--------------------");

        // find sum of even numbers in a list
        System.out.println(list.stream().filter(elem -> elem % 2 == 0).mapToInt(Integer::intValue).sum());
        System.out.println(list.stream().filter(elem -> elem % 2 == 0).mapToInt(elem -> Integer.valueOf(elem)).sum());

        System.out.println("---------find the max number in the list-----------");
        // find the max number in the list
        System.out.println(list.stream().max((a, b) -> a - b).get());
        System.out.println(list.stream().reduce(Integer::max).get());

        System.out.println("---------sum of squares of even numbers in a list-----------");
        // sum of squares of even numbers in a list
        System.out.println(
                list.stream().filter(elem -> elem % 2 == 0).map(elem -> elem * elem).mapToInt(Integer::intValue).sum());
    }
}
