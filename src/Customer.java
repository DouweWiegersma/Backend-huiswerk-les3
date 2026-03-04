import java.util.Scanner;

public class Customer {

    private Product products;
    private final String name;
    private Supermarkt supermarkt;
    public Customer(String name) {
        this.name = name;
    }
    public void goToSupermarket(Supermarkt supermarkt){
        this.supermarkt = supermarkt;
    }
    public Supermarkt getSupermarkt(String keuze) {
        return supermarkt;
    }

    public String getName() {
        return name;
    }

    public Supermarkt getSupermarkt() {
        return supermarkt;
    }

    public void restockItem(String productName, int amount){
        if(this.supermarkt == null){
            System.out.println("Select a supermarket first!");
            return;
        }
        for(Product product : supermarkt.getProducts()){
            if(product.getName().equals(productName)){
                product.setAmount(product.getAmount() + amount);
                System.out.println(productName + " is succesvol bijgevuld met " + amount);
                return;
            }
        }
        System.out.println("Product " + productName + " doesn't exist in this supermarket.");
    }

    public void buyItem(String productName, int amount) {
        Scanner scanner = new Scanner(System.in);
        if (this.supermarkt == null) {
            System.out.println("Select a supermarket first!");
            return;
        }
        boolean found = false;
        for (Product product : supermarkt.getProducts()) {
            if (productName.equalsIgnoreCase(product.getName())) {
                found = true;
                if (product.getAmount() >= amount) {
                    double teBetalen = product.getPrice() * amount;
                    product.setAmount(product.getAmount() - amount);
                    System.out.printf("You bought: " + amount + " " + productName + " for €%.2f", teBetalen);
                    System.out.println();
                } else {
                    System.out.println("Not enough in stock!");
                }
                break;
            }
        }
        if (!found) {
            System.out.println("Can't find this product.");
        }
    }


}
