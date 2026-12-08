package observer.sort;

import observer.sort.observer.ComparisonEvent;
import observer.sort.observer.SwapEvent;

public interface ISortObserver<E extends Comparable<E>> {
    void valuesCompared(final ComparisonEvent<E> comparisonEvent);

    void valuesSwapped(final SwapEvent<E> swapEvent);
}
