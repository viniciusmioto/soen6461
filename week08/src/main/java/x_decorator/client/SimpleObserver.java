package x_decorator.client;

import x_decorator.sort.ISortObserver;
import x_decorator.sort.observer.ComparisonEvent;
import x_decorator.sort.observer.SwapEvent;

// ConcreteObserver used on slide 37 (its code is not shown): prints every event it receives.
// It lives on the client side: the sort algorithms (subjects) only know the ISortObserver interface.
public class SimpleObserver<E extends Comparable<E>> implements ISortObserver<E> {
    @Override
    public void valuesCompared(final ComparisonEvent<E> comparisonEvent) {
        System.out.println(comparisonEvent);
    }

    @Override
    public void valuesSwapped(final SwapEvent<E> swapEvent) {
        System.out.println(swapEvent);
    }
}
