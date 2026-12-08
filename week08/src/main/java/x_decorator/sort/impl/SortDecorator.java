package x_decorator.sort.impl;

import x_decorator.sort.ISort;
import x_decorator.sort.ISortObserver;

import java.util.List;

public abstract class SortDecorator<E extends Comparable<E>> implements ISort<E> {
    private final ISort<E> decoratedSortAlgorithm;

    public SortDecorator(final ISort<E> aSortAlgorithm) {
        this.decoratedSortAlgorithm = aSortAlgorithm;
    }

    @Override
    public final void addObserver(final ISortObserver<E> anObserver) {
        this.decoratedSortAlgorithm.addObserver(anObserver);
    }

    protected final ISort<E> getDecoratedSortAlgorithm() {
        return this.decoratedSortAlgorithm;
    }

    @Override
    public abstract List<E> sort(final List<E> aList);

}
