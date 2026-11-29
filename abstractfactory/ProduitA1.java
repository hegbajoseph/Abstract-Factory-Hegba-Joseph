package abstractfactory;

public class ProduitA1 extends ProduitA {

    public ProduitA1() {
    }

    @Override
    public void methodeproduitA() {
        System.out.println("je suis un produit de type A1");
        System.out.println("produitA1.methodeproduitA()");
    }
}
