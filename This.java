//The this keyword in java differentiates the global variables from the local variables when both have the same name.
public class This {
    int a,b,c;
    This(int a,int b,int c){
        this.a=a;
        this.b=b;
        this.c=c;
    }
    int add(int a,int b,int c){
        this.a+=a;
        this.b+=b;
        this.c+=c;
        return a+b+c;
    }
    public static void main(String[] args) {
        This ob=new This(23,54,76);
        This ob1=new This(53,54,126);
        System.out.println(ob.add(47,46,-26));
        System.out.println(ob1.add(47,46,-26));
    }
}