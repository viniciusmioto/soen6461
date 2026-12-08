package a_template_method.client;

import a_template_method.sort.ISort;
import a_template_method.sort.impl.EncryptAfterSortingDecorator;
import a_template_method.sort.impl.Factory;

import java.util.Arrays;
import java.util.List;

public class Client {
    static void main(final String[] args) {
        final List<String> l = Arrays.asList(new String[]{"Venus", "Earth", "Mars"});
        final SimpleObserver<String> observer = new SimpleObserver<String>();

        ISort<String> s = Factory.getInstance().getBubbleSortAlgorithm();

//        s.addObserver(observer);
//        System.out.println(s.sort(l));
//
//        s = new ToLowerCaseDecorator(s);
//        s.addObserver(observer);
//        System.out.println(s.sort(l));

        s = new EncryptAfterSortingDecorator(s);
        s.addObserver(observer);
        System.out.println(s.sort(l));
    }
}
