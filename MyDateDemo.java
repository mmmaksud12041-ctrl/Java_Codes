class MyDate {          //Date class
    int dd;
    int mm;
    int yyyy;
    MyDate(){              //constructor
        this.dd = 30;
        this.mm = 9;
        this.yyyy = 2006;
    }
    MyDate(int dd,int mm,int yyyy){            //class method
        this.dd = dd;
        this.mm = mm;
        this.yyyy = yyyy;
    }
    void display(){              //display function
        System.out.println("Date: "+dd+"/"+mm+"/"+yyyy);
    }
}
class MyDateDemo{              
    public static void main(String args[]){
        MyDate d1 = new MyDate();
        MyDate d2 = new MyDate(11,3,2000);
        d1.display();
        d2.display();
    }
}
