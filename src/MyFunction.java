@FunctionalInterface
public interface MyFunction<T, P> {
    P apply(T value);
}
