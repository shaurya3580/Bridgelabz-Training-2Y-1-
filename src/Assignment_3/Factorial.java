package Assignment_3;

public class Factorial {
public static int fact(int n){
    int small=fact(n-1);
    return n*small;
}
public static void main(String[] args) {
    int result = fact(5);
    System.out.println(result);
    System.out.println(fact(4));
}
}
