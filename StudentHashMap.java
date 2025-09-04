import java.util.HashMap;
import java.util.Map;

public class StudentHashMap
 {
    public static void main(String[] args) 
{
       
        HashMap<Integer, String> students = new HashMap<>();


        students.put(101, "Ravi");
        students.put(102, "Anjali");
        students.put(103, "Kiran");
        students.put(104, "Meena");
        students.put(105, "Suresh");

       
        System.out.println("Roll Numbers and Student Names:");
        for (Map.Entry<Integer, String> entry : students.entrySet())
 {
            System.out.println("Roll No: " + entry.getKey() + ", Name: " + entry.getValue());
        }
    }
}
