import java.util.Scanner;
interface Integer {    //using interface for multiple inheritance
    void check();     //interface function
}

class NumberCheck implements Integer {               //NumberCheck class implementing Integer interface
    private int number;
    NumberCheck(int number){
        this.number = number;
    }
    public void check(){                      //inheriting parent function using public keyword
        if (number > 0){
            System.out.println(number + "is positive");
        }else if (number < 0) {
            System.out.println(number + "is negative");
        }else{
            System.out.println(number + "is Zero");
    }
}

 class IntegerPositiveNegative {              //main class
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);      //Scanner initializing

        System.out.println("Enter a Number: ");
        int number = sc.nextInt();              //accepting number through input

        NumberCheck obj = new NumberCheck(number);       //object of NumberCheck class
        obj.check();

        sc.close();            //closing scanner
    }
}
}
