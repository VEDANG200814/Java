/**Specifier | Type | Example
*   %d | Integer 
*   %f | Float/Double
*   %s | String 
*   %c | Character
*/
import java.util.*;
class printf_func{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter name");
        String s=sc.nextLine();
        System.out.printf("Hello %s",s);
        sc.close();
    }
}