package z_template_method.sort;

import z_template_method.sort.observer.ComparisonEvent;
import z_template_method.sort.observer.SwapEvent;

public interface ISortObserver<E extends Comparable<E>> {
    void valuesCompared(final ComparisonEvent<E> comparisonEvent);

    void valuesSwapped(final SwapEvent<E> swapEvent);
}
