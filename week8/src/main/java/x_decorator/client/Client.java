package x_decorator.client;

import x_decorator.sort.ISort;
import x_decorator.sort.impl.Factory;
import x_decorator.sort.impl.ToLowerCaseDecorator;

import java.util.Arrays;
import java.util.List;

public class Client {
    static void main(final String[] args) {
        final List<String> l = Arrays.asList(new String[]{"Venus", "Earth", "Mars"});
        final SimpleObserver<String> observer = new SimpleObserver<String>();

        ISort<String> s = Factory.getInstance().getBubbleSortAlgorithm();

        s.addObserver(observer);
        System.out.println(s.sort(l));

        s = new ToLowerCaseDecorator(s);
        s.addObserver(observer);
        System.out.println(s.sort(l));
    }
}
