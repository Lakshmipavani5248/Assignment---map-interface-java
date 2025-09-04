import java.util.ArrayList;
import java.util.Collections;

public class CollectionsExample
 {
    public static void main(String[] args)
 {
       
        ArrayList<Integer> numbers = new ArrayList<>();

      
        numbers.add(10);
        numbers.add(50);
        numbers.add(30);
        numbers.add(20);
        numbers.add(40);


        System.out.println("Original List: " + numbers);

    
        Collections.shuffle(numbers);
        System.out.println("Shuffled List: " + numbers);

     
        Collections.sort(numbers);
        System.out.println("Sorted List (Ascending): " + numbers);
    }
}
