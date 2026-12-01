public class Hello{
    public static void main(String[] args) {
        Hi obj = new Hi();
        int result = obj.sum();
        System.out.println(result);

        test obj2 = new test();
        obj2.HelloWorld();

        System.out.println("will it work?");

    }
}
class Hi{
    int sum(){
        int a = 10, b = 5;
        return a+b;
    }
}

class test{
    void HelloWorld(){
        System.out.println("\tHELLOOOOOOOOO world.\n");
    }
}