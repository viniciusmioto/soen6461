class Parent {
    void hello() {
        name();                      // this.name()
    }

    void name() {
        System.out.println("Parent");
    }
}

class Child extends Parent {
    @Override
    void hello() {
        super.hello();               // run Parent's hello, `this` is still the Child
    }

    @Override
    void name() {
        System.out.println("Child");
    }
}

public class ParentChildExample {
    static void main() {
        new Child().hello();                 // prints "Child"
    }
}

