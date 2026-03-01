package test1;

public class test2 {
    public static void main(String[] args) {
        int a=5;
        a++;
        System.out.println(a);
         a=5;
        ++a;
        System.out.println(a);
         a=5;
        int b=a++ +2;
        System.out.println(b);
         a=5;
         b=++a +2;
        System.out.println(b);
        a=2;
        b=2;
        a+=2;
        b+=2;
        int sum=a+b;
        System.out.println(a);
        System.out.println(b);
        System.out.println("和为" +sum);
        System.out.println(2==3);
        System.out.println(2!=3);
        System.out.println(true&false);
        System.out.println(true&true);
        System.out.println(false&true);
        System.out.println(false&false);
        System.out.println(true|false);
        System.out.println(false|true);
        System.out.println(false|false);
        System.out.println(true|true);


    }
}
