
class Book {
    private int id;
    private String name;
    private String author;
    private int totalcopies;
    private int availablecopies;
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
    public void changeName(String name)
    {
        this.name=name;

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
    Book atomichabit =new Book(101,"Atomic habits","A.P.J Abdul kalam",12,500.00);
    atomichabit.display();

    Book lordofrings =new Book(102,"Lord Of Rings","J.R.R. Tolkien",6,800.00);
    lordofrings.display();
 }
}
