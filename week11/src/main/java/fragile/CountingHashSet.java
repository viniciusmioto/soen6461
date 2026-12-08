package fragile;

import java.util.Collection;
import java.util.HashSet;

public class CountingHashSet<E> extends HashSet<E> {
    int addCount;

    public CountingHashSet() {
        int count = 0;
    }

    @Override
    public boolean add(E e) {
        if (super.add(e)) {
            this.addCount++;
            return true;
        }
        return false;
    }

    @Override
    public boolean addAll(final Collection<? extends E> l) {
        if (super.addAll(l)) {
            this.addCount += l.size();
            return true;
        }
        return false;
    }

    public int getAddCount() {
        return this.addCount;
    }
}
