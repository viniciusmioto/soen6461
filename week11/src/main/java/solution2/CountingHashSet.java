package solution2;

import manifold.ext.delegation.rt.api.link;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public class CountingHashSet<E> implements Set<E> {
    @link
    HashSet<E> s;
    int addCount;

    public CountingHashSet() {
        this.s = new HashSet<E>();
        this.addCount = 0;
        System.out.println("Using Manifold!");
    }

    @Override
    public boolean add(final E e) {
        if (this.s.add(e)) {
            this.addCount++;
            return true;
        }
        return false;
    }

    @Override
    public boolean addAll(final Collection<? extends E> c) {
        if (this.s.addAll(c)) {
            this.addCount += c.size();
            return true;
        }
        return false;
    }

    public int getAddCount() {
        return this.addCount;
    }
}
