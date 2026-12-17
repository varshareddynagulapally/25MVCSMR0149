package bascis;

public class example4 {
    public static void main(String[] args) {
       Math obj = new Math();
        int result = obj.add(10,20);

        System.out.println(result);
    }
}
class Math {
    int add(int a , int b) {
        return a + b;
    }
}
