package Assignment_3;

public class GCD {
    public static int GCD(int a, int b){
        if(b==0){
            return  a;
        }
        return GCD(b,a%b);

    }
    public static int LCM(int a, int b){
        return(a/GCD(a,b))*b;
    }

    public static void main(String[] args) {
        System.out.println(GCD(12,18));
        System.out.println(LCM(12,16));
    }

}
