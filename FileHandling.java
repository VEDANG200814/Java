import java.io.*;
import java.util.*;
public class FileHandling {
    public static void main(String[] args) throws IOException {
        Scanner sc=new Scanner(System.in);
        String s="Hello my name is throw it in the dustbin...";
        FileWriter ob=new FileWriter("Java/FileHandlingTest.txt",true);
        BufferedWriter ob1 = new BufferedWriter(ob);
        PrintWriter ob2=new PrintWriter(ob1);
        ob2.println(sc.nextLine());
        ob2.close();
        ob1.close();
        ob.close();
    }
}
