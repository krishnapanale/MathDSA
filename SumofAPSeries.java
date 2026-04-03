package math;


import java.util.*;

public class SumofAPSeries {
    static void apSeries(int n,int a, int d){
        int sum=0;
        for(int i=0;i<n;i++){
            sum=sum+a;
            a=a*d;
        }
        System.out.println(sum);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter Number of Series :");
        int n = sc.nextInt();
        System.out.println("Starting Point :");
        int a = sc.nextInt();
        System.out.println("Enter the common Ratio :");
        int d = sc.nextInt();
        
        apSeries(n,a,d);
    }
}
