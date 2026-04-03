package math;


import java.util.*;

public class SumGPSeries {
    static void gpSeries(int n,double a, double r){
       double ans = 0;
       if(r==1){
           ans=a*n;
       }else{
           ans=a*(Math.pow(r,n)-1)/(r-1);
       }
        // double sum = a;
        // for(int i = 1; i<n;i++){
        //     a=a*r;
        //     sum+=a;
        // }
        System.out.println(ans);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter Number of Series :");
        int n = sc.nextInt();
        System.out.println("Starting Point :");
        double a = sc.nextDouble();
        System.out.println("Enter the common Ratio :");
        double r = sc.nextDouble();
        
        gpSeries(n,a,r);
    }
}