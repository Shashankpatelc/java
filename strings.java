public class strings{
    public static void main(String[] args) {
        String s1 = "Hello";
        String s2 = "World";
        String s3 = "Hi,how,is,your|progress|now";

        // Compare String
        System.out.println(s1.equals(s2));
        // Compare string Ignoreing Case
        System.out.println(s1.equalsIgnoreCase(s2));

        // Compare string using == ,!= to do that String must be object
        String objs1 = new String("Object1");
        String objs2 = new String("Object2");

        if (objs1 == objs2) {
            System.out.println("If they are equal");
        } 
        if (objs1 != objs2) {
            System.out.println("If they are nor equal");
        }

        // String functions and methodes
        System.out.println(s1.toLowerCase());
        System.out.println(s1.toUpperCase());
        System.out.println(s1.contains(s2));
        System.out.println(s1.indexOf('o'));
        System.out.println(s1.indexOf('o'));
        // Convert string to character Array
        char [] c_array = s1.toCharArray();
        for (char elem : c_array) {
            System.out.println(elem);
        }
        // Split the string 
        String[] s = s3.split(",");
        for (String elem : s) {
            System.out.println(elem);            
        }
        // use "\\" for special character
        String[] ss = s3.split("\\|");
        // Concatinate the string
        System.out.println(s1+s2);
        System.out.println(String.join("+", ss));
        // SubString
        System.out.println(s3.substring(5)); // Starting at index 5 to s3.length()-1 pass 2 argument for start and end

        
    }
}