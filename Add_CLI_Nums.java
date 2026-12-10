public class Add_CLI_Nums
{
    public static void main(String args[])
    {
        int a,b,c;
        a = Integer.parseInt(args[0]);      //Number 1 in CLI
        b = Integer.parseInt(args[1]);      //Number 2 in CLI
        c = a + b;                          //adding the 2 numbers and storing in new variable
        System.out.println("Addition:"+c);    //printing the sum
    }
}

