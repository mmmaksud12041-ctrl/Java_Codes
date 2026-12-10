import java.util.Scanner;
public class ScannerTest 
{
    public static void main(String args[]) throws Exception
    {
        Scanner sc = new Scanner(System.in);            //initializing scanner
        System.out.println("Enter your rollno and name:");
        int rollno = sc.nextInt();                      //accepting inputs
        String name = sc.next();
        System.out.println("Rollno:"+rollno+" Name:"+name);
        sc.close();                                     //closing scanner
    }
}
