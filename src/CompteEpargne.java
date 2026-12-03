
public class CompteEpargne extends CompteBancaire {

    protected static double tauxInteret = 6;
    protected static double fraisVirement = 20;

    public CompteEpargne() {
        super();
    }

    public CompteEpargne(double solde) {
        super(solde);
    }

    public void calculInteret() {
        solde += solde * (tauxInteret / 100);
    }

    public void effectuerVirement(CompteBancaire cpt, double montant) {
        if (cpt.getClass().getName().equals("CompteEpargne")) {
            cpt.depot(montant);
            this.retrait(montant);
        } else if (cpt.getClass().getName().equals("ComptePayant")) {
            cpt.depot(montant);
            retrait(montant);
            retrait(fraisVirement);
        }
    }
}
