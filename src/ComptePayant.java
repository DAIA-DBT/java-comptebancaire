public class ComptePayant extends CompteBancaire {
    public static double fraisOperation = 5;
    public static double fraisGestion = 200;
    public static double fraisVirement = 10;
    //
    public ComptePayant(){
        super();
    }
    public ComptePayant(double solde){
        super(solde);
    }

    @Override 
    public double depot(double montant) {
        solde += montant;
        super.retrait(fraisOperation);
        //
        return solde;
    }

    @Override 
    public boolean  retrait(double montant) {
        if(super.retrait(montant)) {
            super.retrait(fraisOperation);
            return true;
        }
        
        //
        return true;
    }

    public double appliquerFraisGestion() {
        super.retrait(fraisGestion);
        //
        return solde;
    }

    public void effectuerVirement(CompteBancaire cpt, double montant) {
        if(cpt instanceof ComptePayant) {
            if(this.retrait(fraisVirement))
                if(this.retrait(montant)){
                    cpt.depot(montant);
                }
            
        } else if(cpt instanceof CompteEpargne) {
            if(this.retrait(montant)){
                    cpt.depot(montant);
                }
        }
    }


}
