class Number{
    static class CDemo            //static class
    {
        int a,b;
        void disp()              //display function
        {
            System.out.println(a+ "" +b);
        }

    }
    public static void main(String args[])
    {
        CDemo obj = new CDemo();          //class object
        obj.a = 10;
        obj.b = 20;
        obj.disp();
    }
}
