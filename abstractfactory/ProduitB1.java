package abstractfactory;

public class ProduitB1 extends ProduitB {

    public ProduitB1() {
    }

    @Override
    public void methodeproduitB() {
        System.out.println("je suis un produit de type B1");
        System.out.println("produitB1.methodeproduitB()");
    }
}
