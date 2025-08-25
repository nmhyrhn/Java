package Likelion.Day6_0825;

class Parent{
    int a = 10;
    int j = 20;
}

//상속 부모가 가진 속서오가 기능을 그대로 물려 받는것!
class Child extends Parent{

}


public class Exam1 {
    public static void main(String[] args) {
        Parent p = new Parent();
        System.out.println(p.a);
        Child c = new Child();
        System.out.println(c.a);
    }
}
