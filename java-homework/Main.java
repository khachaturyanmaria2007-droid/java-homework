package system_desing;

class Book {
    private String title;
    private String author;
    private double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}

class Library {
    protected String libraryName;
    private Book[] books;
    private int count = 0;

    public Library(String libraryName) {
        this.libraryName = libraryName;
        books = new Book[10];
    }

    public void addBook(Book book) {
        if (count < books.length) {
            books[count] = book;
            count++;
        }
    }

    void showBooks() {
        System.out.println(libraryName);
        for (int i = 0; i < count; i++) {
            System.out.println(books[i].getTitle() + " " +
                    books[i].getAuthor() + " " + books[i].getPrice());
        }
    }
}

class Student {
    private String name;
    private int id;

    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public void enroll(Course course) {
        course.addStudent(this);
    }
}

class Course {
    private String courseName;
    private int capacity;
    private Student[] students;
    private int count = 0;

    public Course(String courseName, int capacity) {
        this.courseName = courseName;
        this.capacity = capacity;
        students = new Student[capacity];
    }

    public void addStudent(Student student) {
        for (int i = 0; i < count; i++) {
            if (students[i].getId() == student.getId()) {
                System.out.println("Student ID already exists");
                return;
            }
        }

        if (count < capacity) {
            students[count] = student;
            count++;
        } else {
            System.out.println("Course is full");
        }
    }

    public void showStudents() {
        System.out.println(courseName);
        for (int i = 0; i < count; i++) {
            System.out.println(students[i].getName() + " " +
                    students[i].getId());
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Book b1 = new Book("1984", "George Orwell", 4500);
        Book b2 = new Book("The Little Prince", "Antoine de Saint-Exupery", 3000);
        Book b3 = new Book("Hamlet", "William Shakespeare", 5000);
        Book b4 = new Book("Pride and Prejudice", "Jane Austen", 6000);
        Book b5 = new Book("The Picture of Dorian Gray", "Oscar Wilde", 5500);

        Library l1 = new Library("Central Library");
        Library l2 = new Library("City Library");

        l1.addBook(b1);
        l1.addBook(b2);
        l1.addBook(b3);

        l2.addBook(b3);
        l2.addBook(b4);
        l2.addBook(b5);

        l1.showBooks();
        l2.showBooks();

        Student s1 = new Student("Anna", 1);
        Student s2 = new Student("Maria", 2);
        Student s3 = new Student("Aram", 3);
        Student s4 = new Student("David", 4);
        Student s5 = new Student("Ani", 5);
        Student s6 = new Student("Narek", 6);

        Course c1 = new Course("Java", 6);
        Course c2 = new Course("Mathematics", 6);

        s1.enroll(c1);
        s2.enroll(c1);
        s3.enroll(c1);
        s4.enroll(c1);
        s5.enroll(c1);
        s6.enroll(c1);

        s1.enroll(c2);
        s2.enroll(c2);
        s3.enroll(c2);
        s4.enroll(c2);
        s5.enroll(c2);
        s6.enroll(c2);

        s1.enroll(c1);

        c1.showStudents();
        c2.showStudents();
    }
}