package il.ac.tau.cs.software1.riddles.second;

public class B2 extends A2{

    private static int divide;

    public A2 getA(int num){
        A2 a = new B2();
        divide = num;
        return a;
    }

    @Override
    public String foo(String str){
        int origLength = str.length()/(divide + 1);
        return str.substring(0,origLength);
    }
}
