import java.util.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Product> sparProducts = new ArrayList<>();
        List<Product> ahProducts = new ArrayList<>();
        List<Product> jumboProducts = new ArrayList<>();

        Map<String, Supermarkt> supermarkt = new HashMap<>();

        sparProducts.add(new Product("brood", 3.0, 20));
        sparProducts.add(new Product("appel", 3.00, 20));
        sparProducts.add(new Product("wc papier", 4.00, 30));
        sparProducts.add(new Product("cheese", 5.00, 40));

        ahProducts.add(new Product("melk", 2.00, 50));
        ahProducts.add(new Product("chocolade", 1.00, 5));
        ahProducts.add(new Product("banaan", 1.00, 5));
        ahProducts.add(new Product("chips", 1.00, 5));

        jumboProducts.add(new Product("water", 2.00, 50));
        jumboProducts.add(new Product("cola", 1.00, 5));
        jumboProducts.add(new Product("kiwi", 1.00, 5));
        jumboProducts.add(new Product("koffie", 1.00, 5));

        supermarkt.put("ah", new Supermarkt("ah", new ArrayList<>(ahProducts)));
        supermarkt.put("jumbo", new Supermarkt("jumbo", new ArrayList<>(jumboProducts)));
        supermarkt.put("spar", new Supermarkt("spar", new ArrayList<>(sparProducts)));

        System.out.println("What's your name?");
        String name = scanner.nextLine();
        Customer customer = new Customer(name);

        while(true){
            System.out.println("\nWhat do you want to do " + name + "?");
            System.out.println("1 - Pick a supermarket");
            System.out.println("2 - buy a product");
            System.out.println("3 - restock a product");
            System.out.println("4 - stock check");
            System.out.println("5 - exit");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice){
                case 1 : {
                    System.out.println("Which supermarket do you want to go to?");
                    System.out.println("Pick one of the following:");
                    System.out.println("- Ah");
                    System.out.println("- Jumbo");
                    System.out.println("- Spar");
                    String choice1 = scanner.nextLine().toLowerCase();
                    Supermarkt shop = supermarkt.get(choice1);
                    customer.goToSupermarket(shop);
                    break;
                }
                case 2 : {
                    if (customer.getSupermarkt() == null) {
                        System.out.println("Pick a supermarket first.");
                        break;
                    }
                    System.out.println("What product would you like to buy?");
                    System.out.println("Products in stock: ");
                    for(Product product : customer.getSupermarkt().getProducts()){
                        System.out.println(product);
                    }
                    String names = scanner.nextLine();


                    Product chosenProduct = null;
                    for (Product product : customer.getSupermarkt().getProducts()) {
                        if (product.getName().equalsIgnoreCase(names)) {
                            chosenProduct = product;
                            break;
                        }
                    }
                    if (chosenProduct == null) {
                        System.out.println("Product not found!");
                        break;
                    }
                    System.out.println("Amount in stock: " + chosenProduct.getAmount());
                    System.out.println("How many you want to buy?");
                    int amounts = scanner.nextInt();

                    customer.buyItem(names, amounts);
                    break;

                }
                case 3: {
                    System.out.println("Which supermarket do you want to restock?");
                    System.out.println("Pick one of the following:");
                    System.out.println("- Ah");
                    System.out.println("- Jumbo");
                    System.out.println("- Spar");
                    String choice2 = scanner.nextLine();
                    Supermarkt shop = supermarkt.get(choice2);
                    customer.goToSupermarket(shop);
                    if (customer.getSupermarkt() == null){
                        System.out.println("Pick a supermarket first.");
                        break;
                    }
                    System.out.println("which product you want to restock in " + choice2 + "?");
                    for(Product product : customer.getSupermarkt().getProducts()){
                        System.out.println(product);
                    }
                    String productName = scanner.nextLine();
                    System.out.println("how many you want to add?");
                    int addAmount = scanner.nextInt();
                    customer.restockItem(productName, addAmount);
                    break;
                }
                case 4 : {
                    System.out.println("Which supermarket’s stock do you want to check?");
                    System.out.println("Pick one of the following:");
                    System.out.println("- Ah");
                    System.out.println("- Jumbo");
                    System.out.println("- Spar");
                    String keuze = scanner.nextLine();
                    Supermarkt winkel = supermarkt.get(keuze.toLowerCase());

                    if (winkel == null) {
                        System.out.println("Supermarket not found!");
                        break;
                    }
                    System.out.println("Stock in " + winkel.getName() + ":");
                    for (Product product : winkel.getProducts()) {
                        System.out.println(product.getName() + " - " + product.getAmount());
                    }
                    break;
                }
                case 5 : {
                    System.out.println("Have a good day " + name);
                    return;
                }
                default: {
                    System.out.println("This is not a valid input!");
                    break;
                }
            }}}}

