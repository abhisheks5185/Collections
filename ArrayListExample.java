import java.util.ArrayList;
import java.util.*;
public class ArrayListExample{
    public static void main(String[] arg){

        List <Book> book= new ArrayList<>();

        book.add(new Book(101, "Computer", "AK 2024", 500));
        book.add(new Book(102, "Maths", "KK 2024", 500));
        System.out.println(book);
        

        List <String> list= new ArrayList<>();

        list.add("Abhishek Singh ");
        list.add("Aman");
        list.add("Akash");
        list.add("Deepak");
        list.add("Vicky");
        list.add("Vikash");

        System.out.println(list);

        Iterator it=list.iterator();

        while (it.hasNext()) {
            System.out.println(it.next());
        }


    }
}