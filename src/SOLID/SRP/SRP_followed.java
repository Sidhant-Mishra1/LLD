package SOLID.SRP;
import java.util.ArrayList;

public class SRP_followed {

    public class Product{

        public String Name;
        public double Price;

        public Product(String Name,double Price){
            this.Name=Name;
            this.Price=Price;
        }

    }
    public class shoppingCart{

        private ArrayList<Product>Products=new ArrayList<>();

        public void addProduct(Product Product){
            Products.add(Product);
        }

        public ArrayList<Product> getProduct(){
            return Products;
        }

    }

    public class priceCalculator{

        public double calculateTotalPrice(shoppingCart cart){

            double totalPrice=0;

            ArrayList<Product>Products = cart.getProduct();

            for(int i=0;i<Products.size();i++){
                totalPrice += Products.get(i).Price; 
            }

            return totalPrice;

        }
    }

    public class invoicePrinter{

        public void printInvoice(shoppingCart cart, priceCalculator priceCalculator){

            ArrayList<Product>Products = cart.getProduct();

            for(int i=0;i<Products.size();i++){
                System.out.println(Products.get(i).Name + " " + Products.get(i).Price);
            }

            System.out.println(priceCalculator.calculateTotalPrice(cart));
        }
    }

    public class databaseUpdator{

        public void saveToDb(){
            System.out.println("Saving to database....");
        }

    }

    public static void main(){

        SRP_followed SRP_followed = new SRP_followed();
        SRP_followed.Product Product1 = SRP_followed.new Product("Dairy Milk",30);
        SRP_followed.Product Product2 = SRP_followed.new Product("Maggie",15);
        SRP_followed.shoppingCart cart = SRP_followed.new shoppingCart();
        cart.addProduct(Product1);
        cart.addProduct(Product2);
        SRP_followed.priceCalculator priceCalculator = SRP_followed.new priceCalculator();
        System.out.println(priceCalculator.calculateTotalPrice(cart));
        SRP_followed.invoicePrinter invoicePrinter = SRP_followed.new invoicePrinter();
        invoicePrinter.printInvoice(cart, priceCalculator);
        SRP_followed.databaseUpdator databaseUpdator = SRP_followed.new databaseUpdator();
        databaseUpdator.saveToDb();
        
    }
}
