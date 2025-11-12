import java.util.*;
public class nhap9 {
    public class Author{
        private String name, email;
        public Author(String name, String email){
            this.name = name;
            this.email = email;
        }
        public String getName(){
            return name;
        }
        public String getEmail(){
            return email;
        }
        public void setName(String name){
            if(name.isEmpty()){
                System.out.println("ten khong hop le");
            }
            else{
                this.name = name;
            }
        }
        public void setEmail(String email){
            if(email.isEmpty() || !email.contains("@")){
                System.out.println("email khong hop le");
            }
            else{
                this.email = email;
            }
        }
    }
    public static class Book{
        private String name;
        private Author[] authors;
        private double price;
        public Book(String name, Author[] authors, double price){
            this.name = name;
            this.authors = authors;
            this.price = price;
        }
        public String getName(){
            return name;
        }
        public double getPrice(){
            return price;
        }
        public void setName(String name){
            if(name.isEmpty()){
                System.out.println("ten sach khong hop le");
            }
            else{
                this.name = name;
            }
        }
        public void setPrice(double price){
            if(price < 0){
                System.out.println("gia sach khong hop le");
            }
            else{
                this.price = price;
            }
        }
        public Author[] getAuthors(){
            return authors;
        }
        public String getAuthorNames(){
            StringBuilder sb = new StringBuilder();
                for (int i = 0; i < authors.length; i++) {
                    sb.append(authors[i].getName());
                    if (i < authors.length - 1) sb.append(", ");
            }
            return sb.toString();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        nhap9 outer = new nhap9();  // cần vì Author là inner class non-static

        System.out.print("Nhap ten sach: ");
        String bookName = sc.nextLine();

        System.out.print("Nhap so tac gia: ");
        int n = sc.nextInt();
        sc.nextLine(); // bỏ dòng trống

        Author[] authors = new Author[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Nhap thong tin tac gia thu " + (i + 1) + ":");
            System.out.print("Ten tac gia: ");
            String name = sc.nextLine();
            System.out.print("Email tac gia: ");
            String email = sc.nextLine();
            authors[i] = outer.new Author(name, email);
        }

        System.out.print("Nhap gia sach: ");
        double price = sc.nextDouble();

        Book book = new Book(bookName, authors, price);

        System.out.println("\n===== THONG TIN SACH =====");
        System.out.println("Ten sach: " + book.getName());
        System.out.println("Gia: " + book.getPrice());
        System.out.println("Cac tac gia: " + book.getAuthorNames());

        sc.close();
    }
}