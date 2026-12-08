package b_extension_object.sort;

public interface ISortExtension {
    <E extends Comparable<E>> void setExtendedSort(final ISort<E> anExtendedSort);
}
