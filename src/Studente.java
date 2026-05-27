public class Studente {
    public String nome;
    public String cognome;
    public int[] voti;

    public Studente(String nome, String cognome) {
        this.nome = nome;
        this.cognome = cognome;
        this.voti = new int[5];
    }

    public int mediaVoti() {
        int sum = 0;
        int media = 0;
        for (int i = 0; i < voti.length; i++) {
            sum += voti[i];
            media = sum / voti.length;
        }
        return media;
    }

    public void studentDetails() {
        System.out.println("NOME:" + this.nome);
        System.out.println("COGNNOME:" + this.cognome);
        System.out.println("MEDIA VOTI:" + this.mediaVoti());
    }

}
