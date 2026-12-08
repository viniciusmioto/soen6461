package b_extension_object.client;

import b_extension_object.sort.ISort;
import b_extension_object.sort.ISortIterator;
import b_extension_object.sort.ITypeOfSort;
import b_extension_object.sort.impl.CountingExtension;
import b_extension_object.sort.impl.Factory;

import java.util.Arrays;
import java.util.List;

public class Client {
    static void main(final String[] args) {
        final List<String> l = Arrays.asList(new String[]{
                "Rick Deckard", "Roy Batty", "Harry Bryant", "Hannibal Chew", "Gaff",
                "Holden", "Leon Kowalski", "Taffey Lewis", "Pris", "Rachael",
                "J.F. Sebastian", "Dr. Eldon Tyrell", "Zhora", "Hodge", "Mary"});

        final ITypeOfSort<String> t2 = Factory.getInstance().getInternalSortAlgorithms();
        t2.addExtension("Statistics", CountingExtension.class);
        t2.sort(l);
        final ISortIterator<String> iterator = t2.getSortAlgorithms();
        while (iterator.hasNext()) {
            final ISort<String> sort = iterator.getNext();
            final CountingExtension countingExtension = (CountingExtension) sort.getExtension("Statistics");
            System.out.println(countingExtension.getCounts());
        }
    }
}
