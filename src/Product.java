public class Product {
    private final String sku;
    private final String name;
    private final String category;
    private final long price_kopecks;
    private final int quantity;

    public Product(String sku, String name, String category, long price_kopecks, int quantity) {

        if (sku == null || sku.isEmpty()) {
            throw new IllegalArgumentException("Пустой артикул");
        }

        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Пустое название");
        }

        if (category == null || category.isEmpty()) {
            throw new IllegalArgumentException("Пустая категория");
        }

        if (price_kopecks <= 0) {
            throw new IllegalArgumentException("Цена должна быть больше 0");
        }

        if (quantity < 0) {
            throw new IllegalArgumentException("Количество меньше 0");
        }

        this.sku = sku;
        this.name = name;
        this.category = category;
        this.price_kopecks = price_kopecks;
        this.quantity = quantity;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public long getPriceKopecks() {
        return price_kopecks;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Product))
            return false;

        Product p = (Product) o;
        return sku.equals(p.sku);
    }

    @Override
    public int hashCode() {
        return sku.hashCode();
    }

    @Override
    public String toString() {
        return sku + " " + name + " " + category + " " + price_kopecks + " коп." + " Количество: " + quantity;
    }
}