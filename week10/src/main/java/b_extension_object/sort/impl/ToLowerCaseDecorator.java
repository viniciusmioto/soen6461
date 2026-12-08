package b_extension_object.sort.impl;

import b_extension_object.sort.ISort;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ToLowerCaseDecorator extends SortDecorator<String> {
    public ToLowerCaseDecorator(final ISort<String> aSortAlgorithm) {
        super(aSortAlgorithm);
    }

    @Override
    public List<String> preProcessInput(final List<String> aList) {
        final List<String> newList = new ArrayList<>();
        final Iterator<String> iterator = aList.iterator();
        while (iterator.hasNext()) {
            final String s = iterator.next();
            newList.add(s.toLowerCase());
        }
        return newList;
    }
}
