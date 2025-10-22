import java.lang.String;
import java.util.ArrayList;
import java.util.Scanner;
 class Supermarket {
    private ArrayList<product> products;

    public Supermarket() {
        products = new ArrayList<>();
        // Add some sample products
        products.add(new product("Apple", 0.5));
        products.add(new product("Milk", 1.2));
        products.add(new product("Bread", 0.8));
        products.add(new product("Eggs", 2.0));
    }

    // Method to add a product
    public void addProduct(product p) {
        products.add(p);
    }

    // Display products
    public void showProducts() {
        System.out.println("\nAvailable Products:");
        for(int i = 0; i < products.size(); i++){
            System.out.println((i + 1) + ". " + products.get(i));
        }
    }

    // Start billing process
    public void startBilling() {
        Scanner sc = new Scanner(System.in);
        double total = 0;
        String choice;

        do {
            showProducts();
            System.out.print("Select product number: ");
            int productNum = sc.nextInt();
            sc.nextLine(); // consume newline
            System.out.print("Enter quantity: ");
            int qty = sc.nextInt();
            sc.nextLine();

            if(productNum >= 1 && productNum <= products.size()){
                product p = products.get(productNum - 1);
                total += p.getPrice() * qty;
                System.out.println(qty + " x " + p.getName() + " added. Subtotal: $" + total);
            } else {
                System.out.println("Invalid product number!");
            }

            System.out.print("Do you want to add more products? (yes/no): ");
            choice = sc.nextLine().toLowerCase();
        } while(choice.equals("yes"));

        System.out.println("Total amount: $" + total);
        System.out.print("Enter payment amount: $");
        double payment = sc.nextDouble();
        if(payment >= total){
            System.out.println("Change: $" + (payment - total));
        } else {
            System.out.println("Insufficient payment!");
        }

        sc.close();
    }
