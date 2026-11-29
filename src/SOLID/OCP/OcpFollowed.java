package SOLID.OCP;

public class OcpFollowed {

    public class Product{

        public String name;
        public double price;

        public Product(String name, double price){
            this.name = name;
            this.price = price;
        }

    }

    abstract class DatabaseUpdator{

        public abstract void save();

    }

    class SqlDbUpdator extends DatabaseUpdator{

        @Override
        public void save(){
            System.out.println("Saving to SQL Database.....");
        }

    }

    class MongoDbUpdator extends DatabaseUpdator{

        @Override
        public void save(){
            System.out.println("Saving to MongoDb Database.....");
        }

    }

    public static void main(){

        OcpFollowed OcpFollowed = new OcpFollowed();
        OcpFollowed.Product product = OcpFollowed.new Product("Maggie",15);
        OcpFollowed.DatabaseUpdator sqlDbUpdator = OcpFollowed.new SqlDbUpdator();
        OcpFollowed.DatabaseUpdator mongoDbUpdator = OcpFollowed.new MongoDbUpdator();
        sqlDbUpdator.save();
        mongoDbUpdator.save();

    }
}
