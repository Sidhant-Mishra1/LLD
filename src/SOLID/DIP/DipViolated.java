package SOLID.DIP;

public class DipViolated {

    public class Product{

        public String name;
        public double price;

        public Product(String name, double price){
            this.name = name;
            this.price = price;
        }
    }

    public class DatabaseUpdator{

        public void saveToSqlDb(){
            System.out.println("Saving to SQL Database.....");
        }

        public void saveToMongoDb(){
            System.out.println("Saving to MongoDb Database...");
        }

    }

    public static void main(){

        DipViolated DipViolated = new DipViolated();
        DipViolated.Product Product = DipViolated.new Product("Maggie",15);
        DipViolated.DatabaseUpdator DatabaseUpdator = DipViolated.new DatabaseUpdator();
        DatabaseUpdator.saveToSqlDb();
        DatabaseUpdator.saveToMongoDb();
        
    }
}
