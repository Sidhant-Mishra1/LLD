package SOLID.DIP;

public class DipFollowed {

    abstract class Database{

        abstract void save();

    }

    public class SqlDb extends Database{

        @Override

        public void save(){

            System.out.println("Saving to SQLDb...");

        }
    }

    public class MongoDb extends Database{

        @Override

        public void save(){
            
            System.out.println("Saving to MongoDb...");

        }
    }

    public class DatabaseUpdator {

        Database Db;

        public DatabaseUpdator(Database Db){

            this.Db = Db;

        }

        void update(){

            Db.save();

        }

    }

    public static void main(){

        DipFollowed dipFollowed = new DipFollowed();
        DipFollowed.Database sqlDb = dipFollowed.new SqlDb();
        DipFollowed.Database mongoDb = dipFollowed.new MongoDb();

        DipFollowed.DatabaseUpdator dbUpdator = dipFollowed.new DatabaseUpdator(sqlDb);
        dbUpdator.update();
        
    }
}
