package SOLID.SRP;
import java.util.ArrayList;

public class SRP_violated {

    public class Product {

        public String Name;
        public double Price;

        public Product(String Name, double Price) {
            this.Name = Name;
            this.Price = Price;
        }
    }
    
    public class shoppingCart {

        private ArrayList<Product>Products=new ArrayList<>();

        public void addProduct(Product p){
            Products.add(p);
        }

        public ArrayList<Product>getProduct(){
            return Products;
        }

        public double calculateTotalPrice(){
            double totalPrice = 0;

            for(int i=0;i<Products.size();i++){
                totalPrice+=Products.get(i).Price;
            }

            return totalPrice;
        }

        public void printInvoice(){

            for(int i=0;i<Products.size();i++){
                System.out.println(Products.get(i).Name + " " + Products.get(i).Price);
            }

            System.out.println("Total: $" + calculateTotalPrice());
        }

        public void saveToDatabase(){

            System.out.println("Saving to Database....");

        }

    }

public static void main(){

    SRP_violated SRP_violated = new SRP_violated();

    SRP_violated.Product product1 = SRP_violated.new Product("Dairy Milk",30);
    SRP_violated.Product product2 = SRP_violated.new Product("Maggie",20);
    SRP_violated.shoppingCart shoppingCart = SRP_violated.new shoppingCart();
    shoppingCart.addProduct(product1);
    shoppingCart.addProduct(product2);
    System.out.println(shoppingCart.calculateTotalPrice());
    shoppingCart.printInvoice();
    shoppingCart.saveToDatabase();

}

}

