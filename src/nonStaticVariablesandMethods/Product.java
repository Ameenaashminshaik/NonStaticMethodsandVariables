package nonStaticVariablesandMethods;

public class Product {
    String productName;
    int productId;
    double productPrice;

    public void addProductDetails(String productName, int productId, double productPrice) {
        this.productName = productName;
        this.productId = productId;
        this.productPrice = productPrice;
    }

    public String displayDetails() {
        return "Product Name: " + productName + ", ID: " + productId + ", Price: " + productPrice;
    }

    public static void main(String[] args) {
        Product product = new Product();
        product.addProductDetails("Laptop", 501, 999.99);
        System.out.println(product.displayDetails());
    }
}
