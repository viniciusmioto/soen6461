package b_extension_object.sort.impl;

import b_extension_object.sort.ISort;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class EncryptAfterSortingDecorator extends SortDecorator<String> {
    public EncryptAfterSortingDecorator(final ISort<String> aSortAlgorithm) {
        super(aSortAlgorithm);
    }

    @Override
    public List<String> postProcessOutput(final List<String> sortedList) {
        final List<String> newList = new ArrayList<>();
        final Iterator<String> iterator = sortedList.iterator();
        while (iterator.hasNext()) {
            final String s = iterator.next();
            newList.add(String.valueOf(s.hashCode()));
        }
        return newList;
    }
}
