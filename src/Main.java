import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ProductDAO productDAO = new ProductDAO();
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n--- INVENTORY MANAGEMENT SYSTEM ---");
            System.out.println("1. List all products");
            System.out.println("2. Find a product by ID");
            System.out.println("3. Add a new product");
            System.out.println("4. Update a product's price");
            System.out.println("5. Delete a product");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            String input = scanner.nextLine();
            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                // ... cases 1, 2, and 3 remain the same ...
                
                case 1:
                    System.out.println("Fetching all products...");
                    List<Product> products = productDAO.getAllProducts();
                    if (products.isEmpty()) {
                        System.out.println("No products found.");
                    } else {
                        for (Product product : products) {
                            System.out.println(product);
                        }
                    }
                    break;
                case 2:
                    try {
                        System.out.print("Enter product ID to find: ");
                        int id = Integer.parseInt(scanner.nextLine());
                        Product singleProduct = productDAO.getProductById(id);
                        if (singleProduct != null) {
                            System.out.println("Found product: " + singleProduct);
                        } else {
                            System.out.println("Product not found.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Please enter a valid number for the ID.");
                    }
                    break;
                case 3:
                    try {
                        System.out.print("Enter product name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter description: ");
                        String description = scanner.nextLine();
                        System.out.print("Enter price: ");
                        double price = Double.parseDouble(scanner.nextLine());
                        System.out.print("Enter stock quantity: ");
                        int quantity = Integer.parseInt(scanner.nextLine());
                        Product newProduct = new Product();
                        newProduct.setName(name);
                        newProduct.setDescription(description);
                        newProduct.setPrice(price);
                        newProduct.setStockQuantity(quantity);
                        productDAO.addProduct(newProduct);
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number format. Please try again.");
                    }
                    break;
                    
                case 4: // NEW
                    try {
                        System.out.print("Enter product ID to update: ");
                        int updateId = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter new price: ");
                        double newPrice = Double.parseDouble(scanner.nextLine());
                        if (productDAO.updateProductPrice(updateId, newPrice)) {
                            System.out.println("Product price updated successfully.");
                        } else {
                            System.out.println("Failed to update product. It may not exist.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number format. Please try again.");
                    }
                    break;

                case 5: // NEW
                    try {
                        System.out.print("Enter product ID to delete: ");
                        int deleteId = Integer.parseInt(scanner.nextLine());
                        if (productDAO.deleteProduct(deleteId)) {
                            System.out.println("Product deleted successfully.");
                        } else {
                            System.out.println("Failed to delete product. It may not exist.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number format. Please try again.");
                    }
                    break;

                case 6: // UPDATED
                    System.out.println("Exiting application. Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }
}