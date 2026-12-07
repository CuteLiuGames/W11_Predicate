import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        Predicate<String> predicate = t -> t.startsWith("Geek");
        Predicate<String> second = t -> t.length() == 8;
        Predicate<String> third = t -> t.length() == 4;

        System.out.println(predicate.and(second).test("Geek1234"));

        System.out.println(predicate.or(third).test("Geek1234"));

        System.out.println(predicate.negate().test("Geek1234"));
    }
}