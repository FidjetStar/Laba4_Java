import java.util.*;
public class Main {
    // ====== МЕТОДЫ ИЗ ЗАДАНИЙ ======

    // 3.2.3 Начало отсчета
    public static void fillBox(Box<? super Point3D> box, double x, double y, double z) {
        //Не только Box<Point3D>, но и Box<Point2D> (родитель) или Box<Object> (самый общий предок),
        //потому что Point3D является наследником Point2D, а значит его можно положить в коробку, параметризованную супертипом.
        Point3D point = new Point3D(x, y, z);
        box.put(point);
    }

    // 3.3.1 Функция (map)
    public static <T, P> List<P> map(List<T> list, MyFunction<T, P> function) {
        List<P> result = new ArrayList<>();
        for (T item : list) {
            result.add(function.apply(item));
        }
        return result;
    }

    // 3.3.2 Фильтр (filter)
    public static <T> List<T> filter(List<T> list, Tester<T> t) {
        List<T> result = new ArrayList<>();
        for (T item : list) {
            if (t.test(item)) { // убираем значения которые не прошли проверку
                result.add(item);
            }
        }
        return result;
    }

    // 3.3.3 Сокращение (reduce)
    public static <T> T reduce(List<T> list, Combiner<T> combiner, T defaultValue) {
        if (list == null || list.isEmpty()) {
            return defaultValue; // если список пуст: вызывающий код ожидает значение того же типа T, а не «ничего».
        }
        T result = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            result = combiner.combine(result, list.get(i));
        }
        return result;
    }

    // 3.3.4 Коллекционирование (collect)
    public static <T, P> P collect(List<T> list, Supplier<P> creator, BiConsumer<P, T> accumulator) {
        P collection = creator.create();
        for (T item : list) {
            accumulator.accept(collection, item);
        }
        return collection;
    }
    // ====== ВСПОМОГАТЕЛЬНЫЙ ВВОД ======
    private static final Scanner scanner = new Scanner(System.in);
    private static int readChoice(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                int v = Integer.parseInt(line);
                if (v < min || v > max) {
                    System.out.println("Ошибка: введите число от " + min + " до " + max + ".");
                    continue;
                }
                return v;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число от " + min + " до " + max + ".");
            }
        }
    }
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число.");
            }
        }
    }
    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim().replace(',', '.');
            try {
                double v = Double.parseDouble(line);
                if (Double.isFinite(v)) return v;
                System.out.println("Число должно быть конечным.");
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число (например, 3.5).");
            }
        }
    }
    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = scanner.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println("Строка не может быть пустой.");
        }
    }
    private static List<Integer> readIntList() {
        while (true) {
            System.out.print("Введите числа через пробел (или 'пусто' для пустого списка): ");
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("пусто")) return new ArrayList<>();
            if (line.isEmpty()) {
                System.out.println("Введите хотя бы одно число или 'пусто'.");
                continue;
            }
            String[] parts = line.split("\\s+");
            List<Integer> list = new ArrayList<>();
            boolean ok = true;
            for (String p : parts) {
                try {
                    list.add(Integer.parseInt(p));
                } catch (NumberFormatException e) {
                    System.out.println("Ошибка: '" + p + "' не число. Попробуйте снова.");
                    ok = false;
                    break;
                }
            }
            if (ok) return list;
        }
    }
    private static List<String> readWordList() {
        while (true) {
            System.out.print("Введите слова через пробел (или 'пусто' для пустого списка): ");
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("пусто")) return new ArrayList<>();
            if (line.isEmpty()) {
                System.out.println("Введите хотя бы одно слово или 'пусто'.");
                continue;
            }
            return new ArrayList<>(Arrays.asList(line.split("\\s+")));
        }
    }
    private static List<int[]> readIntArrays() {
        while (true) {
            int n = readInt("Введите число массивов: ");
            if (n < 0) {
                System.out.println("Число не может быть отрицательным.");
                continue;
            }
            List<int[]> arrays = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                while (true) {
                    System.out.print("Массив " + (i + 1) + " (числа через пробел): ");
                    String arrLine = scanner.nextLine().trim();
                    if (arrLine.isEmpty()) {
                        System.out.println("Массив не может быть пустым.");
                        continue;
                    }
                    String[] parts = arrLine.split("\\s+");
                    int[] arr = new int[parts.length];
                    boolean arrOk = true;
                    for (int j = 0; j < parts.length; j++) {
                        try {
                            arr[j] = Integer.parseInt(parts[j]);
                        } catch (NumberFormatException e) {
                            System.out.println("Ошибка: '" + parts[j] + "' не число.");
                            arrOk = false;
                            break;
                        }
                    }
                    if (arrOk) {
                        arrays.add(arr);
                        break;
                    }
                }
            }
            return arrays;
        }
    }
    // ====== ГЛАВНОЕ МЕНЮ ======
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n========= ГЛАВНОЕ МЕНЮ =========");
            System.out.println("1. Сравнимое и Сравнимый студент");
            System.out.println("2. Начало отсчета (Коробка + Point3D)");
            System.out.println("3. Функция (map)");
            System.out.println("4. Фильтр (filter)");
            System.out.println("5. Сокращение (reduce)");
            System.out.println("6. Коллекционирование (collect)");
            System.out.println("0. Выход");
            int choice = readChoice("Выберите пункт: ", 0, 6);
            switch (choice) {
                case 1: menuComparable(); break;
                case 2: menuBox(); break;
                case 3: menuMap(); break;
                case 4: menuFilter(); break;
                case 5: menuReduce(); break;
                case 6: menuCollect(); break;
                case 0:
                    System.out.println("До свидания!");
                    return;
            }
        }
    }
    // ====== ПОДМЕНЮ 1: Comparable / range_grades ======
    private static void menuComparable() {
        while (true) {
            System.out.println("\n=== 1. Сравнимое / Студент ===");
            System.out.println("1. Пример ");
            System.out.println("2. Ручной ввод (сравнить двух студентов)");
            System.out.println("0. Назад");
            int c = readChoice("Выберите: ", 0, 2);
            switch (c) {
                case 1: exampleComparable(); break;
                case 2: manualComparable(); break;
                case 0: return;
            }
        }
    }
    private static void exampleComparable() {
        range_grades a = new range_grades("Анна");
        a.addGrade(5); a.addGrade(4); a.addGrade(5);
        range_grades b = new range_grades("Борис");
        b.addGrade(4); b.addGrade(4); b.addGrade(3);

        System.out.println(a);
        System.out.println("Средняя: " + a.getAverageGrade());
        System.out.println(b);
        System.out.println("Средняя: " + b.getAverageGrade());

        int r = a.compare(b);
        System.out.println("Результат сравнения: " + r);
        if (r > 0) System.out.println("Анна учится лучше.");
        else if (r < 0) System.out.println("Борис учится лучше.");
        else System.out.println("Средние оценки одинаковы.");
    }

    private static void manualComparable() {
        range_grades s1 = createStudentInteractive("Студент 1");
        range_grades s2 = createStudentInteractive("Студент 2");
        System.out.println(s1);
        System.out.println("Средняя: " + s1.getAverageGrade());
        System.out.println(s2);
        System.out.println("Средняя: " + s2.getAverageGrade());
        int r = s1.compare(s2);
        System.out.println("Результат сравнения: " + r);
        if (r > 0) System.out.println("Первый учится лучше.");
        else if (r < 0) System.out.println("Второй учится лучше.");
        else System.out.println("Средние одинаковы.");
    }

    private static range_grades createStudentInteractive(String label) {
        System.out.println(label);
        String name = readNonEmpty("Введите имя: ");
        range_grades s = new range_grades(name);
        int n = readChoice("Сколько оценок? (от 1 до 100): ", 1, 100);
        for (int i = 0; i < n; i++) {
            while (true) {
                int g = readChoice("Оценка " + (i + 1) + " (2-5): ", 2, 5);
                try {
                    s.addGrade(g);
                    break;
                } catch (RuntimeException e) {
                    System.out.println("Ошибка: " + e.getMessage());
                }
            }
        }
        return s;
    }

    // ====== ПОДМЕНЮ 2: Box + Point3D ======
    private static void menuBox() {
        while (true) {
            System.out.println("\n=== 2. Коробка + Point3D ===");
            System.out.println("1. Пример ");
            System.out.println("2. Ручной ввод (координаты точки)");
            System.out.println("0. Назад");
            int c = readChoice("Выберите: ", 0, 2);
            switch (c) {
                case 1: exampleBox(); break;
                case 2: manualBox(); break;
                case 0: return;
            }
        }
    }

    private static void exampleBox() {
        Box<Point3D> b1 = new Box<>();
        fillBox(b1, 1.5, 2.5, 3.5);
        System.out.println("Box<Point3D>: " + b1);

        Box<Point2D> b2 = new Box<>();
        fillBox(b2, 4.0, 5.0, 6.0);
        System.out.println("Box<Point2D>: " + b2);

        Box<Object> b3 = new Box<>();
        fillBox(b3, 7.0, 8.0, 9.0);
        System.out.println("Box<Object>: " + b3);
    }

    private static void manualBox() {
        double x = readDouble("Введите x: ");
        double y = readDouble("Введите y: ");
        double z = readDouble("Введите z: ");

        Box<Point3D> b1 = new Box<>();
        fillBox(b1, x, y, z);
        System.out.println("Box<Point3D>: " + b1);

        Box<Point2D> b2 = new Box<>();
        fillBox(b2, x, y, z);
        System.out.println("Box<Point2D>: " + b2);

        Box<Object> b3 = new Box<>();
        fillBox(b3, x, y, z);
        System.out.println("Box<Object>: " + b3);
    }

    // ====== ПОДМЕНЮ 3: map ======
    private static void menuMap() {
        while (true) {
            System.out.println("\n=== 3. Функция (MyFunction/map) ===");
            System.out.println("1. Примеры (все три)");
            System.out.println("2. Ручной ввод");
            System.out.println("0. Назад");
            int c = readChoice("Выберите: ", 0, 2);
            switch (c) {
                case 1: exampleMap(); break;
                case 2: manualMap(); break;
                case 0: return;
            }
        }
    }

    private static void exampleMap() {
        // 1) Строки -> длины
        List<String> words = List.of("qwerty", "asdfg", "zx");
        List<Integer> lengths = map(words, new MyFunction<String, Integer>() {
            @Override
            public Integer apply(String value) {
                return value.length();
            }
        });
        System.out.println("1) Строки -> длины: " + lengths);

        // 2) Числа -> модуль
        List<Integer> numbers = List.of(1, -3, 7);
        List<Integer> absolutes = map(numbers, new MyFunction<Integer, Integer>() {
            @Override
            public Integer apply(Integer value) {
                return Math.abs(value);
            }
        });
        System.out.println("2) Числа -> модуль: " + absolutes);

        // 3) Массивы -> максимумы
        List<int[]> arrays = List.of(new int[]{1, 5, 3}, new int[]{10, 2, 8}, new int[]{4, 4, 4});
        List<Integer> maxes = map(arrays, new MyFunction<int[], Integer>() {
            @Override
            public Integer apply(int[] arr) {
                int max = arr[0];
                for (int v : arr) {
                    if (v > max) max = v;
                }
                return max;
            }
        });
        System.out.println("3) Массивы -> максимумы: " + maxes);
    }

    private static void manualMap() {
        System.out.println("Что преобразовать?");
        System.out.println("1. Строки -> длины");
        System.out.println("2. Числа -> модуль");
        System.out.println("3. Массивы -> максимумы");
        int c = readChoice("Выберите: ", 1, 3);
        switch (c) {
            case 1: {
                List<String> words = readWordList();
                List<Integer> result = map(words, new MyFunction<String, Integer>() {
                    @Override
                    public Integer apply(String value) {
                        return value.length();
                    }
                });
                System.out.println("Результат: " + result);
                break;
            }
            case 2: {
                List<Integer> nums = readIntList();
                List<Integer> result = map(nums, new MyFunction<Integer, Integer>() {
                    @Override
                    public Integer apply(Integer value) {
                        return Math.abs(value);
                    }
                });
                System.out.println("Результат: " + result);
                break;
            }
            case 3: {
                List<int[]> arrays = readIntArrays();
                List<Integer> result = map(arrays, new MyFunction<int[], Integer>() {
                    @Override
                    public Integer apply(int[] arr) {
                        int max = arr[0];
                        for (int v : arr) {
                            if (v > max) max = v;
                        }
                        return max;
                    }
                });
                System.out.println("Результат: " + result);
                break;
            }
        }
    }

    // ====== ПОДМЕНЮ 4: filter ======
    private static void menuFilter() {
        while (true) {
            System.out.println("\n=== 4. Фильтр (Tester/filter) ===");
            System.out.println("1. Примеры (все три)");
            System.out.println("2. Ручной ввод");
            System.out.println("0. Назад");
            int c = readChoice("Выберите: ", 0, 2);
            switch (c) {
                case 1: exampleFilter(); break;
                case 2: manualFilter(); break;
                case 0: return;
            }
        }
    }

    private static void exampleFilter() {
        // 1) Слова длиной >= 3
        List<String> words = List.of("qwerty", "asdfg", "zx");
        List<String> longWords = filter(words, new Tester<String>() {
            @Override
            public boolean test(String value) {
                return value.length() >= 3;
            }
        });
        System.out.println("1) Слова длиной >= 3: " + longWords);

        // 2) Без положительных
        List<Integer> numbers = List.of(1, -3, 7);
        List<Integer> nonPositive = filter(numbers, new Tester<Integer>() {
            @Override
            public boolean test(Integer value) {
                return value <= 0;
            }
        });
        System.out.println("2) Без положительных: " + nonPositive);

        // 3) Массивы без положительных
        List<int[]> arrays = List.of(new int[]{-1, -5, -3}, new int[]{10, -2, 8}, new int[]{-4, -4, -4});
        List<int[]> res = filter(arrays, new Tester<int[]>() {
            @Override
            public boolean test(int[] arr) {
                for (int v : arr) {
                    if (v > 0) return false;
                }
                return true;
            }
        });
        System.out.println("3) Массивы без положительных:");
        for (int[] arr : res) {
            System.out.println(Arrays.toString(arr));
        }
    }

    private static void manualFilter() {
        System.out.println("Что фильтровать?");
        System.out.println("1. Строки длиной >= 3");
        System.out.println("2. Убрать положительные числа");
        System.out.println("3. Массивы без положительных");
        int c = readChoice("Выберите: ", 1, 3);
        switch (c) {
            case 1: {
                List<String> words = readWordList();
                List<String> result = filter(words, new Tester<String>() {
                    @Override
                    public boolean test(String value) {
                        return value.length() >= 3;
                    }
                });
                System.out.println("Результат: " + result);
                break;
            }
            case 2: {
                List<Integer> nums = readIntList();
                List<Integer> result = filter(nums, new Tester<Integer>() {
                    @Override
                    public boolean test(Integer value) {
                        return value <= 0;
                    }
                });
                System.out.println("Результат: " + result);
                break;
            }
            case 3: {
                List<int[]> arrays = readIntArrays();
                List<int[]> result = filter(arrays, new Tester<int[]>() {
                    @Override
                    public boolean test(int[] arr) {
                        for (int v : arr) {
                            if (v > 0) return false;
                        }
                        return true;
                    }
                });
                System.out.println("Результат:");
                if (result.isEmpty()) {
                    System.out.println("Нет массивов, удовлетворяющих условию.");
                } else {
                    for (int[] arr : result) {
                        System.out.println(Arrays.toString(arr));
                    }
                }
                break;
            }
        }
    }

    // ====== ПОДМЕНЮ 5: reduce ======
    private static void menuReduce() {
        while (true) {
            System.out.println("\n=== 5. Сокращение (reduce) ===");
            System.out.println("1. Примеры (все три)");
            System.out.println("2. Ручной ввод");
            System.out.println("0. Назад");
            int c = readChoice("Выберите: ", 0, 2);
            switch (c) {
                case 1: exampleReduce(); break;
                case 2: manualReduce(); break;
                case 0: return;
            }
        }
    }

    private static void exampleReduce() {
        // 1) Склеить строки
        List<String> words = List.of("qwerty", "asdfg", "zx");
        String joined = reduce(words, new Combiner<String>() {
            @Override
            public String combine(String first, String second) {
                return first + second;
            }
        }, "");
        System.out.println("1) Склеенная строка: " + joined);

        // 2) Сумма чисел
        List<Integer> numbers = List.of(1, -3, 7);
        Integer sum = reduce(numbers, new Combiner<Integer>() {
            @Override
            public Integer combine(Integer first, Integer second) {
                return first + second;
            }
        }, 0);
        System.out.println("2) Сумма: " + sum);

        // 3) Всего элементов во вложенных списках
        List<List<Integer>> lists = List.of(List.of(1, 2, 3), List.of(4, 5), List.of(6, 7, 8, 9));
        List<Integer> sizes = map(lists, new MyFunction<List<Integer>, Integer>() {
            @Override
            public Integer apply(List<Integer> value) {
                return value.size();
            }
        });
        Integer total = reduce(sizes, new Combiner<Integer>() {
            @Override
            public Integer combine(Integer first, Integer second) {
                return first + second;
            }
        }, 0);
        System.out.println("3) Всего элементов: " + total);

        // пустой список
        List<String> empty = List.of();
        String emptyResult = reduce(empty, new Combiner<String>() {
            @Override
            public String combine(String first, String second) {
                return first + second;
            }
        }, "");
    }

    private static void manualReduce() {
        System.out.println("Что сократить?");
        System.out.println("1. Склеить строки");
        System.out.println("2. Сумма чисел");
        System.out.println("3. Общее количество элементов во вложенных списках");
        int c = readChoice("Выберите: ", 1, 3);
        switch (c) {
            case 1: {
                List<String> words = readWordList();
                String result = reduce(words, new Combiner<String>() {
                    @Override
                    public String combine(String first, String second) {
                        return first + second;
                    }
                }, "");
                System.out.println("Результат: " + result);
                break;
            }
            case 2: {
                List<Integer> nums = readIntList();
                Integer result = reduce(nums, new Combiner<Integer>() {
                    @Override
                    public Integer combine(Integer first, Integer second) {
                        return first + second;
                    }
                }, 0);
                System.out.println("Результат: " + result);
                break;
            }
            case 3: {
                int n = readChoice("Сколько вложенных списков? (от 1 до 100): ", 1, 100);
                List<List<Integer>> lists = new ArrayList<>(); // список, элементами которого являются списки целых чисел
                for (int i = 0; i < n; i++) {
                    System.out.println("Список " + (i + 1) + ":");
                    lists.add(readIntList());
                }
                List<Integer> sizes = map(lists, new MyFunction<List<Integer>, Integer>() {
                    @Override
                    public Integer apply(List<Integer> value) {
                        return value.size();
                    }
                });
                Integer result = reduce(sizes, new Combiner<Integer>() {
                    @Override
                    public Integer combine(Integer first, Integer second) {
                        return first + second;
                    }
                }, 0);
                System.out.println("Результат: " + result);
                break;
            }
        }
    }

    // ====== ПОДМЕНЮ 6: collect ======
    private static void menuCollect() {
        while (true) {
            System.out.println("\n=== 6. Коллекционирование (collect) ===");
            System.out.println("1. Примеры(все три)");
            System.out.println("2. Ручной ввод");
            System.out.println("0. Назад");
            int c = readChoice("Выберите: ", 0, 2);
            switch (c) {
                case 1: exampleCollect(); break;
                case 2: manualCollect(); break;
                case 0: return;
            }
        }
    }

    private static void exampleCollect() {
        // 1) Разбить числа на положительные и отрицательные
        List<Integer> numbers = List.of(1, -3, 7);
        Map<Boolean, List<Integer>> partitioned = collect(numbers,
                new Supplier<Map<Boolean, List<Integer>>>() {
                    @Override
                    public Map<Boolean, List<Integer>> create() {
                        return new HashMap<>();
                    }
                },
                new BiConsumer<Map<Boolean, List<Integer>>, Integer>() {
                    @Override
                    public void accept(Map<Boolean, List<Integer>> map, Integer n) {
                        Boolean key = n > 0;
                        List<Integer> list = map.get(key);
                        if (list == null) {
                            list = new ArrayList<>();
                            map.put(key, list);
                        }
                        list.add(n);
                    }
                }
        );
        System.out.println("1) Положительные: " + partitioned.get(true));
        System.out.println("   Отрицательные: " + partitioned.get(false));

        // 2) Сгруппировать строки по длине
        List<String> words = List.of("qwerty", "asdfg", "zx", "qw");
        Map<Integer, List<String>> byLength = collect(words,
                new Supplier<Map<Integer, List<String>>>() {
                    @Override
                    public Map<Integer, List<String>> create() {
                        return new HashMap<>();
                    }
                },
                new BiConsumer<Map<Integer, List<String>>, String>() {
                    @Override
                    public void accept(Map<Integer, List<String>> map, String s) {
                        Integer key = s.length();
                        List<String> list = map.get(key);
                        if (list == null) {
                            list = new ArrayList<>();
                            map.put(key, list);
                        }
                        list.add(s);
                    }
                }
        );
        System.out.println("2) По длине: " + byLength);

        // 3) Уникальные строки (Set)
        List<String> withDup = List.of("qwerty", "asdfg", "qwerty", "qw");
        Set<String> unique = collect(withDup,
                new Supplier<Set<String>>() {
                    @Override
                    public Set<String> create() {
                        return new HashSet<>();
                    }
                },
                new BiConsumer<Set<String>, String>() {
                    @Override
                    public void accept(Set<String> set, String s) {
                        set.add(s);
                    }
                }
        );
        System.out.println("3) Уникальные: " + unique);
    }

    private static void manualCollect() {
        System.out.println("Что коллекционировать?");
        System.out.println("1. Разбить числа на положительные и отрицательные");
        System.out.println("2. Сгруппировать строки по длине");
        System.out.println("3. Уникальные строки (Set)");
        int c = readChoice("Выберите: ", 1, 3);
        switch (c) {
            case 1: {
                List<Integer> nums = readIntList();
                Map<Boolean, List<Integer>> partitioned = collect(
                        nums,
                        new Supplier<Map<Boolean, List<Integer>>>() {
                            @Override
                            public Map<Boolean, List<Integer>> create() {
                                return new HashMap<>();
                            }
                        },
                        new BiConsumer<Map<Boolean, List<Integer>>, Integer>() {
                            @Override
                            public void accept(Map<Boolean, List<Integer>> map, Integer n) {
                                Boolean key = n > 0;
                                List<Integer> list = map.get(key);
                                if (list == null) {
                                    list = new ArrayList<>();
                                    map.put(key, list);
                                }
                                list.add(n);
                            }
                        }
                );
                System.out.println("Положительные: " + partitioned.get(true));
                System.out.println("Отрицательные: " + partitioned.get(false));
                break;
            }
            case 2: {
                List<String> words = readWordList();
                Map<Integer, List<String>> byLength = collect(
                        words,
                        new Supplier<Map<Integer, List<String>>>() {
                            @Override
                            public Map<Integer, List<String>> create() {
                                return new HashMap<>();
                            }
                        },
                        new BiConsumer<Map<Integer, List<String>>, String>() {
                            @Override
                            public void accept(Map<Integer, List<String>> map, String s) {
                                Integer key = s.length();
                                List<String> list = map.get(key);
                                if (list == null) {
                                    list = new ArrayList<>();
                                    map.put(key, list);
                                }
                                list.add(s);
                            }
                        }
                );
                System.out.println("По длине: " + byLength);
                break;
            }
            case 3: {
                List<String> words = readWordList();
                Set<String> unique = collect(words,
                        new Supplier<Set<String>>() {
                            @Override
                            public Set<String> create() {
                                return new HashSet<>();
                            }
                        },
                        new BiConsumer<Set<String>, String>() {
                            @Override
                            public void accept(Set<String> set, String s) {
                                set.add(s);
                            }
                        }
                );
                System.out.println("Уникальные: " + unique);
                break;
            }
        }
    }
}
