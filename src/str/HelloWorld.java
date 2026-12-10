package str;

public class HelloWorld {
    public static void main(String[] args) {
        String s1="Welcome";
        String s2="BCA program";
        String s3="WELCOME";
        //calling length() methods
        System.out.println(s1.length());
        //calling equals and equalsIgnoreCase methods
        System.out.println(false);
        System.out.println((s1.equals(s2)));
        System.out.println(s1.equalsIgnoreCase(s3));
        //calling concal method or use + to concatenate strings
        System.out.println(s1+s2);
        System.out.println(s1.concat(s2));
        //calling isempty()
        System.out.println(s1.isEmpty());
        //calling tolowercase() and touppercase()
        System.out.println(s3.toLowerCase());
        System.out.println(s3.toUpperCase());
    }
}
