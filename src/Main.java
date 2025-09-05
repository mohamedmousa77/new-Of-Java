import java.util.ArrayList;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
//        int a = recuperaValore("Inscerisci il primo numero: ", in);
//        int b = recuperaValore("Inscerisci il secondo numero: ", in);

//        int a = 5;
//        int b = 6;
//        int y;
//        y = a;
//        a = b;
//        b = y;

//        a = (a + b);
//        b = (a - b);
//        a = (a - b);
//
//        System.out.println("Il primo valore e` " + a) ;
//        System.out.println("Il secondo valore e` " + b) ;

//        String msg = recuperaMsg("Dammi la frase", in);
//        int count = recuperaValore("Quante volte? ", in);
//        System.out.println("Perfetto! Stampo: "+ msg+ " Count: " + count + " Volte  😊") ;

//        02 / 09 / 2025
//        System.out.println("Inserisca l'importo richiesto: ") ;
//        double totPrestito = in.nextDouble(); // 1350
//        double interesseYearPercentage = 7.68;
//        System.out.println("Su quanti anni : ") ;
//        int anni = in.nextInt(); // 3
//
//        double totalAmount = recuperaPrezzoTotale ( totPrestito,  interesseYearPercentage,anni );
//        System.out.println("L'interesse e` 7.68 £ ");
//        System.out.println("L'importo totale: " + totalAmount + " £");
//
//        recuperaNumeri(in);
//        getNumberRandomly(in);
        int trials = 3;
        int maxRange = 9;
        getReadyForGame(in, trials,maxRange);
