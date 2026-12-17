package week4;

class GoogleAccount{
    int id;
    String pswrd;

    public void setPassword(String pswrd) {
        this.pswrd = pswrd;
    }

    public int getId() {
        return id;
    }

    public GoogleAccount(int id, String pswrd) {
        this.id = id;
        this.pswrd = pswrd;
    }
}
public class GoogleEx {
    public static void main(String[] args) {
        GoogleAccount obj = new GoogleAccount(101,"2908");

        System.out.println(obj.getId());
    }
}
