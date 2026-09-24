import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    /*
    No.1 Programmeringsworkshop 200 kr
    No.2 Matlagningskurs 300 kr
    No.3 Träningspass 150 kr
    */
    public static final double PRICE_FOR_PROGRAMING_WORKSHOP = 200;
    public static final double PRICE_FOR_COOKING_COURSE = 300;
    public static final double PRICE_FOR_TRAINING_PASS = 150;

    public static void main(String args[]){

        /*
        Steg 2 - Flera bokningar
            Vi använder en array med 100 lådor för att spara flera Booking instanser.
            Variabeln 'numberOfBooking' räknar hur mycket bokningar finns i bookings array.
        Steg 4 - ArrayList av Booking-objekt.
            Vi ska ersätta den tidigare lagringen med en ArrayList av Booking-objekt.
         */
        Booking[] bookings = new Booking[100];
        int numberOfBooking = 0;


        // Huvudmenyn
        while (true){
            int menuNumber= selectMenu();
            switch (menuNumber){
                case 1:
                    System.out.println("1. Registrera bokning" );
                    bookings[numberOfBooking]= registerBooking();
                    numberOfBooking++;
                    break;


                case 2:
                    System.out.println("2. Visa alla bokningar");
                    // showAllBookings(bookings);                           // Ge arrayen bookings som parametern.
                    break;
                case 3:
                    System.out.println("3. Visa sammanställning");
                    // showSummary(bookings);                               // Ge arrayen bookings som parametern.
                    break;
                case 4:
                    System.out.println("4");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Försök igen!");
            }
        }



    }


    public static double calculateTotalPrice(String activityNumberAsText, int memberAmount) {
        double totalPrice = 0;

        // Beräkna slutpris.
        switch (activityNumberAsText){
            case "1":
                totalPrice = PRICE_FOR_PROGRAMING_WORKSHOP * memberAmount;
                break;
            case "2":
                totalPrice = PRICE_FOR_COOKING_COURSE * memberAmount;
                break;
            case "3":
                totalPrice = PRICE_FOR_TRAINING_PASS * memberAmount;
                break;
            default:
                // TODO förbättra senare
                System.out.println("Du skrev annan tecken.");
        }

        return totalPrice;
    }


    public static int selectMenu(){
        // visa menyn på kommandofönstret.
        System.out.println("AKTIVITETSBOKAREN\n" +
                "1. Registrera bokning\n" +
                "2. Visa alla bokningar\n" +
                "3. Visa sammanställning\n" +
                "4. Avsluta");

        // skapa en while loop
        int result = 0;

        while (true){
            Scanner scan = new Scanner(System.in);
            System.out.print("Välj meny nummer :");

            // användaren inmatar meny nummer
            String menuNumber = scan.nextLine();

            if(menuNumber.equals("1") ||menuNumber.equals("2") || menuNumber.equals("3") || menuNumber.equals("4")) {
                // när användaren inmatar rätt nummer, returnera det som menu nummer
                result = Integer.parseInt(menuNumber);
                break;

            } else {
                // om användaren skrev inte 1, 2, 3 eller 4, skriv message och gör igen.
                System.out.println("Försök igen.");
            }
        }

        return result;
    }



    /**
     --- Registrera en bokning ---
     - Fråga vilken aktivitet som ska bokas: 1, 2 eller 3.
     - Fråga hur många deltagare bokningen gäller.
     - Bestäm aktivitetens pris per deltagare med hjälp av villkorssatser.
     - Beräkna bokningens slutpris.
     - Skriv ut aktivitet, antal deltagare och slutpris när bokningen registreras.
     */
    public static Booking registerBooking() {


        while(true){
            System.out.print("vilken aktivitet?: ");
            Scanner input = new Scanner(System.in);
            String activityNumberAsText = input.nextLine();

            try {
                int activityNumber = Integer.parseInt(activityNumberAsText);

                if (activityNumber < 1 || activityNumber > 3) {
                    System.out.println("Ogiltigt val. Vänligen välj en aktivitet mellan 1 och 3.");
                    continue;
                }

                System.out.print("Hur många deltagare?: ");
                String memberAmountAsText = input.nextLine();

                int memberAmount = Integer.parseInt(memberAmountAsText);

                if (memberAmount <= 0) {
                    System.out.println("Vänligen ange minst 1 deltagare.");
                    continue;
                }

                double totalPrice = calculateTotalPrice(activityNumberAsText, memberAmount);

                Booking booking = new Booking(activityNumber, memberAmount,totalPrice);
                System.out.println("Slutpriset är " + booking.totalPrice + "kr.");

                return booking;

            } catch (NumberFormatException e) {

                System.out.println("Ogiltig inmatning. Vänligen ange ett heltal.");

            }
        }

    }

    /**
     --- Visa alla bokningar ---
     När användaren väljer att visa bokningarna ska varje registrerad bokning
     skrivas ut tydligt, till exempel:
     Bokning 1: Programmeringsworkshop, 3 deltagare, 600 kr
     Bokning 2: Träningspass, 5 deltagare, 750 kr
     */
    public static void showAllBookings(Booking[] bookings) {
        /*
        TODO (skrevs 2026/09/16)
        ++ Skapa en for-loop med Booking arrayen. Gör följande ett i taget.
            ++ Skriv ut aktivitet, antal deltagare och slutpris när bokningen registreras.
              -> Använd Booking instansmetod.
            ++ Glöm inte att addera "Bokning [n]: " varje rad.

        OBS! Booking[] kan innehålla tomt värde. Använd if-satsen för att undvika felskrivning.
         */

    }

    /**
     --- Visa sammanställning ---
     Sammanställningen ska minst visa:
     - Totalt antal registrerade bokningar.
     - Sammanlagt värde för alla bokningar.
     - Antal bokningar för Programmeringsworkshop.
     - Antal bokningar för Matlagningskurs.
     - Antal bokningar för Träningspass.
     Antal bokningar per aktivitet avser hur många bokningar som gjorts, inte hur många deltagare
     de omfattar.
     */
    public static void showSummary(Booking[] bookings) {
        /*
        TODO (skrevs 2026/09/16)
        ++ Beräkna totalt antal registrerade bokningar.
            -> Använd for-loop / (Steg 4 med Listor) Använd length

        ++ Beräkna följande med en annan for-loop:
            Sammanlagt värde för alla bokningar.
            Antal bokningar för Programmeringsworkshop.
            Antal bokningar för Matlagningskurs.
            Antal bokningar för Träningspass.
        */
    }
}
