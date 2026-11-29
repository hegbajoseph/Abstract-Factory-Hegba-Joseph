package abstractfactory;

public class ProduitA2 extends ProduitA {

    public ProduitA2() {
    }

    @Override
    public void methodeproduitA() {
        System.out.println("je suis un produit de type A2");
        System.out.println("produitA2.methodeproduitA()");
    }
}