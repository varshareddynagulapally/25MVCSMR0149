package week2;

class vidyapeeth {
    vidyapeeth(){
        System.out.println("constructor is called");
    }
    int students;
    int teachers;

    void teaching() {
        System.out.println(teachers);
    }
}
public class MallaReddyexample {
    public static void main(String[] args) {
        vidyapeeth college = new vidyapeeth();
        college.teachers=55;

        college.teaching();

    }
}
