 
public class CacheTest {
    public static void main(String[] args) {
        System.out.println("=== Тестирование класса Cache ===");

        Cache<Integer> intCache = new Cache<>(3);

        System.out.println("\n1. Тестирование добавления элементов:");
        intCache.add(1);
        intCache.add(2);
        intCache.add(3);
        System.out.println("Кэш после добавления 1,2,3: " + intCache);

        intCache.add(4);
        System.out.println("Кэш после добавления 4: " + intCache);

        System.out.println("\n2. Тестирование проверки существования:");
        System.out.println("Элемент 2 существует: " + intCache.exists(2));
        System.out.println("Элемент 1 существует: " + intCache.exists(1));

        System.out.println("\n3. Тестирование getFirst и getLast:");
        System.out.println("Первый элемент: " + intCache.getFirst());
        System.out.println("Последний элемент: " + intCache.getLast());

        System.out.println("\n4. Тестирование getItemByIndex:");
        for (int i = 0; i < 5; i++) {
            System.out.println("Элемент с индексом " + i + ": " + intCache.getItemByIndex(i));
        }

        System.out.println("\n5. Тестирование удаления:");
        System.out.println("Удаление элемента 2: " + intCache.remove(2));
        System.out.println("Кэш после удаления 2: " + intCache);
        System.out.println("Удаление несуществующего элемента 10: " + intCache.remove(10));

        System.out.println("\n6. Тестирование с строками:");
        Cache<String> stringCache = new Cache<>(2);
        stringCache.add("Hello");
        stringCache.add("World");
        stringCache.add("Java");
        System.out.println("Строковый кэш: " + stringCache);
        System.out.println("Первый элемент: " + stringCache.getFirst());
        System.out.println("Последний элемент: " + stringCache.getLast());

        System.out.println("\n7. Граничные случаи:");
        Cache<Integer> emptyCache = new Cache<>(5);
        System.out.println("Пустой кэш - getFirst: " + emptyCache.getFirst());
        System.out.println("Пустой кэш - getLast: " + emptyCache.getLast());
        System.out.println("Пустой кэш - exists(1): " + emptyCache.exists(1));

        System.out.println("\n8. Тестирование повторного добавления:");
        Cache<Integer> repeatCache = new Cache<>(3);
        repeatCache.add(1);
        repeatCache.add(2);
        repeatCache.add(1);
        System.out.println("Кэш после добавления 1,2,1: " + repeatCache);

        System.out.println("\n=== Тестирование завершено ===");
    }
}
