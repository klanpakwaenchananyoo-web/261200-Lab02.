
// 680610804 Ekthanat vanakitwattana
public class Book {
    String title;
    String author;
    double price;
 
    public Book() {
        this("Unknown title", "Unknown author", 0.0);
    }
 
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
 
    public String getDetails() {
        return "Title: " + this.title + "\n" +
               "Author: " + this.author + "\n" +
               "Price: " + this.price;
    }
 
    public void updatePrice(double newPrice) {
        if (newPrice > 0)
            this.price = newPrice;
    }
    
    public void applyDiscount(double discountPercent) {
        if (discountPercent <= 0.00 || discountPercent >= 100.00) {
            System.out.println("Error: Invalid discount " + discountPercent
                    + "%. Discount must be greater than 0 and less than 100. Price not updated.");
            return;
        }
        this.price = this.price * (1 - discountPercent / 100.0);
        System.out.printf("Applied %.2f%% discount. New price: %.2f%n", discountPercent, this.price);
    }
}
 