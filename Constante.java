public class Constante implements ExpressionBooleenne{
    
    public static final Constante VRAI = new Constante(true);
    public static final Constante FAUX = new Constante(false);

    private final Variable delagate;

    private Constante(boolean valeur) {
        this.delagate = new Variable(valeur);
    }

    @Override
    public boolean evalue() {
        return delagate.evalue();
    }

    @Override
    public void affiche() {
        delagate.affiche();
    }
}
