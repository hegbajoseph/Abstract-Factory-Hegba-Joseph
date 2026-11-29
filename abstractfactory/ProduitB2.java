package abstractfactory;

public class ProduitB2 extends ProduitB {

    public ProduitB2() {
    }

    @Override
    public void methodeproduitB() {
        System.out.println("je suis un produit de type B2");
        System.out.println("produitB2.methodeproduitB()");
    }
}
