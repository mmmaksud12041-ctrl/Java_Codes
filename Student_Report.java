public class Student_Report
{
    private int rollno;      
    private String name;              //variables 
    private float fee;
    public Student_Report(int rollno, String name, float fee)           //constructer
    {
        this.rollno=rollno;
        this.name=name;
        this.fee=fee;
    }
    public void display()
    {
        System.out.println(rollno+" "+name+" "+fee);              //display function
    }
    public static void main(String args[])
    {
        Student s1 = new Student_Report(111,"Ankit",5000);
        s1.display();
    }
}
