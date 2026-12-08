package a_template_method.sort;

import a_template_method.sort.observer.ComparisonEvent;
import a_template_method.sort.observer.SwapEvent;

public interface ISortObserver<E extends Comparable<E>> {
    void valuesCompared(final ComparisonEvent<E> comparisonEvent);

    void valuesSwapped(final SwapEvent<E> swapEvent);
}
