public class UpcastingDowncasting {
    static void main(String[] args) {
        A a1=new B();
        A a2=(A)new B();
        B b1=(B)a2;
        a1.getMethod();
        b1.getMethod2();
        a2.getMethod();
    }
}
class A{
    int a;
    void getMethod(){
        a=15;
        System.out.println(a);
    }
}
class B extends A{
    int b;
    void getMethod2(){
        b=20;
        System.out.println(b);
    }
}