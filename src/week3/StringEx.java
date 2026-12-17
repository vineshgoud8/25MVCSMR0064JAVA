package week3;

public class StringEx {
    public static void main(String[] args) {
       String a = "sai";
        String b = "sai";
        /*string new keyword:
         */
        String s1 = new String("sai");
        String s2 = new String("sai");

        System.out.println(a);
        System.out.println(b);
        System.out.println();
        System.out.println(a == b);
        System.out.println();
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s1 == s2);
        System.out.println();
        System.out.println(a.equals(b));
        System.out.println(s1.equals((s2)));
        System.out.println();
        System.out.println(a==s1);
        System.out.println(a.equals(s2));


    }
}
/*string is immutable, it creates new object
 * 2 ways t ocreate object
 * 1)string literal
 * 2)new keyword
 * ==checks address reference
 * .equals checks content value*/