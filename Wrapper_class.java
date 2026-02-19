public class Wrapper_class {
    //wrapper class allows primitive values to be used as objects
    public static void main(String[] args) {
        //autoboxing used to convert primitive into object
        Integer myInt = 5;
        Double myDouble = 5.99;
        Character myChar = 'A';
        //unboxing converting object into primitive
        int x = myInt;
        Double y = myDouble;
        Character z = myChar;
        System.out.println(myInt);
        System.out.println(myDouble);
        System.out.println(myChar);


    }
}
