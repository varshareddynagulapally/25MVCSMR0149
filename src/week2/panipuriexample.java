package week2;

class ChatBandar{
    ChatBandar(){
        System.out.println("constructor is called");
    }
    int puri;
    int water;

    void katletMaking(){
        System.out.println(puri);
    }
    void puriMaking(){
        System.out.println(water);
    }
}

public class panipuriexample {
    public static void main(String[] args) {
        ChatBandar obj = new ChatBandar();
        obj.puri=10;
        obj.water=20;
        obj.katletMaking();
        obj.puriMaking();
    }
}
