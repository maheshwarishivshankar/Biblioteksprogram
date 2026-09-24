package Biblioteksprogram;
import java.util.Scanner;

public class Main {

    //static Book[] b = new Book[3];   // Nu tillgänglig i alla metoder

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Book[] b = new Book[3];

        b[0] = new Book("Java från grunden", "Anna Andersson");
        b[1] = new Book("Clean Code", "Robert C. Martin");
        b[2] = new Book("Databasteknik", "Björn Berg");

        boolean running = true;

        while (running) {

            System.out.println();
            System.out.println("BIBLIOTEK");
            System.out.println("1. Visa böcker");
            System.out.println("2. Låna en bok");
            System.out.println("3. Lämna tillbaka en bok");
            System.out.println("4. Hämta bokens titel och status");
            System.out.println("5. Avsluta");
            System.out.print("Välj: ");

            System.out.println("Hello Maheshwari Sundale");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    printSpace();
                    visaBöcker(b);
                    printSpace();
                    break;
                case "2":
                    lånaBöcker(b);
                    printSpace();
                    break;
                case "3":
                    lämnaTillbakaEnBok(b);
                    printSpace();
                    break;
                case "4":
                    printSpace();
                    status(b);
                    printSpace();
                    break;
                case "5":
                    running = false;
                    System.out.println("Programmet avslutas.");
                    break;
                default:
                    System.out.println("Ogiltigt menyval.");
            }
        }

        scanner.close();
    }

    public static void printSpace(){
        System.out.println("_______________________________________________________________");
    }

    public static void visaBöcker(Book[] b) {
        for (int i = 0; i < b.length; i++) {
            System.out.println((i + 1) + ". " + b[i].getBookingDescription());
        }
    }

    public static void status(Book[] b){
        for (int i = 0; i < b.length; i++) {
            String status;
            if (b[i].isBorrowed()) {
                status = "Utlånad";
            } else {
                status = "Tillgänglig";
            }

            System.out.println((i + 1) + ". " + b[i].getTitle() + " - " + status);
        }
    }

    public static void lånaBöcker(Book[] b) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ange bokens nummer: ");
        int bookNumber = Integer.parseInt(scanner.nextLine());
        int index = bookNumber - 1;

        if (index < 0 || index >= b.length) {
            System.out.println("Boken finns inte.");
        } else if (b[index].isBorrowed()) {
            System.out.println("Boken är redan utlånad.");
        } else {
            b[index].setBorrowed(true);
            System.out.println("Du har lånat " + b[index].getTitle());
        }
    }

    public static void lämnaTillbakaEnBok(Book[] b) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ange bokens nummer: ");
        int bookNumber = Integer.parseInt(scanner.nextLine());
        int index = bookNumber - 1;

        if (index < 0 || index >= b.length) {
            System.out.println("Boken finns inte.");
        } else if (!b[index].isBorrowed()) {
            System.out.println("Boken är inte utlånad.");
        } else {
            b[index].setBorrowed(false);
            System.out.println("Du har lämnat tillbaka " + b[index].getTitle());
        }
    }
}