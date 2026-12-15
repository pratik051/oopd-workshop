package task12;

public interface B {
    default void show() {
        System.out.println("Default show() from interface B");
    }
}
