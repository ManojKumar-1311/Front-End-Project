public class Strings{
    public static void main(String[] args){
        String s1="Hello";
        System.out.println("Original String: "+s1);
        s1=s1.concat("World");
        System.out.println("After concat: "+s1);
        System.out.println("UpperCase: "+s1.toUpperCase());
        System.out.println("Length: "+s1.length());
        System.out.println("Character at 1st index: "+s1.charAt(1));
        System.out.println("SubString(0 to 5): "+s1.substring(0,5));
        System.out.println("Contain World? "+s1.contains("World"));
        System.out.println("Trimmed: " +"HelloWorld".trim());
        
    }
}