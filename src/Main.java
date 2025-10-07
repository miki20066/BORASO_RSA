public class Main {
    public static void main(String[] args) {

        int p = 3;
        int q = 11;
        int e = 3;

        int[] chiavePriv = new int[2];
        int[] chiavePub = new int[2];


        int n = p * q;
        chiavePriv[1] = n;
        chiavePub[1] = n;
        chiavePub[0] = e;

        int fEulero = (p - 1) * (q - 1);


        int d = calcolaD(e, fEulero);
        chiavePriv[0] = d;

        System.out.println("Chiave pubblica: e=" + chiavePub[0] + ", n=" + chiavePub[1]);
        System.out.println("Chiave privata: d=" + chiavePriv[0] + ", n=" + chiavePriv[1]);
    }


    public static int calcolaD(int e, int phi) {
        int d = 1;
        while ((d * e) % phi != 1) {
            d++;
        }
        return d;
    }
}
