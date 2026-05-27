public class Libro {

    public String titolo;
    public String autore;
    public int pagine;

    public Libro(String titolo, String autore, int pagine) {
        this.titolo = titolo;
        this.autore = autore;
        this.pagine = pagine;
    }

    public void bookDetails() {
        System.out.println("TITOLO:" + this.titolo);
        System.out.println("AUTORE:" + this.autore);
        System.out.println("NUMERO DI PAGINE:" + this.pagine);
    }
}
