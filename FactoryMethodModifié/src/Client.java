public class Client {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        FabriqueProduit fabriqueProduit =new FabriqueProduit();
        Produit produit=null;
        // afficher un produit de tytpe A
        produit=fabriqueProduit.createProduit(fabriqueProduit.typeA);
        produit.methodeproduit();
        //afficher un produit de tytpe B
         produit=fabriqueProduit.createProduit(fabriqueProduit.typeB);
        produit.methodeproduit();
        //afficher un produit de tytpe C
         produit=fabriqueProduit.createProduit(fabriqueProduit.typeC);
        produit.methodeproduit(); 
        //afficher un produit de tytpe D
         produit=fabriqueProduit.createProduit(fabriqueProduit.typeD);
        produit.methodeproduit();


    }
}
