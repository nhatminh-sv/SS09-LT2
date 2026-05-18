public class Main {

    public static void main(String[] args) {

        // Tạo 3 đối tượng Book
        Book book1 = new Book("Lập Trình Java",
                "Nguyen Van An",
                150000);

        Book book2 = new Book("Clean Code",
                "Robert C. Martin",
                350000);

        Book book3 = new Book("Design Patterns",
                "Gang of Four",
                420000);

        // Lưu vào mảng
        Book[] bookList = {book1, book2, book3};

        // Duyệt và in thông tin
        System.out.println("=== DANH SÁCH SÁCH ===");
        System.out.println();

        for (int i = 0; i < bookList.length; i++) {
            System.out.println("Sách số " + (i + 1) + ":");
            bookList[i].printInfo();
            System.out.println();
        }
    }
}