import java.util.Scanner;
public class Scanner_Demo {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);        //initializing scanner 
        System.out.print("Enter age:");
        int age=sc.nextInt();
        System.out.print("Enter name:");                //accepting inputs
        sc.nextLine();
        String name=sc.nextLine();
        sc.close();                                //closing scanner
        System.out.println("Name: "+name+" Age: "+age);

    }
}
