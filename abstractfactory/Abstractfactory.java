package abstractfactory;

public interface AbstractFactory {
    ProduitA createProduitA();
    ProduitB createProduitB();
    ProduitC createProduitC();
}