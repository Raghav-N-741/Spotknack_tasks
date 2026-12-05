import  java.util.*;
public class Task2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String[] food=new String[n];
        int[] price=new int[n];
        int[] quantity=new int[n];
        for(int i=0;i<n;i++)
        {
            food[i]=sc.next();
            price[i]=sc.nextInt();
            quantity[i]=sc.nextInt();
        }
        int r=0;
        for(int i=0;i<n;i++)  r+=(price[i]*quantity[i]);   
        double gst=(double)r * 0.18;
        double service=(double)r * 0.05;
        System.out.println("Base price "+r);
        System.out.println("GST "+ gst);
        System.out.println("Service charge "+ service);
        System.out.println("Total price(including gst & service tax "+ (r+gst+service));
    }
}
