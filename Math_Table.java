import java.io.*;
public class Math_Table {
    public static void main(String[] args) throws IOException {
        int num;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter the number:");
        num = Integer.parseInt(br.readLine());        //input the number from user
        for (int i = 1;i <= 10;i++){
            System.out.println(num + "X" + i + "=" + (num * i));        //printing table for that num
        }
    }
}
