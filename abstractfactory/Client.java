package abstractfactory;

public class Client {

    public static void main(String[] args) {
        System.out.println("=== Factory1 ===");
        construire(new Factory1());

        System.out.println();
        System.out.println("=== Factory2 ===");
        construire(new Factory2());
    }

    // Le client ne connait que AbstractFactory et les produits abstraits
    private static void construire(AbstractFactory fabrique) {
        ProduitA a = fabrique.createProduitA();
        ProduitB b = fabrique.createProduitB();
        ProduitC c = fabrique.createProduitC();

        a.methodeproduitA();
        b.methodeproduitB();
        c.methodeproduitC();
    }
}
