package math;

public class Replace0to1 {
    public static void main(String[] args) {
        int n = 2030200;
        int ans = 0;
        int power=1;
        
        while(n>0){
            int digit = n%10;
            if(digit==0){
                digit=1;
            }
            ans = ans+(digit*power);
            power*=10;
            n=n/10;
        }
        System.out.println(ans);
    }
}
