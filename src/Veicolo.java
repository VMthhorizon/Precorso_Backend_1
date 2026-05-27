public class Veicolo {
    public String marca;
    public String modello;
    public int annoDiProduzione;
    public boolean inMovimento;

    public Veicolo(String marca, String modello, int annoDiProduzione) {

        this.marca = marca;
        this.modello = modello;
        this.annoDiProduzione = annoDiProduzione;
        this.inMovimento = true;
    }

    public void print() {
        System.out.println("MARCA VEICOLO: " + this.marca);
        System.out.println("MODELLO VEICOLO: " + this.modello);
        System.out.println("ANNO DI PRODUZIONE VEICOLO: " + this.annoDiProduzione);
        if (inMovimento) {

            System.out.println("IN MOVIMENTO: " + this.inMovimento);
        } else {
            System.out.println("FERMO " + this.inMovimento);

        }
    }

}
