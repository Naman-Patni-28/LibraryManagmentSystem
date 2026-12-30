
class Book {
    private int id;
    private String name;
    private String author;
    private int totalcopies;
    private int availablecopies;
    private int borrowedcopies=0;
    private double price;

    Book(int id, String name,String author,int totalcopies,double price)
    {
        this.id=id;
        this.name=name;
        this.author=author;
        if(totalcopies>=0)
        {this.totalcopies=totalcopies;
        this.availablecopies=totalcopies;
        }

        else 
        {
            System.out.println("TOTAL COPES CANNOT BE NEGATIVE ");
            
        }
        if(price>=0)
        {
        this.price=price;
        }
        else{
            System.out.println("PRICES CANNOT BE NAGATIVE ");
        }
    }

    public void display()
    {
        System.out.println("==================" + "BOOK DETAILS" +"==================");
        System.out.println("ID               = " + this.id);
        System.out.println("NAME             = " + this.name);
        System.out.println("AUTHOR           = " + this.author);
        System.out.println("AVAILABLE COPIES = " + this.availablecopies);
        System.out.println("PRICE            = $" + this.price);
    }
    

    public int getid()
    {
        return this.id;
    }
    public int getavailablecopies()
    {
        return this.availablecopies;
    }
    public int gettotalcopies()
    {
        return this.totalcopies;
    }
     public int gettborrowedcopies()
    {
        return this.borrowedcopies;
    }
    public double getprice()
    {
        return this.price;
    }
    
    public void changeName(String name)
    {
        this.name=name;

    }
    public void changeavailablecopies(int k)
    {
        this.availablecopies=k;
    }
    public void changetotalcopies(int k)
    {
        this.totalcopies=k;
    }
    public void changeborrowedcopies(int k)
    {
        this.borrowedcopies=k;
    }
    public void changeAuthor(String author)
    {
        this.author=author;
    }
}
public class Class
{
 public static void main(String[] args)
 {
    Library lib1=new Library();
    Book atomichabit =new Book(101,"Atomic habits","A.P.J Abdul kalam",12,500.00);
    atomichabit.display();
    lib1.addbook(atomichabit);

    Book lordofrings =new Book(102,"Lord Of Rings","J.R.R. Tolkien",6,800.00);
    lordofrings.display();
    lib1.addbook(lordofrings);

    
 }
}
