public class Varargs {
    public static void main(String[] args) {
        Varargs ob=new Varargs();
        ob.add(1,2,3,1,2,3);//... is the Varargs(Variable arguments) keyword
    }
    void add(int ...a){
        int sum=0;
        for(int add : a){
            sum+=add;
        }
        System.out.println(sum);
    }
}
