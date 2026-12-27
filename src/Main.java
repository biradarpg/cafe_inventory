// Main.java
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);   // reading input: provided for you
        Product[] products = new Product[10];  // an array with room for 10 products
        int count = 0;                         // how many products are stored so far
        int choice;
        int max_Products=products.length;
        do {
            System.out.println("\n--- Campus Cafe Inventory ---");
            System.out.println("1. Add product");
            System.out.println("2. Display all products");
            System.out.println("3. Total stock value");
            System.out.println("4. Average price");
            System.out.println("5. Restock a product");
            System.out.println("6. Duplicate a product");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();
            sc.nextLine();   // clears the leftover newline after nextInt()
            if (choice < 0 || choice > 6) {
                System.out.println("Invalid choice, try again.");
            }
            switch (choice) {
                case 1:
                    // TODO: if the array is full (count is 10), print a message
                    // TODO: else if price <= 0 or quantity < 0, print an error message
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Quantity: ");
                    int quantity = sc.nextInt();
                    sc.nextLine();

                    if(count==max_Products)
                        System.out.println("!!!!!-Inventory is full - maximum 10 products can be added-!!!!!");
                    else if (price<=0||quantity<=0) {
                        System.err.println("Invalid Price or Quantity, \n price and quantity should be positive and greater than zero");
                    }
                    else{
                        products[count]=new Product(name,price,quantity);
                         count++;
                        System.out.println(name+" Added to Inventory ");

                    }


                    break;
                case 2:
                    displayProducts(products,count);
                    break;
                case 3:
                    // TODO: loop over the stored products, add up stockValue()
                    //       and print the total (message if count is 0)
                    if(count==0){
                        System.out.println("No Products in Inventory");

                    } else{
                        double total=0;
                        for (int i = 0; i <count ; i++) {
                            total+=products[i].stockValue();

                        }
                        displayProducts(products,count);
                        System.out.println("Total stock value Rs "+total);


                    }
                    break;
                case 4:
                    // TODO: calculate the average price as a double and print it
                    //       also print it rounded down using an explicit cast
                    if(count==0)
                        System.out.println("No Products in Inventory");
                    else {
                        double sum=0;
                        for (int i = 0; i <count ; i++) {
                            sum+=products[i].price;

                        }
                        double average=sum/count;
                        displayProducts(products,count);
                        System.out.println("Average price: Rs " + average);
                        System.out.println("Rounded down: Rs " + (int) average);
                    }


                    break;
                case 5:
                    displayProducts(products, count);
                    System.out.print("Product number: ");
                    int num = sc.nextInt();
                    System.out.print("Quantity to add: ");
                    int extra = sc.nextInt();
                    sc.nextLine();
                    if(num<1||num>count||extra<=0)
                        System.out.println("Invalid product number or restock quantity.");
                    else {
                        products[num-1].quantity+=extra;
                        System.out.println("Product number "+num+ " Has been  Restocked by "+extra +" Quantity");
                        displayProducts(products, count);
                    }



                    break;
                case 6:

                    // TODO: check n is between 1 and count (and the array is not full)
                    // TODO: create a copy of products[n - 1] with the copy constructor,
                    //       add " (copy)" to the copy's name, store it at
                    //       products[count] and increase count
                    displayProducts(products,count);
                    System.out.print("Product number: ");
                    int n = sc.nextInt();
                    sc.nextLine();
                    if(n<1||n>count){
                        System.err.println("Invalid product number");
                    }
                    if(count==max_Products){
                        System.out.println("!!!!-Inventory is full - maximum 10 products can be added-!!!");
                    }else {
                            Product copy=new Product(products[n-1]);
                            copy.name+=" (copy)";
                            products[count]=copy;
                            count++;
                            System.out.println("Product number " +n+ "  is duplicated ");
                            System.out.println(" Product list after a Duplicate  product");
                            displayProducts(products,count);
                    }

                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
            }
        } while (choice != 0);
        System.out.println("Products created in total: " + Product.totalProducts);
    }

    public static void displayProducts(Product[] products, int count) {

        if (count == 0) {
            System.out.println("No products available.");
            return;
        }

        System.out.println("\n========= Product List =========");
        System.out.println("----------------------------------------------------");
        for (int i = 0; i < count; i++) {
            System.out.print((i + 1) + ". ");
            products[i].display();
        }
    }
}