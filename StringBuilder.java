public class Strings{
    public static void main(String[] args){
        StringBuilder sb=new StringBuilder("Hello");
        sb.append("World");
        System.out.println("StringBuilder: "+sb);
        sb.insert(5,",");
        System.out.println("After insert: "+sb);
        sb.replace(0,5,"Hi");
       System.out.println("After replace: "+sb);
    }
}