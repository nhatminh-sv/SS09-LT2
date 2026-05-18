public class Book {

    // Thuộc tính private
    private String title;
    private String author;
    private double price;

    // Constructor (optional — khuyến khích)
    public Book(String title, String author, double price) {
        this.title  = title;
        this.author = author;
        this.price  = price;
    }

    // Getter
    public String getTitle()  { return title; }
    public String getAuthor() { return author; }
    public double getPrice()  { return price; }

    // Setter
    public void setTitle(String title)   { this.title  = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setPrice(double price)   {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("❌ Giá không được âm!");
        }
    }

    // In thông tin sách
    public void printInfo() {
        System.out.println("+------------------------------+");
        System.out.println("  Tên sách  : " + title);
        System.out.println("  Tác giả   : " + author);
        System.out.println("  Giá       : " + price + " VND");
        System.out.println("+------------------------------+");
    }
}
