package com.customException;
class InvalidProductException extends Exception
{
	public InvalidProductException(String msg)
	{
		super(msg);
	}
}
class InsufficientStockException extends Exception
{
	public InsufficientStockException(String msg)
	{
		super(msg);
	}
}
class ProductNotFoundException extends Exception
{
	public ProductNotFoundException(String msg)
	{
		super(msg);
	}
}

class Inventory {

    Product[] products = new Product[5];
    int count = 0;

    // Add Product
    public void addProduct(Product p)
            throws InvalidProductException {

        if (p.price <= 0) {
            throw new InvalidProductException(
                "Price must be greater than zero");
        }

        if (p.quantity < 0) {
            throw new InvalidProductException(
                "Quantity cannot be negative");
        }

        // Check duplicate ID
        for (int i = 0; i < count; i++) {

            if (products[i].productId == p.productId) {
                throw new InvalidProductException(
                    "Duplicate Product ID!");
            }
        }

        // Check capacity
        if (count == products.length) {
            System.out.println("Inventory is full!");
            return;
        }

        products[count] = p;
        count++;

        System.out.println("Product Added Successfully!");
    }

    // Sell Product
    public void sellProduct(int productId, int quantity)
            throws ProductNotFoundException,
                   InsufficientStockException {

        if (quantity <= 0) {
            System.out.println("Invalid selling quantity!");
            return;
        }

        for (int i = 0; i < count; i++) {

            if (products[i].productId == productId) {

                if (quantity > products[i].quantity) {

                    throw new InsufficientStockException(
                        "Requested Quantity: " + quantity +
                        "\nAvailable Quantity: " +
                        products[i].quantity);
                }

                products[i].quantity -= quantity;

                System.out.println("Product Sold Successfully!");
                System.out.println("Sold Quantity: " + quantity);
                System.out.println("Remaining Stock: " +
                                   products[i].quantity);

                return;
            }
        }

        throw new ProductNotFoundException(
            "Product ID " + productId + " not found!");
    }

    // Display Products
    public void displayProducts() {

        System.out.println("\n----- Product Inventory -----");

        for (int i = 0; i < count; i++) {

            System.out.println(
                products[i].productId + "  " +
                products[i].productName + "  " +
                products[i].price + "  " +
                products[i].quantity);
        }
    }
}

// Product Class
public class Product {

    int productId;
    String productName;
    double price;
    int quantity;

    // Parameterized Constructor
    public Product(int productId, String productName,
                   double price, int quantity) {

        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    // Main Method
    public static void main(String[] args) {

        Inventory inventory = new Inventory();

        try {

            Product p1 = new Product(101, "Laptop", 45000, 10);
            Product p2 = new Product(102, "Mouse", 500, 20);
            Product p3 = new Product(103, "Keyboard", 1200, 15);

            // Adding Products
            inventory.addProduct(p1);
            inventory.addProduct(p2);
            inventory.addProduct(p3);

            System.out.println();

            // Selling Product
            inventory.sellProduct(101, 3);

            System.out.println();

            // Testing Insufficient Stock Exception
            inventory.sellProduct(101, 10);

        }

        catch (InvalidProductException e) {

            System.out.println("Error: " + e.getMessage());
        }

        catch (InsufficientStockException e) {

            System.out.println("Error: Insufficient Stock!");
            System.out.println(e.getMessage());
        }

        catch (ProductNotFoundException e) {

            System.out.println("Error: " + e.getMessage());
        }

        finally {

            inventory.displayProducts();
        }
    }
}