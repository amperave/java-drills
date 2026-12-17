package drills.week1;

import java.io.IOException;
import java.util.ArrayList;

public class Day1 {
    static void main() throws IOException {
        Font newFont = new Font("Dreami", "Serif", 2026);
        ArrayList<Integer> list = new ArrayList<>(3);
        list.add(0);
        list.add(1);
        list.add(2);
        IO.println(newFont.toString());
        IO.println(getFirst(list, 25));
        IO.println(getFirst(new ArrayList<>(0), 25));
        throwException();
    }

    public record Font(String name, String category, int year) {
    }

    public static <T> T getFirst(ArrayList<T> list, T defaultValue) {
        return !list.isEmpty() ? list.getFirst() : defaultValue;

    }

    public static void throwException() throws IOException {
        throw new IOException("You messed up!");
    }
}
