import java.util.Scanner;

public class Port {
    public static void main(String[] args) throws Exception {
        
        Scanner scanner = new Scanner(System.in); //Einlesen der Usereingabe vom Terminal
        String antwort; //Antwort als Strinf initialiseren
        
        do { // do-while Schleife, damit Anfangs Eingabe vom User Erfolgt

            int port = -1; //initialisieren vom Port, anfangs mit ungültiger Nummer
            
            do {
                System.out.print("Portnummer eingeben (0 bis 65535): ");

                if (scanner.hasNextInt()==true) { //prüft ob die Eingabe als int gelesen werden kann, gibt boolean (true o false) zurück
                    
                    port = scanner.nextInt(); //Eingabe ist gültiger int wert und wird variable port zugewiesen

                    if ((port < 0 || port > 65535)==true) { //Portnummer ist ausßerhalb des gültigen Bereichs
                        System.out.println("Die Zahl liegt außerhalb des Bereichs.");
                    }
                } else {
                    System.out.println("Bitte eine ganze Zahl eingeben."); //Portnummer ist ungültig zb bei String Eingabe
                }

                scanner.nextLine(); //verbraucht den Rest der aktuelen Zeile zb. Leerzwichen oder zeilenumbruch

            } while ((port < 0 || port > 65535)==true); //Solange Port außerhalb des bereichs wird die do-while ausgeführt, hier : Eingabe einer Portnummer

            
            if ((port <= 1023)==true) { //Port ist gültig und im Bereich der well known-ports (definiert durch Aufgabe)
                System.out.println("well-known port");

                switch(port){
                    case 21:
                        System.out.println("Dienst: FTP");
                        break;
                    case 23:
                        System.out.println("Dienst: Telnet");
                        break;
                    case 25:
                        System.out.println("Dienst: SMTP");
                        break;
                    case 80:
                        System.out.println("Dienst: HTTP");
                        break;
                    case 143:
                        System.out.println("Dienst: IMAP");
                        break;
                    default:
                        System.out.println("Sonstiger Dienst");
                }

            } else if ((port <= 49151)==true) { //Port ist gültig und im registered Bereich
                System.out.println("registered port");
            } else {
                System.out.println("dynamic port"); //Port im dynamic Bereich, also außerhalb port > 49151
            }

            do { //solange keine Antwort gegeben wurde (J = weitere Eingabe und N für beenden) wird Eingabe verlangt
                System.out.print("Weitere Portnummer prüfen? (j/n): ");
                antwort = scanner.nextLine().trim(); //Liest die Antowrt als String ein, falls String und .trim() gibt einen bereinigten String ohne unnötige Leerzeichen
            } while ((!antwort.equalsIgnoreCase("j") && !antwort.equalsIgnoreCase("n"))==true); //Solange kein J oder N als Eingabe erfolgt wird erneut gefragt, es vergleicht Inhalt von String unabhängig von Groß-Kleinschreibung mit J oder N

        } while (antwort.equalsIgnoreCase("j")==true); //Programm fängt von Vorne an, da J ausgewählt wurde

        System.out.println("Programm beendet."); //do- while Schleife wurde beendet, Ausgabe
        scanner.close(); //Scanner wird beendet
        
    }

}