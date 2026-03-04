import java.util.*;

public class Supermarkt {
    Scanner scanner = new Scanner(System.in);
    private String name;
    private List<Product> products;

    public Supermarkt(String name, List<Product> products) {
        this.name = name;
        if(products == null){
            this.products = new ArrayList<>();
            this.products.add(new Product("fake", 0.0, 0));
        } else {
            this.products = products;
        }
    }

    public String getName() {
        return name;
    }



    public List<Product> getProducts() {
        return products;
    }

    public void buyItem(Product product, int amount) {
        Scanner scanner = new Scanner(System.in);
        if (product.getAmount() >= amount) {
            System.out.println("You bought " + amount + " " + product.getName() + " for " + product.getPrice() * amount + " euro");
        } else {
            System.out.println("You cannot buy " + amount + " " + product.getName() + " we only have " + product.getAmount());
            System.out.println("Change your amount here: ");
            int newAmount = scanner.nextInt();
            buyItem(product, newAmount);
        }
    }


}


