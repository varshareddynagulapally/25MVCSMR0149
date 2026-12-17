package week4;

class Mahipal {
    int height(){
        return 510;
    }
}
class jesh extends Mahipal {
    int height() {
        return 6;
    }
}
public class InheritanceEx {
    public static void main(String[] args) {
        jesh obj = new jesh();
        System.out.println(obj.height());

    }
}

/*
  Inheritance
  acquiring properties & methods from 1 class to another class
  total 5
  -> single level
  -> multi level
  -> Hierarichal
  -> Multiple
  -> Hybrid
  java does not support multiple & hybrid
 */