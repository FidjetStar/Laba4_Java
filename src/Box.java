public class Box<T> {
    private T value;
    // Разместить объект в коробке
    public void put(T value) {
        if (this.value != null) {
            throw new IllegalStateException("Коробка не пуста!"); // исключение для неправильного состояния объекта
        }
        this.value = value;
    }
    // Извлечь объект из коробки
    public T get() {
        T result = this.value;
        this.value = null; // обнуляем ссылку, как требует задание
        return result;
    }
    // Проверка на заполненность
    public boolean isFull() {
        return this.value != null;
    }

    public Box() {
        this.value = null;
    }

    @Override
    public String toString() {
        if (isFull()) {
            return "Коробка[" + value + "]";
        }
        return "Коробка[пусто]";
    }
}
