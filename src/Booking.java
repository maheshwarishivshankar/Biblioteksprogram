public class Booking {

    int activityNumber;
    int memberAmount;
    double totalPrice;

    /*
    TODO
    Skapa en array som sparar aktivitetsnamn,
    till exempel :
        activityName[0] -> "Programmeringsworkshop"
        activityName[1] -> "Matlagningskurs"
        activityName[2] -> "Tr채ningspass"

    OBS! Arrayen 채r konstant.
     */

    // NY: konstant array med aktivitetsnamn
    public static final String[] ACTIVITY_NAMES = {
            "Programmeringsworkshop",   // index 0
            "Matlagningskurs",          // index 1
            "Tr채ningspass"              // index 2
    };

    public Booking(){

    }

    public Booking(int activityNumber, int memberAmount, double totalPrice){
        this.activityNumber= activityNumber;
        this.memberAmount=memberAmount;
        this.totalPrice= totalPrice;

    }
    public int getActivityNumber(){
        return activityNumber;

    }

    public int getMemberAmount(){
        return memberAmount;

    }

    public double getTotalPrice(){
        return totalPrice;

    }

    public String getBookingDescription() {
        String activityName = ACTIVITY_NAMES[this.activityNumber - 1];

        return activityName + ", " + this.memberAmount + " deltagare, "
                + this.totalPrice + " kr";
    }
    /*
    TODO
    Skapa en metod som returnerar en tydlig textbeskrivning av bokningen,
    till exempel "Programmeringsworkshop, 3 deltagare, 600 kr".

    OBS! Anv채nd arrayen som sparar aktivitetsnamn.
     */






}