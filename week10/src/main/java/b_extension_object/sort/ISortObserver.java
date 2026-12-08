package b_extension_object.sort;

import b_extension_object.sort.observer.ComparisonEvent;
import b_extension_object.sort.observer.SwapEvent;

public interface ISortObserver<E extends Comparable<E>> {
    void valuesCompared(final ComparisonEvent<E> comparisonEvent);

    void valuesSwapped(final SwapEvent<E> swapEvent);
}
