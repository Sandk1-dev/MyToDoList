package ToDoListe;
import javax.swing.JOptionPane;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.IOException;
import java.io.FileWriter;
public class ToDo {
    public static void main(String[] args) {
        Aufgaben listeAufgaben = new Aufgaben();
        String[] auswahl = new String[] {"Hinzufügen", "Leeren", "Schließen"};
        int eingabe;
        String aufgabenSpeicher = "";
        try(BufferedReader leser = new BufferedReader(new FileReader("liste.txt"))){
            Aufgabe aufgabe;
            do{
                aufgabe = new Aufgabe(leser.readLine());
                if(aufgabe.getBeschreibung() == null || aufgabe.getBeschreibung().equals("null")) {
                    break;
                }
                else{
                    listeAufgaben.aufgabeEinfuegen(aufgabe);
                    aufgabenSpeicher = aufgabenSpeicher + aufgabe.getBeschreibung() + "\n";
                }
            }while(aufgabe.getBeschreibung() != null);
        }catch(IOException mistake) {
            System.out.println(mistake);
        }
        do{
            eingabe = JOptionPane.showOptionDialog(null, listeAufgaben.aufgabenAnzeigen(), "ToDo", JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.INFORMATION_MESSAGE, null, auswahl, auswahl[0]);
            switch(eingabe) {
                case 0:
                    Aufgabe aufgabe;
                    do{
                        aufgabe = new Aufgabe(JOptionPane.showInputDialog(null, "Schreibe deine Aufgabe!"));
                    }while(aufgabe.getBeschreibung() == null);
                    listeAufgaben.aufgabeEinfuegen(aufgabe);
                    aufgabenSpeicher = aufgabenSpeicher + aufgabe.getBeschreibung() + "\n";
                    break;
                case 1:
                    listeAufgaben.aufgabeLeeren();
                    aufgabenSpeicher = "";
                    break;
            }
        }while(eingabe != 2);
        try(BufferedWriter schreiben = new BufferedWriter(new FileWriter("liste.txt"))) {
            schreiben.write(String.valueOf(aufgabenSpeicher));
            schreiben.close();
        }catch(IOException mistake) {
            System.out.println(mistake);
        }
    }
}
