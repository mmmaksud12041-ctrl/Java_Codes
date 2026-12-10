import java.io.*;
public class ConsoleInput
{
    public static void main(String[] arg) throws IOException
    {
        int rollNumber;              //variable1
        String name;                 //variable1
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));          //initializing buffer class for inputs
        System.out.println("Enter the roll number:");
        rollNumber = Integer.parseInt(br.readLine());      //accepting input for rolll no
        System.out.println("Enter the name:");
        name = br.readLine();                  //accepting input for name
        System.out.println("Roll Number ="+rollNumber);
        System.out.println("Name ="+name);
    }
}
