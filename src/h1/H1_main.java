package h1;

public class H1_main {

    public static void main(String[] args) {

        PrioListe liste = new PrioListe();

        Patient A = new Patient("A", 1);
        Patient B = new Patient("B", 0);
        Patient C = new Patient("C", 5);
        Patient D = new Patient("D", 7);

        liste.addPatient(A);
        liste.addPatient(B);
        liste.addPatient(C);
        liste.addPatient(D);

        Patient next = liste.getNextPatient();
        System.out.println("Nächster Patient: " + next.name);

        int pos = liste.getPosition(A);
        System.out.println("Position von A: " + pos);
    }
}