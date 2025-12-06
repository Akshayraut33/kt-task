import java.util.*;
import java.util.stream.*;

public class StreamExample {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(10, 5, 20, 30, 15);

        // 1️⃣ filter() → keep only elements greater than 15
        List<Integer> filtered =
                list.stream()
                    .filter(n -> n > 15)
                    .toList();

        // 2️⃣ map() → multiply each value by 2
        List<Integer> mapped =
                list.stream()
                    .map(n -> n * 2)
                    .toList();

        // 3️⃣ sorted() → ascending sorting
        List<Integer> sorted =
                list.stream()
                    .sorted()
                    .toList();

        // 4️⃣ findFirst()
        Integer first =
                list.stream()
                    .findFirst()
                    .orElse(null);

        // 5️⃣ count()
        long count =
                list.stream()
                    .count();

        // 6️⃣ forEach()
        System.out.println("forEach output:");
        list.stream().forEach(n -> System.out.println(n));

        System.out.println("\nFiltered (>15): " + filtered);
        System.out.println("Mapped (x2): " + mapped);
        System.out.println("Sorted: " + sorted);
        System.out.println("First Element: " + first);
        System.out.println("Count: " + count);
    }
}
