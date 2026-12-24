@FunctionalInterface
public interface Combiner<T> {
    T combine(T first, T second); // получает два элемента и объединяет в одно
}
