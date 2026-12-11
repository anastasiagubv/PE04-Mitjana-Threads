    public class App {
        public static void main(String[] args) {
            App s = new App();
            s.start();
        }

        int[] numeros = new int[10000];

        public void start() {
            // omplir l'array
            for (int i = 0; i < numeros.length; i++) {
                numeros[i] = (int) (Math.random() * 10) + 1;
            }

            Mitjana fil1 = new Mitjana(numeros, 0, 1999);
            Mitjana fil2 = new Mitjana(numeros, 2000, 3999);
            Mitjana fil3 = new Mitjana(numeros, 4000, 5999);
            Mitjana fil4 = new Mitjana(numeros, 6000, 7999);
            Mitjana fil5 = new Mitjana(numeros, 8000, 9999);

            fil1.start();
            fil2.start();
            fil3.start();
            fil4.start();
            fil5.start();

            try {
                fil1.join();
                fil2.join();
                fil3.join();
                fil4.join();
                fil5.join();
            } catch (InterruptedException e) {
                System.out.println("Error: " + e.getMessage());
            }

            double mitjanaFils = (fil1.getResultat() + fil2.getResultat() + fil3.getResultat() + fil4.getResultat()
                    + fil5.getResultat()) / 5;
            
            // Mitjana al fil principal, recorrent tot l'array
            long suma = 0;
            for (int i = 0; i < numeros.length; i++) {
                suma += numeros[i];
            }
            double mitjanaPrincipal = (double) suma / numeros.length;

            System.out.println("Mitjana amb fils: " + mitjanaFils);
            System.out.println("Mitjana al fil principal: " + mitjanaPrincipal);

            // Es compara amb tolerància perquè els double poden diferir en l'últim decimal
            if (Math.abs(mitjanaFils - mitjanaPrincipal) < 0.0001) {
                System.out.println("Els resultats són iguals");
            } else {
                System.out.println("Els resultats són diferents");
            }
        }
    }
