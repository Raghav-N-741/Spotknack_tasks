import java.util.*;
public class Task1{
     /**
     * Prints a personalized greeting message to the standard output.
     *
     * @param s the name or string to include in the greeting
     */
    public static void f(String s)
    {
        System.out.println("Hello "+s);
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        f(s);
        sc.close();
    }
}