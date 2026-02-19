class MathOperation {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class Method_overloading {
    //also known as compile time polymorphism allows a class to have more than one method with 
    // same name but with different parameters
    public static void main(String[] args) {
        MathOperation mathOp = new MathOperation();
        System.out.println(mathOp.add(5, 10)); 
        System.out.println(mathOp.add(5, 10, 15)); 
    }
}