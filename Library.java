import java.util.ArrayList;

public class Library {
    private ArrayList <Book> bookslist= new ArrayList<>();

    
    public void addbook(Book book)
    {
        if(searchBook(book.getid())==null)
        {
            this.bookslist.add(book);
            System.out.println("THE BOOK WAS SUCCESSFULLY ADDED TO THE LIBRARY!!");
        }
        else
        {
            System.out.println("BOOK ID ALREADY EXITS ..........");
            
        }
    }
    public void displayall()
    {
        if(this.bookslist.isEmpty())
        {
            System.out.println("THE LIBRARY IS EMPTY................");
            return;
        }
        System.out.println("================"+"LIBRARY COLLECTION"+"================");
        for(Book b: this.bookslist)
        {
            b.display();
            System.out.println("------------------" + "------------" +"------------------");

        }
    }
    public Book searchBook(int id )
    {
        for(Book x:this.bookslist)
        {
            if(x.getid()==id)
            {
                return x;
            }
        }
        System.out.println("THE BOOK YOU ARE LOOKING FOR IS NOT PRESENT........");
        return null;
    }
    public void deleteBook(int id)
    {
        Book temp=searchBook(id);
        if(temp!=null)
        {
            this.bookslist.remove(temp);
            
        }
        
    }
    public void returnBook(int id,int copies)
    {
        Book temp =searchBook(id);
        if(copies<=0)
        {
            System.out.println("ENTER APPROPRIATE NUMBER OF COPIES TO RETURN........");
            return;
        }
        if(temp !=null)
        {
            int temp_availablecopies=temp.getavailablecopies();
            int temp_totalcopies=temp.gettotalcopies();
            int temp_borrowedcopies=temp.gettborrowedcopies();
            if(temp_availablecopies+copies<=temp_totalcopies)
            {
                temp.changeavailablecopies(temp_availablecopies+copies);
                temp.changeborrowedcopies(temp_borrowedcopies-copies);
                System.out.println("BOOK SUCCESSFULLY RETURNED........");
            }
            else
            {
                System.out.println("THIS INCREMENT EXCEEDS THE TOTAL COPIES .......");
            }
        }
    }
    public void borrowBook(int id,int copies)
    {
        Book temp =searchBook(id);
        if(copies<=0)
        {
            System.out.println("ENTER APPROPRIATE NUMBER OF COPIES TO BORROW........");
            return;
        }
        if(temp !=null)
        {
            int temp_availablecopies=temp.getavailablecopies();
            int temp_borrowedcopies=temp.gettborrowedcopies();
            if(temp_availablecopies-copies>=0)
            {
                temp.changeavailablecopies(temp_availablecopies-copies);
                temp.changeborrowedcopies(temp_borrowedcopies+copies);
                System.out.println("BOOK SUCCESSFULLY BORROWED ");
            }
            else
            {
                System.out.println("INSUFFICIENT COPIES TO BORROW  .......");
            }
        }
    }

}
