import java.util.*;
import java.util.stream.Collectors;

public class sample {
    public static void main() {
        List<String> names1 = new ArrayList<>();
                List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Eve", "Frank");
        Optional<String> shortest = names.stream()
                .min(Comparator.comparingInt(String::length));
        Optional<String> longest = names.stream()
                .max(Comparator.comparingInt(String::length));
        System.out.println("Shortest Name: " + shortest.orElse("None"));
        System.out.println("Longest Name: " + longest.orElse("None"));
        String s= "We use automation";
        List<String> li= Arrays.asList(s.split(" "));
        li= li.stream().map(s1 -> new StringBuilder(s1).reverse()).map(String::new).collect(Collectors.toList());
        System.out.println(li);

    }
}
