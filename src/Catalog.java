import java.util.*;
import java.util.stream.Collectors;

public class Catalog {

    private final Map<String, Product> products = new HashMap<>();

    public void add(Product x) {
        if (products.containsKey(x.getSku())) {
            throw new IllegalArgumentException("Товар с таким артикулом уже существует");
        }

        products.put(x.getSku(), x);
    }

    public Optional<Product> findBySku(String sku) {
        return Optional.ofNullable(products.get(sku));
    }

    public boolean remove(String sku) {
        return products.remove(sku) != null;
    }

    public List<Product> getAll() {
        return new ArrayList<>(products.values());
    }

    public List<String> namesInStock(String category) {
        return products.values().stream().filter(p -> p.getCategory().equals(category))
                .filter(p -> p.getQuantity() > 0).sorted(Comparator.comparingLong(Product::getPriceKopecks))
                .map(Product::getName).toList();
    }

    public Map<String, List<Product>> groupByCategory() {
        return products.values().stream().collect(Collectors.groupingBy(Product::getCategory));
    }
}