//       getSeason(in);
    }



    private static void getSeason(Scanner in ) {
        String[] mesi = {
                "Gennaio", "Febbraio", "Marzo", "Aprile", "Maggio", "Giugno",
                "Luglio", "Agosto", "Settembre", "Ottobre", "Novembre", "Dicembre"
        };        System.out.println("Pick a month from 1 To 12 to check the season");
        int month = in.nextInt();
        switch (month){
            case 12,1,2:
                System.out.println("Inverno");
                System.out.println("Il mese e` " + mesi[month-1]);
                break;
            case 3,4,5:
                System.out.println("Primavera");
                System.out.println("Il mese e` " + mesi[month-1]);
                break;
            case 6,7,8:
                System.out.println("Estate");
                System.out.println("Il mese e` " + mesi[month-1]);
                break;
            case 9, 10, 11:
                System.out.println("Antonno!");
                System.out.println("Il mese e` " + mesi[month-1]);
                break;
            default:
                System.out.println("Questo mese e` inventato da te??? 😤");
                break;
        }
    }

    private static void getReadyForGame(Scanner in, int trails, int maxRange) {
        System.out.println("Seleziona dal menu per iniziare 😍");
        System.out.println("1. Inizia la partita");
        System.out.println("2. Imposta tentativi");
        System.out.println("3. Importa Range");
        System.out.println("4. Ripristina tentativi e range");
        System.out.println("5. Esci");
        int choose = in.nextInt();
        switch (choose){
            case 1:
                getNumberRandomly(in,trails,maxRange );
                break;
            case 2:
                impostaTentativi(in);
                break;
            case 3:
                impostaRange(in);
                break;
            case 4:
                ripristinaTentativiERange(in);
                break;
            case 5:
                break;
        }

    }

    private static int getNumberRandomly(Scanner in, int trials, int maxRange) {
        int CPUnumber = (int)(Math.random() * maxRange);
        System.out.println("The random number is " + CPUnumber);
        checkUserGuess(in, CPUnumber,trials,maxRange );
        return CPUnumber;
    }

    private  static void checkUserGuess(Scanner in, int number, int trials, int maxRange ){
        int userGuess = 0 ;
        int trial = 0;
        do{
            System.out.println("Guess a number: " );
            userGuess = in.nextInt();
            trial ++;
            if(userGuess == number){
                System.out.println("Hai Indovinato Correttamente  🥳🥳️");
            }else {
                System.out.println("Puoi riprovare a trovare il numero 🥲🥲");
            }
        }while( userGuess != number && trial < trials);
    System.out.println("I tentativi sono finiti. Seleziona dal menu");
    getReadyForGame(in, trials,maxRange);
    }

    private static void impostaTentativi (Scanner in) {
        System.out.println("Quanti tentativi vuoi fare? ");
        int tentativi = in.nextInt();
        System.out.println("numero di tentativi aggiornato a "+ tentativi);
        getReadyForGame(in, tentativi, 9);
    }

    private static void impostaRange (Scanner in) {
        System.out.println("Seleziona il numero massimo del range? ");
        int range = in.nextInt();
        System.out.println("Range aggiornato a "+ range);
        getReadyForGame(in, 3, range);
    }

    private static void ripristinaTentativiERange (Scanner in) {
        System.out.println("Tentativi e Range sono ripristinati come l'origine ");

        getReadyForGame(in, 3,9);
    }


    private static double[] recuperaNumeri (Scanner in){
        System.out.println("Quanti numeri vuoi inserire: ");
        int count = in.nextInt();
         double[] numeri = new double[count];
        for(int i=0 ; i<count; i++){
            System.out.println("Interisca il numero dell'indice  " + (i+1));
            numeri[i] = in.nextDouble();
        }
        stampaNumeri("I numeri nella lista sono: ",numeri);
        pickTheBiggest(numeri);
        return numeri;
    }

    private static void stampaNumeri (String msg, double[] numerii){
        System.out.println(msg);
        for(int i=0 ; i<numerii.length; i++){
            System.out.print(numerii[i]);
            if(i<numerii.length -1){
                System.out.print(", ");
            }
//            System.out.println("Il numero dell'indice  " + (i+1) + "  Vale a " + numerii[i]);

        }
    }

    private static double pickTheBiggest (double[] numeri) {
        double theBiggestNumber = 0;
        double theSmallestNumber = 0;
        ArrayList<Double> numeriPari = new ArrayList<Double>();
        ArrayList<Double> numeriDispari = new ArrayList<Double>();
        for(int i=0; i<numeri.length; i++) {
            if(numeri[i] > theBiggestNumber){
                theBiggestNumber = numeri[i];
            }
            if(numeri[i] < theSmallestNumber) {
                theSmallestNumber = numeri[i];
            }
            if(numeri[i]%2 == 0){
                numeriPari.add(numeri[i]);
            }else {
                numeriDispari.add(numeri[i]) ;
            }

        System.out.println("\n The biggest number vale a " + theBiggestNumber);
        System.out.println("The biggest number vale a " + theSmallestNumber);
//        stampaNumeri("I numeri pari sono: ",numeriPari);
//        stampaNumeri("I numeri dispari sono: ",numeriDispari);
        }
        return theBiggestNumber;
    }

    private static double recuperaPrezzoTotale (double importoPrestito, double interested, int anni) {

//        double CalcoloDiInteresseTotale = interested * anni; // 3 * 7.68
//        double CalcoloDiInteresseTotaleDaPagare = (importoPrestito / 100 ) * CalcoloDiInteresseTotale;

        double prezzoTotaleDaPagare = importoPrestito;

        for(int i =0; i<anni;i++){
            double interesse = prezzoTotaleDaPagare * (interested/100);
//            System.out.println("Interesse anno n. "+ i + " Vale a: " + interesse);
            prezzoTotaleDaPagare = prezzoTotaleDaPagare + interesse;
//            prezzoTotaleDaPagare = importoPrestito + ((prezzoTotaleDaPagare / 100 ) * interested);
//            System.out.println("Totale per anno n. "+ i + " Vale a: " + prezzoTotaleDaPagare);
        }

//        return  CalcoloDiInteresseTotaleDaPagare + importoPrestito;
        return prezzoTotaleDaPagare;
    }

    private static int recuperaValore (String msg, Scanner in) {
        System.out.println(msg);

        return in.nextInt();
    }

    private static void stampaValore (int valore){
        System.out.println("Il  valore e` " + valore);
    }

    private static String recuperaMsg(String msg, Scanner in) {
        System.out.println(msg);
        return in.nextLine();
    }
}

