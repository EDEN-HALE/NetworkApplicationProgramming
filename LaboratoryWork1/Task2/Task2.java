
class Book {
    private String name;
    private double price;
    private boolean hasIllustrations;

    public Book(String name, double price, boolean hasIllustrations) {// конструктор инициализации
        this.name = name;
        this.price = price;
        this.hasIllustrations = hasIllustrations;
    }

    public Book(String name, double price) {// конструктор инициализации название + цена
        this.name = name;
        this.price = price;
        this.hasIllustrations = false;
    }

    public Book(String name) {// конструктор инициализации только название
        this.name = name;
        this.price = 0.00;
        this.hasIllustrations = false;
    }

    public void printInfo(){
        System.out.println("Название:" + name);
        System.out.println("Цена:" + price);
    }

    public void checkIllustration(){
        if (hasIllustrations){
            System.out.println("В книге " + name + " есть иллюстрации");
        } else {
            System.out.println("В книге " + name + " нет иллюстраций");
        }
    }
}

class WriterInfo{
    public static void info(Book book) {
        System.out.println("--- Информация о книге (WriterInfo) ---");
        book.printInfo();
        book.checkIllustration();
        System.out.println("--------------------------------------");
    }
}

public class Task2{
    public static void main(String[] args){
        Book book1 = new Book("Война и мир", 80.0, true);
        WriterInfo.info(book1);
    }
}