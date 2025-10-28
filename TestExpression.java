public class TestExpression {
    public static void main(String[] Args) {
        Variable v = new Variable(true);
        ExpressionBooleenne e = new ExpressionBinaire(new Non(v),
                                    new OperateurOu(),
                                    Constante.FAUX);
        e.affiche(); System.out.println(); // affiche (NON(VRAI) OU FAUX)
        System.out.println(e.evalue()); // affiche : false
        v.setValeur(false);
        System.out.println(e.evalue()); // affiche : true
    }
}
