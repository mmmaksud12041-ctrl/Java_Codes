public class IntegerNumber {
    private int n;        //private variable  accessible in the scope of class
    public IntegerNumber(int n){      //class constructor 
        this.n = n;
    }
    public int Square(){        //class method  Square
        return n*n;
    }
    public int Cube(){          //class method Cube
        return n*n*n;
    }
    public void Display(){        //display function
        System.out.println("Square: "+Square());
        System.out.println("Cube: "+ Cube());
    }
    public static void main(String[] args){
        int value = Integer.parseInt(args[0]);
        IntegerNumber n1 = new IntegerNumber(value);
        n1.Display();

    }
}
