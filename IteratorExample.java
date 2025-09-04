import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class IteratorExample
 {
    public static void main(String[] args)
 {
      
        ArrayList<String> students = new ArrayList<>();

        
        students.add("Ravi");
        students.add("Anjali");
        students.add("Kiran");
        students.add("Meena");
        students.add("Suresh");

     
        System.out.println("Iterating using Iterator:");
        Iterator<String> it = students.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

   
        System.out.println("\nIterating using ListIterator (forward):");
        ListIterator<String> listIt = students.listIterator();
        while (listIt.hasNext()) 
{
            System.out.println(listIt.next());
        }

        System.out.println("\nIterating using ListIterator (backward):");
        while (listIt.hasPrevious())
 {
            System.out.println(listIt.previous());
        }
    }
}
