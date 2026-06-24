package ToDoListe;
public class Aufgabe{
    private String beschreibung;
    public Aufgabe(String aufgabenBeschreibungEingabe) {
        this.beschreibung = aufgabenBeschreibungEingabe;
    }
    public String getBeschreibung() {
        return this.beschreibung;
    }
    public void setAufagabe(String beschreibungEingabe) {
        this.beschreibung = beschreibungEingabe;
    }
}