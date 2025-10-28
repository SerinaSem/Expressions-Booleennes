public class Variable implements ExpressionBooleenne {
    
    private boolean valeur;

    public Variable(boolean valeur) {
        this.valeur = valeur;
    }

    void setValeur(boolean valeur) {
        this.valeur = valeur;
    }

     @Override
    public boolean evalue() {
        return valeur;
    }

    @Override
    public void affiche(){
        if (valeur) {
            System.out.print("VRAI");
        } else {
            System.out.print("FAUX");
        }
    }
}
