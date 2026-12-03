public class ImportantStringMethod {
    public static void main(String[] args) {
        String str = "java";
        System.out.println(str.length());// returns length of string
        System.out.println(str.charAt(1));//character at index
        System.out.println(str.toUpperCase());
        System.out.println(str.toLowerCase());
        String a = "Java";
        String b = "Java";
        System.out.println(a.equals(b));//Compare memory address
        String str1="Hello Java";
        System.out.println(str1.contains("Java"));
        System.out.println("Substring "+str1.substring(0,4));
        System.out.println("Replace " +str1.replace('a','o'));
        System.out.println("Trim " +str1.trim());

    }
    
}
