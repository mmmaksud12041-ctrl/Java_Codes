class Book{              //class Book
        int bookid;
        String bookname;
        float price;
        Book(int bookid,String bookname, float price){              //class constructor 
            this.bookid = bookid;
            this.bookname = bookname;
            this.price = price;
        }
    void display(){              //display function
        System.out.println("Book Id: "+ bookid + " Book Name: "+ bookname + " Price: "+price );
    }
}
public class Arrays{                //main class
    public static void main(String[] args) {
        Book[] obj = new Book[5];              //array initialization
        obj[0] = new Book(101,"Dune",167.87f);
        obj[1] = new Book(105,"1984",245.76f);        //array objects
        obj[2] = new Book(89,"It",143.67f);
        obj[3] = new Book(145,"Emma",205.98f);
        obj[4] = new Book(33,"Spring",150.87f);

        obj[0].display();
        obj[1].display();
        obj[2].display();                //displaying array objects 
        obj[3].display();
        obj[4].display();

    }
}
