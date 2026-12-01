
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

    public void depot(double montant) {
        solde += montant;
    }

    public void retrait(double montant) {
        solde -= montant;
    }

    @Override
    public String toString() {
        return "le solde est : " + solde;
    }
}
