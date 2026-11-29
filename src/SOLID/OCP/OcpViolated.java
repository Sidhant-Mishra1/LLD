package SOLID.OCP;

public class OcpViolated {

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

        OcpViolated OcpViolated = new OcpViolated();
        OcpViolated.Product Product = OcpViolated.new Product("Maggie",15);
        OcpViolated.DatabaseUpdator DatabaseUpdator = OcpViolated.new DatabaseUpdator();
        DatabaseUpdator.saveToSqlDb();
        DatabaseUpdator.saveToMongoDb();
        
    }
}
