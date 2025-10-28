public class ExpressionBinaire implements ExpressionBooleenne {
    private final ExpressionBooleenne exp1, exp2;
    private final OperateurBinaire op;

    public ExpressionBinaire(ExpressionBooleenne e1, OperateurBinaire o, ExpressionBooleenne e2) {
        exp1 = e1; exp2 = e2; op = o;
    }

    @Override
    public boolean evalue() {
        return op.applique(exp1.evalue(), exp2.evalue());
    }

    @Override
    public void affiche() {
        System.out.print("(");
        exp1.affiche();
        System.out.print(" " + op.getName() + " ");
        exp2.affiche();
        System.out.print(")");
    }
    
}
