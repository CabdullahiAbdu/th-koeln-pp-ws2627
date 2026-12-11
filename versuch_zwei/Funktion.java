public class Funktion {
    public static void main(String[] args) {


        double sx = 2.0; //x-Stelle des akutellen bekannten Minimums
        double sxfunktion = (20 * sx * sx) - (100 * sx) + 129.5; //Wert des aktuell bekannten Miminums f(x)
        int sxquant = (int) Math.floor(sxfunktion);

        for (int schritt = 0; schritt <= 20; schritt++) {

            double x = 2.0 + (schritt/10.0); //x im Intervall von 2 bis 4 in 0,1 Schritten

            double funktionswert = (20 * x * x) - (100 * x) + 129.5; //Gegebene Funktion mit Funktionswert f(x)

            int quantisiert = (int) Math.floor(funktionswert); //Abgerundeter Ganzzahlwert int, Math.floor rundet ab und (int) castet die Zahl von double in int

            System.out.printf(
                "x = %.1f | f(x) = %.2f | quantisiert = %d%n",
                x, funktionswert, quantisiert
            );

            if(funktionswert < sxfunktion){ //neuer kleineres Minimum von f(x)/Funktionswert
                sx = x;
                sxfunktion = funktionswert;
                sxquant = quantisiert;
            }

            if(schritt == 5){ //Ausgabe "Minimum!" bei x = 2,5
                System.out.println("Minimum!");
            }
            
        }

        System.out.printf("Minimum bei x = %.1f | f(x) = %.2f | quantisiert = %d%n",
            sx, sxfunktion, sxquant
        );
    }
}