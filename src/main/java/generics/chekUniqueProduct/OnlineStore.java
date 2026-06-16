package generics.chekUniqueProduct;

import java.util.HashSet;

public class OnlineStore {
    public static void main(String[] args) {
        OnlineStore store = new OnlineStore();
        store.getProducts().add(new Product("123",2000,"powerBlock"));
        store.getProducts().add(new Product("123",800,"Usb"));
        store.getProducts().add(new Product("122",1200,"Case"));
        System.out.println(store.getProducts().size());
    }
    private HashSet<Product>products = new HashSet<>();

    public HashSet<Product> getProducts() {
        return products;
    }
}
