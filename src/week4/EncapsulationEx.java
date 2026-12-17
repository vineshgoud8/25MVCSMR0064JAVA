package week4;

class student{
    int sid;
    String sname;

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        if (sid>0){
            this.sid = sid;
        }
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }
}
public class EncapsulationEx {
    public static void main(String[] args){
        student obj =new student();
        obj.sname="vinesh";
        obj.sid=64;
        System.out.println(obj.sid);
    }

}
/*
Encapsulation:
->Binding data and methods together in an single entity
(to protect data through methods)

->Keep variables private
Access variables through the methods(which are public)
 */