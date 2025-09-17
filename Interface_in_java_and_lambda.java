public class Interface_in_java_and_lambda{
    public static void main(String[] args) {
        Interface ad=(a,b)->{int s=a+b;int m=a*b; return m-s;};
        System.out.println(ad.add(5,6));
        Interface ob=(a,b)->(a/b);
        System.out.println(ob.add(2048,(int)Math.pow(2,6)));
    }    
}
