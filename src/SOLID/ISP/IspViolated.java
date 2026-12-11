package SOLID.ISP;

public class IspViolated {

    abstract class Shape{

        abstract void area();
        abstract void volume();

    }

    public class Cube extends Shape{

        @Override

        public void area(){

            System.out.println("Calculating area of cube");

        }

        public void volume(){

            System.out.println("Calculating volume of cube");

        }

    }

    public class Square extends Shape{

        @Override

        public void area(){

            System.out.println("Calculating area of Square");

        }

        public void volume(){

            throw new IllegalArgumentException("Cannot Calculate volume for a square");

        }
    }

    public static void main(){

        IspViolated ispViolated = new IspViolated();

        IspViolated.Shape cube = ispViolated.new Cube();

        IspViolated.Shape square = ispViolated.new Square();

        cube.area();
        cube.volume();
        square.area();
        square.volume();
    }
}
