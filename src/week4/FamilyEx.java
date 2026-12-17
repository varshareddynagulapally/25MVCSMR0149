package week4;

class Grandma{
    void cute(){
        System.out.println("cutie");
    }
}
class Mother extends Grandma{

}
class daughter extends Mother{
    void cute(){
        System.out.println("more cute");
    }
}
public class FamilyEx {
    public static void main(String[] args) {
        daughter  obj = new daughter();
        obj.cute();


    }
}
