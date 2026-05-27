import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Inserisci un numero da 1 a 7");
        int day = scanner.nextInt();

        String lett = switch (day) {
            case 1 -> "LUN";
            case 2 -> "MAR";
            case 3 -> "MER";
            case 4 -> "GIO";
            case 5 -> "VEN";
            case 6 -> "SAB";
            case 7 -> "DOM";
            default -> "NUMERO NON VALIDO";
        };
        System.out.println("GIORNO DELLA SETTIMANA " + lett);

        System.out.println("INSERISCI UN NUMERO da 1 a 5");

        int i = scanner.nextInt();
        int sum = 0;

        while (i < 5) {
            sum += i;
            i++;
        }
        System.out.println(sum);


//        1)IF scrivere un programma che chieda all'utente di inserire dei numeri e determinare il piu grande dei tre
//        2)SWITCH scrivi un prigramma che chieda all'utnte di inserire un 2 numeri ed un operazione e che poi stampi il risultato dell'operazione
//        3)WHILE scrivi un programma che chieda all'utente di inserire dei numeri e conti quanti di questo sono pari, chiede numeri fino a quando non viene inserito lo 0
//        4) scrivi un programma che chieda di inserire all'utente 10 numeri ed inserirli nell'array, inoltre il programma deve stampare la media dei numeri inseriti e stampare il valore piu grande

//                                         ------------------------------------------------ESERCIZIO NUMERO 1---------------------------------------------


        System.out.println("INSERISCI IL PRIMO NUMERO");
        int x = scanner.nextInt();
        System.out.println("INSERISCI IL SECONDO NUMERO");
        int y = scanner.nextInt();
        System.out.println("INSERISCI IL TERZO NUMERO");
        int z = scanner.nextInt();

        if (x > y && x > z) {
            System.out.println(x);
        } else if (y > x && y > z) {
            System.out.println(y);
        } else if (z > x && z > y) {
            System.out.println(z);

        }

//        ------------------------------------------------ESERCIZIO NUMERO 2---------------------------------------------


        System.out.println("INSERISCI IL PRIMO NUMERO");
        int a = scanner.nextInt();
        System.out.println("INSERISCI IL SECONDO NUMERO");
        int b = scanner.nextInt();
        System.out.println("INSERISCI UN OPERATORE");
        String oper = scanner.next();

        switch (oper) {
            case "+" -> System.out.println("ADDIZIONE " + (a + b));
            case "-" -> System.out.println("SOTTRAZIONE " + (a - b));
            case "/" -> System.out.println("DIVISIONE " + (a / b));
            case "*" -> System.out.println("MOLTIPLICAZIONE " + (a * b));
            default -> System.out.println("OPERATORE NON VALIDO");
        }


//        ------------------------------------------------ESERCIZIO NUMERO 3---------------------------------------------


        int count = 0;

        while (true) {
            System.out.println("INSERISCI UN NUMERO");
            int c = scanner.nextInt();
            if (c % 2 == 0) count++;
            System.out.println("I NUMERI PARI FINO AD ORA SONO: " + count);
            if (c == 0) break;
        }


//        ------------------------------------------------ESERCIZIO NUMERO 4---------------------------------------------


        int[] array = new int[10];
        int total = 0;
        int massimo = array[0];

        System.out.println("INSERISCI 10 NUMERI");
        for (int k = 0; k < array.length; i++) {
            array[k] = scanner.nextInt();
            total += array[k];

        }
        for (int j = 0; j < array.length; i++) {
            if (array[j] > massimo) {
                massimo = array[j];
            }
        }
        System.out.println("LA MEDIA E':" + (total / array.length));
        System.out.println("IL NUMERO PIU GRANDE E'" + (massimo));

        Veicolo audi = new Veicolo("audi", "A3", 1998);
        Veicolo BMW = new Veicolo("BMW", "R7", 2002);

        audi.print();
        BMW.print();

//----------------------------------------------------ESERCIZI-----------------------------------------------------------------------------
//
//1) Crea una classe libro con i seguenti attributi: titolo, autore, numero di pagine:
//        bisogna creare un costruttore,
//                crea un metodo che stampi tutti i dettagli del libro,
//                nella classe main crea due oggetti libro e richiamare il loro metodo stampa con i dettagli
//
//
//2) Crea una classe conto bancario con i seguenti attributi: numero di conto e saldo.
// Crea un costruttore con il numero di conto (preferibilmente random) e imposti il saldo a 0,
// Aggiungi dei metodi per depositare e prelevare denaro dal conto con dei controlli, ad esempio se il conto è a 0 in rosso
// Aggiungi inoltre un metodo stampa saldo per stampare il saldo corrente
// Crea nel main un oggetto conto bancario e testare i metodi
//
//
//3) Crea una classe studente che abbia come attributi: nome, cognome, lista voti(array di 5),
//Creare quindi un construttore che inizializzi i campi
//Aggiungere un metodo che calcola e restituisce la media dei voti,
// aggiungre poi un metodo stampa dettagli per stampare i voti e la media dei voti
// nel main creare almeno 2 studenti per testare tutti i metodi
//
//        ----------------------------------------------------ESERCIZIO 1-----------------------------------------------------------------------------

        Libro horror = new Libro("IT", "Stephen King", 200);
        Libro fantasy = new Libro("Signore degli Anelli", "Tolkien", 1000);

        horror.bookDetails();
        fantasy.bookDetails();


//        ----------------------------------------------------ESERCIZIO 2-----------------------------------------------------------------------------

        ContoBancario g = new ContoBancario();
        ContoBancario h = new ContoBancario();

        g.deposit(545.70);
        g.withdraw(255.16);

        h.deposit(200);
        h.withdraw(140);

        g.printDetails();
        h.printDetails();

        g.withdraw(500);
        g.printDetails();

        //----------------------------------------------------ESERCIZIO 3-----------------------------------------------------------------------------

        Studente marco = new Studente("marco", "fumagalli");
        marco.voti[0] = 10;
        marco.voti[1] = 7;
        marco.voti[2] = 5;
        marco.voti[3] = 6;
        marco.voti[4] = 8;

        Studente luca = new Studente("luca", "friola");
        luca.voti[0] = 8;
        luca.voti[1] = 7;
        luca.voti[2] = 4;
        luca.voti[3] = 3;
        luca.voti[4] = 5;

        marco.studentDetails();
        luca.studentDetails();
    }
}