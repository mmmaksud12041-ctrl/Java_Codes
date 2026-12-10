import java.util.Scanner;
class Person {                //Person class
    int pid;    
    String pname;
    int age;
    String gender;
    public Person(){
        this(0,"unknown",0,"unknown");
    }
    public Person(int pid,String pname,int age,String gender){          //constructor
        this.pid = pid;
        this.pname = pname;
        this.age = age;
        this.gender = gender;
    }
    void display(){                //display class
        System.out.println("Person Id: "+pid+"|"+"Person name: "+pname+"|"+"Age: "+age+"|"+"Gender: "+gender);
    }
}
public class PersonDemo{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);        //scanner initialization
        Person[] person = new Person[5];

        System.out.println("-------Enter details for 5 students:--------");            //accepting inputs for 5 students
        for (int i = 0; i < 5;i++){
            System.out.println("Entering details for 5 students"+(i+1)+":");

            System.out.println("Enter Person Id: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter the name: ");
            String name = sc.nextLine();

            System.out.println("Enter the age: ");
            int age = sc.nextInt();
            sc.nextLine();
            
            System.out.println("Enter gender: ");
            String gender = sc.nextLine();

            person[i] = new Person(id,name,age,gender);
        }
        System.out.println("-----Displaying 5 Person details-------");              //displaying the information 
        for (Person singlep : person){
            singlep.display();
        }
        sc.close();                                                                 //closing the scanner


    }
}
