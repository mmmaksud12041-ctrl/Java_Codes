import java.io.*;
public class Reverse_Num {
    public static void main(String[] args) throws IOException {
        int num;
        int reverse = 0;
        num = Integer.parseInt(args[0]);        //accepting input through CLI
        while(num != 0){
            int digit = num % 10;
            reverse = reverse * 10 + digit;        //reversing the number
            num = num / 10;
        }
        System.out.println("Reversed number: "+reverse);        //printing the reverse number
    }
}
