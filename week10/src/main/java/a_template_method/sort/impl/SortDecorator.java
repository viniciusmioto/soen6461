package a_template_method.sort.impl;

import a_template_method.sort.ISort;
import a_template_method.sort.ISortObserver;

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


    protected List<E> preProcessInput(final List<E> aList) {
        return aList;
    }

    protected List<E> postProcessOutput(final List<E> sortedList) {
        return sortedList;
    }

    @Override
    public final List<E> sort(final List<E> aList) {
        final List<E> preList = this.preProcessInput(aList);
        final List<E> sortedList = this.decoratedSortAlgorithm.sort(preList);
        final List<E> postList = this.postProcessOutput(sortedList);
        return postList;
    }

}
