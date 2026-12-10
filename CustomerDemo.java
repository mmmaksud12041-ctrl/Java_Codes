import java.util.Scanner;
class Customer{        //customer class
    int cid;
    String cname;
    float billamount;
    Customer(int cid,String cname,float billamount){          //class constructor
        this.cid = cid;
        this.cname = cname;
        this.billamount = billamount;
    }
    void display(){                //display function
        System.out.println("Customer Id: "+cid+" Customer name: "+cname+" Bill amount: "+billamount);
    }
}
public class CustomerDemo{            //main class
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);            //initializing the scanner
  
        System.out.println("Enter the number of customers:");            //how many records?
        int n = sc.nextInt();

        Customer[] customers = new Customer[n];        //storing the inputs for the entered number of records
        for (int i = 0;i < n;i++){                     //accepting inputs using for loop
            System.out.println("Enter the details for cutomers: " + (i + 1)+ ":");

            System.out.println("Enter Customer Id:");
            int cid = sc.nextInt();

            sc.nextLine();

            System.out.println("Enter Customer Name:");
            String cname = sc.nextLine();


            System.out.println("Enter the billamount: ");
            float billamount = sc.nextFloat();

            customers[i] = new Customer(cid,cname,billamount);
        }
        System.out.println("----Customer Details-----\n");            //displaying the records
        for (int i = 0;i<=n;i++){
            customers[i].display();
        }
        sc.close();                //closing the scanner
    }
}
