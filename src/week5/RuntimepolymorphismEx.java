package week5;

class chutkiDad{
    void chintu(){
        System.out.println("chutkiDad won");
    }
}
class chutki extends chutkiDad{
    void chintu(){
        System.out.println("chutki won");
    }
    void kiwi(){
        System.out.println("kiwi");
    }
}
public class RuntimepolymorphismEx {
    public static void main(String[] args) {
//        chutkiDad obj = new chutkiDad();
//        chutki obj1 = new chutki();
        chutkiDad obj = new chutki();
        obj.chintu();
        chutki obj2 = new chutki();
        obj2.kiwi();
    }
}

/*
   chutkiDad obj = new chutki();
   reference        actual object
 */