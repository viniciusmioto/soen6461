//import fragile.CountingHashSet;

//import solution1.CountingHashSet;

import solution2.CountingHashSet;

import java.util.Arrays;

public class Client {
    public static void main(final String[] args) {
        final CountingHashSet<String> s = new CountingHashSet<>();

        s.addAll(Arrays.asList("Rick Deckard", "Roy Batty", "Pris Stratton", "Zhora Salome", "Leon Kowalski", "Rachel"));
        s.remove("Leon Kowalski");
        s.remove("Zhora Salome");
        s.remove("Pris Stratton");
        s.remove("Roy Batty");

        s.add("Tyrell");

        System.out.println("Was expected 7, got " + s.getAddCount());

        for (String name : s) {       // uses s.iterator(), also forwarded
            System.out.println(name);
        }
    }
}
