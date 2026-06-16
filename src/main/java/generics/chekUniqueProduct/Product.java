package generics.chekUniqueProduct;

import java.util.Objects;

public class Product {

    private String art;
    private String name;
    private double cost;

    public Product(String art,double cost, String name) {
        this.art = art;
        this.cost = cost;
        this.name = name;
    }

    @Override
    public String toString() {
        return name + " цена: " + cost;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return art.equals(product.art);
    }

    @Override
    public int hashCode() {
        return Objects.hash(art);
    }
}
