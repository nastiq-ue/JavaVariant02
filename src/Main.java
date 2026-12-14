public class Main {
    public static void main(String[] args) {

        Catalog catalog = new Catalog();

        Product p1 = new Product(
                "001", "Ручка", "Канцелярия", 5000, 10);

        Product p2 = new Product(
                "002", "Тетрадь", "Канцелярия", 12000, 5);

        Product p3 = new Product(
                "003", "Карандаш", "Канцелярия", 3000, 0);

        Product p4 = new Product(
                "004", "Кружка", "Посуда", 35000, 7);

        Product p5 = new Product(
                "005", "Тарелка", "Посуда", 25000, 4);

        Product p6 = new Product(
                "006", "Ластик", "Канцелярия", 2000, 3);

        catalog.add(p1);
        catalog.add(p2);
        catalog.add(p3);
        catalog.add(p4);
        catalog.add(p5);
        catalog.add(p6);

        System.out.println("Все товары:");
        System.out.println(catalog.getAll());

        System.out.println("Поиск товара 002:");
        System.out.println(catalog.findBySku("002"));

        System.out.println("Поиск несуществующего товара:");
        System.out.println(catalog.findBySku("999"));

        System.out.println("Канцелярия в наличии:");
        System.out.println(catalog.namesInStock("Канцелярия"));

        System.out.println("Товары по категориям:");
        System.out.println(catalog.groupByCategory());

        catalog.getAll().clear();
        System.out.println("Количество товаров после очистки копии:");
        System.out.println(catalog.getAll().size());

        System.out.println("Удаление товара 004:");
        System.out.println(catalog.remove("004"));

        System.out.println("Удаление несуществующего товара:");
        System.out.println(catalog.remove("999"));

        System.out.println("Товары после удаления:");
        System.out.println(catalog.getAll());

        try {
            Product bad = new Product(
                    "007", "Линейка", "Канцелярия", -100, 5);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            catalog.add(p1);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}