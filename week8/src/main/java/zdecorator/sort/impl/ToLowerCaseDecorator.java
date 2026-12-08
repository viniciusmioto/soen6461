package zdecorator.sort.impl;

import zdecorator.sort.ISort;
import zdecorator.sort.SortDecorator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ToLowerCaseDecorator extends SortDecorator<String> {
    public ToLowerCaseDecorator(final ISort<String> aSortAlgorithm) {
        super(aSortAlgorithm);
    }

    @Override
    public List<String> sort(final List<String> aList) {
        final List<String> newList = new ArrayList<>();
        final Iterator<String> iterator = aList.iterator();
        while (iterator.hasNext()) {
            final String s = iterator.next();
            newList.add(s.toLowerCase());
        }
        return this.getDecoratedSortAlgorithm().sort(newList);
    }
}
