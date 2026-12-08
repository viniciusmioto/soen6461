package b_extension_object.sort.impl;

import b_extension_object.client.CountingObserver;
import b_extension_object.sort.ISort;
import b_extension_object.sort.ISortExtension;
import b_extension_object.sort.ISortObserver;

public class CountingExtension implements ISortExtension {
    private ISort extendedSort;
    private CountingObserver<?> countingObserver;

    @Override
    public <E extends Comparable<E>> void setExtendedSort(final ISort<E> anExtensionSort) {
        this.extendedSort = anExtensionSort;
        this.countingObserver = new CountingObserver<E>("Statistics");
        this.extendedSort.addObserver((ISortObserver) this.countingObserver);
    }

    public String getCounts() {
        final StringBuilder builder = new StringBuilder();
        builder.append(this.extendedSort.getClass().getSimpleName());
        builder.append("\tComparisons:\t ");
        builder.append(this.countingObserver.getNumberOfComparisons());
        builder.append("\n\t\tSwaps\t: ");
        builder.append(this.countingObserver.getNumberOfSwaps());
        return builder.toString();
    }
}
