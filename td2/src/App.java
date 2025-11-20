import main.Annotations.InfosGen;
import main.Annotations.InfosDev;

public class App {

    @InfosGen(NomAuteur = "Doe", PrenomAuteur = "John", SeanceCreation = 2, GroupeTD = InfosGen.GroupeTD.DEUX)
    @InfosDev(EtatQualite = InfosDev.EtatQualite.FINALISEE, EtatTest = true, EtatAutomatisation = true)
    public App() {
        dernierResultat = 0;
    }

    @InfosGen(NomAuteur = "Doe", PrenomAuteur = "John", SeanceCreation = 2, GroupeTD = InfosGen.GroupeTD.DEUX)
    private double dernierResultat;

    @InfosDev(EtatQualite = InfosDev.EtatQualite.FINALISEE, EtatTest = true, EtatAutomatisation = false)
    @InfosGen(NomAuteur = "Doe", PrenomAuteur = "John", SeanceCreation = 2, GroupeTD = InfosGen.GroupeTD.DEUX)
    public void resetDernierResultat() {
        dernierResultat = 0;
    }

    @InfosDev(EtatQualite = InfosDev.EtatQualite.FINALISEE, EtatTest = true, EtatAutomatisation = false)
    @InfosGen(NomAuteur = "Doe", PrenomAuteur = "John", SeanceCreation = 2, GroupeTD = InfosGen.GroupeTD.DEUX)
    public double getDernierResultat() {
        return dernierResultat;
    }

    @InfosDev(EtatQualite = InfosDev.EtatQualite.PARTIELLE, EtatTest = false, EtatAutomatisation = false)
    @InfosGen(NomAuteur = "Doe", PrenomAuteur = "John", SeanceCreation = 2, GroupeTD = InfosGen.GroupeTD.DEUX)
    // Méthode pour additionner deux nombres
    public void additionner(double a, double b) {
        dernierResultat = a + b;
        System.out.println("Résultat = " + dernierResultat);
    }

    @InfosDev(EtatQualite = InfosDev.EtatQualite.COMPLETE, EtatTest = false, EtatAutomatisation = false)
    @InfosGen(NomAuteur = "Doe", PrenomAuteur = "John", SeanceCreation = 2, GroupeTD = InfosGen.GroupeTD.DEUX)
    // Méthode pour soustraire deux nombres
    public void soustraire(double a, double b) {
        dernierResultat = a - b;
        System.out.println("Résultat = " + dernierResultat);
    }

    @InfosDev(EtatQualite = InfosDev.EtatQualite.FINALISEE, EtatTest = true, EtatAutomatisation = false)
    @InfosGen(NomAuteur = "Doe", PrenomAuteur = "John", SeanceCreation = 2, GroupeTD = InfosGen.GroupeTD.DEUX)
    // Méthode pour multiplier deux nombres
    public void multiplier(double a, double b) {
        dernierResultat = a * b;
        System.out.println("Résultat = " + dernierResultat);
    }

    @InfosDev(EtatQualite = InfosDev.EtatQualite.FINALISEE, EtatTest = true, EtatAutomatisation = false)
    @InfosGen(NomAuteur = "Doe", PrenomAuteur = "John", SeanceCreation = 2, GroupeTD = InfosGen.GroupeTD.DEUX)
    // Méthode pour diviser deux nombres
    public void diviser(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division par zéro");
        }
        dernierResultat = a / b;
        System.out.println("Résultat = " + dernierResultat);
    }

    @InfosDev(EtatQualite = InfosDev.EtatQualite.COMPLETE, EtatTest = false, EtatAutomatisation = false)
    @InfosGen(NomAuteur = "Doe", PrenomAuteur = "John", SeanceCreation = 2, GroupeTD = InfosGen.GroupeTD.DEUX)
    public static void main(String[] args) {
        App calc = new App();
        calc.additionner(5, 3);
        calc.soustraire(5, 3);
        calc.multiplier(5, 3);
        calc.diviser(6, 3);
    }
}
