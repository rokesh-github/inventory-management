import java.util.Scanner;

class Product {

    int productId;
    String productName;
    int quantity;
    double price;

    // Constructor
    Product(int productId, String productName, int quantity, double price) {

        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }

    // Display Product Details
    void displayProduct() {

        System.out.println("-----------------------------------");
        System.out.println("Product ID     : " + productId);
        System.out.println("Product Name   : " + productName);
        System.out.println("Quantity       : " + quantity);
        System.out.println("Price          : " + price);
        System.out.println("-----------------------------------");
    }
}

public class InventoryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Product products[] = new Product[100];

        int count = 0;

        int choice;

        do {

            System.out.println("\n====== INVENTORY MANAGEMENT SYSTEM ======");

            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Quantity");
            System.out.println("5. Delete Product");
            System.out.println("6. Exit");

            System.out.print("Enter Your Choice : ");

            choice = sc.nextInt();

            switch(choice) {

                // Add Product
                case 1:

                    System.out.print("Enter Product ID : ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Product Name : ");
                    String name = sc.nextLine();

                    System.out.print("Enter Quantity : ");
                    int qty = sc.nextInt();

                    System.out.print("Enter Price : ");
                    double price = sc.nextDouble();

                    products[count] = new Product(id, name, qty, price);

                    count++;

                    System.out.println("Product Added Successfully");

                    break;

                // View Products
                case 2:

                    if(count == 0) {

                        System.out.println("No Products Available");
                    }
                    else {

                        for(int i = 0; i < count; i++) {

                            if(products[i] != null) {

                                products[i].displayProduct();
                            }
                        }
                    }

                    break;

                // Search Product
                case 3:

                    System.out.print("Enter Product ID : ");

                    int searchId = sc.nextInt();

                    boolean found = false;

                    for(int i = 0; i < count; i++) {

                        if(products[i] != null &&
                           products[i].productId == searchId) {

                            products[i].displayProduct();

                            found = true;

                            break;
                        }
                    }

                    if(found == false) {

                        System.out.println("Product Not Found");
                    }

                    break;

                // Update Quantity
                case 4:

                    System.out.print("Enter Product ID : ");

                    int updateId = sc.nextInt();

                    boolean updated = false;

                    for(int i = 0; i < count; i++) {

                        if(products[i] != null &&
                           products[i].productId == updateId) {

                            System.out.print("Enter New Quantity : ");

                            int newQty = sc.nextInt();

                            products[i].quantity = newQty;

                            System.out.println("Quantity Updated Successfully");

                            updated = true;

                            break;
                        }
                    }

                    if(updated == false) {

                        System.out.println("Product Not Found");
                    }

                    break;

                // Delete Product
                case 5:

                    System.out.print("Enter Product ID : ");

                    int deleteId = sc.nextInt();

                    boolean deleted = false;

                    for(int i = 0; i < count; i++) {

                        if(products[i] != null &&
                           products[i].productId == deleteId) {

                            products[i] = null;

                            System.out.println("Product Deleted Successfully");

                            deleted = true;

                            break;
                        }
                    }

                    if(deleted == false) {

                        System.out.println("Product Not Found");
                    }

                    break;

                // Exit
                case 6:

                    System.out.println("Thank You");

                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while(choice != 6);

        sc.close();
    }
}