package SOLID.ISP;

public class IspFollowed {
    abstract class TwoDimensionalShape{

        abstract public void area(); 

    }

    abstract class ThreeDimensionalShape{
        
        abstract public void area();
        abstract public void volume();

    }

    public class Square extends TwoDimensionalShape{

        @Override

        public void area(){

            System.out.println("Calculating area of Square");

        }

    }

    public class Cube extends ThreeDimensionalShape{

        @Override

        public void area(){

            System.out.println("Calculating area of Cube");

        }

        public void volume(){

            System.out.println("Calculating volume of Cube");

        }
    }

    public static void main(){

        IspFollowed ispFollowed = new IspFollowed();
        IspFollowed.TwoDimensionalShape square = ispFollowed.new Square();
        IspFollowed.ThreeDimensionalShape cube = ispFollowed.new Cube();

        square.area();
        cube.area();
        cube.volume();
    }

}
