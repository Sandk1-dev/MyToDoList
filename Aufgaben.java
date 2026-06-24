package ToDoListe;
import java.util.ArrayList;
public class Aufgaben {
    ArrayList<Aufgabe> aufgaben = new ArrayList<Aufgabe>();
    public void aufgabeEinfuegen(Aufgabe aufgabeEingabe) {
        if(aufgabeEingabe.getBeschreibung().equals("")) {
            return;
        }
        this.aufgaben.add(aufgabeEingabe);
    }
    public String aufgabenAnzeigen() {
        String aufgabeListe = "Deine Aufgaben\n";
        for(int zaehler = 1; zaehler - 1 < this.aufgaben.size(); ++zaehler) {
            aufgabeListe = aufgabeListe + zaehler + " " +  this.aufgaben.get(zaehler - 1).getBeschreibung() + "\n";
        }
        return aufgabeListe;
    }
    public void aufgabeLeeren() {
        this.aufgaben.clear();
    }
}
