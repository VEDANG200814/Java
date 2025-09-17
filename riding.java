public class riding extends Over{
    @Override
    int add(int a,int b,int c){
        return a*b*c;
    }
    @Annotation(major=1,minor=0)
    public static void main(String[] args) {
        riding ob=new riding();
        System.out.println("Product= "+ob.add(1, 5, 8));
    }
}
