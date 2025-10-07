import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int p = 3;
        int q = 11;
        int e = 3;

        int[] chiavePriv = new int[2]; // d, n
        int[] chiavePub = new int[2];  // e, n

        // Calcolo n
        int n = p * q;
        chiavePriv[1] = n;
        chiavePub[1] = n;
        chiavePub[0] = e;

        // Calcolo φ(n)
        int fEulero = (p - 1) * (q - 1);

        // Calcolo della chiave privata d
        int d = calcolaD(e, fEulero);
        chiavePriv[0] = d;

        System.out.println("Chiave pubblica: e=" + chiavePub[0] + ", n=" + chiavePub[1]);
        System.out.println("Chiave privata: d=" + chiavePriv[0] + ", n=" + chiavePriv[1]);

        // Lettura messaggio da tastiera
        Scanner scanner = new Scanner(System.in);
        System.out.print("Inserisci il messaggio da cifrare: ");
        String messaggio = scanner.nextLine();

        // Conversione del messaggio in array di numeri ASCII
        int[] messaggioAscii = new int[messaggio.length()];
        for (int i = 0; i < messaggio.length(); i++) {
            messaggioAscii[i] = (int) messaggio.charAt(i);
        }

        // Cifratura
        int[] cifrato = new int[messaggio.length()];
        for (int i = 0; i < messaggioAscii.length; i++) {
            cifrato[i] = cifra(messaggioAscii[i], chiavePub[0], chiavePub[1]);
        }

        // Stampa messaggio cifrato
        System.out.print("Messaggio cifrato: ");
        for (int val : cifrato) {
            System.out.print(val + " ");
        }
        System.out.println();

        // Decifratura
        int[] decifrato = new int[messaggio.length()];
        for (int i = 0; i < cifrato.length; i++) {
            decifrato[i] = cifra(cifrato[i], chiavePriv[0], chiavePriv[1]);
        }

        // Conversione numeri ASCII in stringa
        StringBuilder messaggioDecifrato = new StringBuilder();
        for (int val : decifrato) {
            messaggioDecifrato.append((char) val);
        }

        System.out.println("Messaggio decifrato: " + messaggioDecifrato);
    }

    // Funzione per cifrare/decifrare un numero con esponente e modulo
    public static int cifra(int base, int esponente, int modulo) {
        int risultato = 1;
        for (int i = 0; i < esponente; i++) {
            risultato = (risultato * base) % modulo;
        }
        return risultato;
    }

    // Funzione per calcolare la chiave privata d
    public static int calcolaD(int e, int phi) {
        int d = 1;
        while ((d * e) % phi != 1) {
            d++;
        }
        return d;
    }
}
