public class Mitjana extends Thread {

    private int[] numeros;
    private int inici;
    private int fi;

    private double resultat;

    public Mitjana(int[] array, int inici, int fi) {
        setNumeros(array);
        setInici(inici);
        setFi(fi);
    }

    public int[] getNumeros() {
        return numeros;
    }

    public void setNumeros(int[] numeros) {
        this.numeros = numeros;
    }

    public int getInici() {
        return inici;
    }

    public void setInici(int inici) {
        this.inici = inici;
    }

    public int getFi() {
        return fi;
    }

    public void setFi(int fi) {
        this.fi = fi;
    }

    public double getResultat() {
        return resultat;
    }

    public void setResultat(double resultat) {
        this.resultat = resultat;
    }

    @Override
    public void run() {
        long suma = 0;  // així no hi ha errors d'arrodoniment mentre es suma
        for (int i = inici; i <= fi; i++) {
            suma += numeros[i];
        }
        // (double) perquè la divisió d'enters tallaria els decimals
        resultat = (double) suma / (fi - inici + 1);
    }
}