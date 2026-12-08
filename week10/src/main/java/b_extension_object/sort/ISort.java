package b_extension_object.sort;

import java.util.List;

public interface ISort<E extends Comparable<E>> {
    List<E> sort(final List<E> aList);

    void addObserver(final ISortObserver<E> anObserver);

    void addExtension(final String anExtensionName, final Class<? extends ISortExtension> anExtensionClass);

    ISortExtension getExtension(final String anExtensionName);

    void removeExtension(final String anExtensionName);
}
