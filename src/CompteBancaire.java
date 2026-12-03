
public class CompteBancaire {

    protected double solde;
    protected int id;
    public static int idCompteGlobal = 0;

    public CompteBancaire() {
        idCompteGlobal++;
        id = idCompteGlobal;
        solde = 0;
    }

    public CompteBancaire(double solde) {
        this();
        //
        if (solde >= 0) {
            this.solde = solde;
        }

    }

    public void setSolde(double solde) {
        if (solde >= 0) {
            this.solde = solde;
        }
    }

    public double getSolde() {
        return this.solde;
    }

    public double getId() {
        return this.id;
    }

    public double depot(double montant) {
        solde += montant;
        //
        return solde;
    }

    public boolean  retrait(double montant) {
        if (solde < montant ) {
        System.out.println("Le compte doit etre superieur ou egale 0");
            return false;
        } else solde -= montant;
        //
        return true;
    }

    @Override
    public String toString() {
        return "le solde est : " + solde;
    }
}
