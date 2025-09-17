import java.util.*;
public class var_keyword {
    public static void main(String[] args) throws Exception{
        Scanner sc=new Scanner(System.in);
        var s=sc.next();
        System.out.println("Hi "+s);
        Thread.sleep(3000);
        System.out.println("Bye");
        sc.close();
    }
}
