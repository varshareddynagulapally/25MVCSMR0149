package week2;

class Baby {
    String name;
    int age;

    Baby(String name){
        this.name=name;

    }
    void cry(){
        System.out.println("baby is crying");
    }
}
public class Babyexample {
    public static void main(String[] args) {
        Baby obj = new Baby("maha");
        System.out.println(obj.name);

    }
}
