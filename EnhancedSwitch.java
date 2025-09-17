/**Enhanced Switch is a java switch statement in which you do not require to add a break statement at the end of 
 * every case block as in case of classic switch statement.
 * In Enhanced Switch there is a -> sign after the case condition whereas in classic switch we give a : sign
 * Unlike classic switch enhanced switch can check String conditions
*/
import java.util.*;
public class EnhancedSwitch {
    public static void main(String[] args) {
        Random r=new Random();
        int ch=r.nextInt(1,6);
        switch(ch){
            case 1->
            System.out.println("Wow1");
            case 2->
            System.out.println("Wow2");
            case 3->
            System.out.println("Wow3");
            case 4->
            System.out.println("Wow4");
            default->
            System.out.println("Not wow");
        }
    }    
}
