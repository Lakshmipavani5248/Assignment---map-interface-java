import java.util.Stack;

public class StackExample 
{
    public static void main(String[] args)
 {

        Stack<Integer> stack = new Stack<>();


        System.out.println("Pushing elements into the stack:");
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println("Stack after pushes: " + stack);

       
        System.out.println("\nPopping elements from the stack:");
        while (!stack.isEmpty()) {
            int popped = stack.pop();
            System.out.println("Popped: " + popped);
        }

        System.out.println("Stack after pops: " + stack);
    }
}
