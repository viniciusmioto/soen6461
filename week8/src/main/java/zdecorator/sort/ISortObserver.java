package zdecorator.sort;

import zdecorator.sort.observer.ComparisonEvent;
import zdecorator.sort.observer.SwapEvent;

public interface ISortObserver<E extends Comparable<E>> {
    void valuesCompared(final ComparisonEvent<E> comparisonEvent);

    void valuesSwapped(final SwapEvent<E> swapEvent);
}
