package week1;

public class LCMndGCD {
    public static void main(String[] args) {
        int a=5, b=15;
        int gcd=GCD(a,b);
        int lcm = (a*b)/gcd;
        System.out.println(lcm);
    }
    static int GCD(int a, int b) {
        while (b != 0) {
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
}
