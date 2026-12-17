package week4;

class Student{
    int sid;
    String sname;

    public String getName() {
        return sname;
    }

    public void setName(String name) {
        this.sname = name;
    }

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        if(sid > 0) {
            this.sid = sid;
        }
    }
}
public class EncapsulationEx {
    public static void main(String[] args) {
        Student obj = new Student();
        obj.sid = -101;
        obj.sname = "varsha";
        System.out.println(obj.sid);
        System.out.println(obj.sname);

    }
}
/*
  Encapsulation:
  Binding data & methods together in an single entity
  (to protect data through methods)

  keep variable private,
  access variables through methods

 */