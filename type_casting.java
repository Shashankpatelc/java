public class type_casting {

    private static void implicit(){
        // implicit Casting lower datatype -> higher datatype
        System.out.println("Implicit Casting");
        byte byte_var = 10;
        System.out.println("Byte = "+byte_var);
        short short_var = byte_var;
        System.out.println("Short = "+short_var);
        int int_var = short_var;
        System.out.println("Int = "+int_var);
        long long_var = int_var;
        System.out.println("Long = "+long_var);
        float float_var = long_var;
        System.out.println("Float = "+float_var);
        double double_var = float_var;
        System.out.println("Double = "+double_var);
        System.out.println("");
    }

    private static void explicit(){
        // Explicit Casting higher datatype -> lower datatype
        System.out.println("Explicit Casting");
        double double_var = 100.10d;
        System.out.println("Double = "+double_var);
        float float_var = (float) double_var;
        System.out.println("Float = "+float_var);
        long long_var = (long) float_var;
        System.out.println("Long = "+long_var);
        int int_var = (int) long_var;
        System.out.println("Int = "+int_var);
        short short_var = (short) int_var;
        System.out.println("Short = "+short_var);
        byte byte_var = (byte) short_var;
        System.out.println("Byte = "+byte_var);
    }
    public static void main(String[] args) {
        implicit();
        explicit();
    }
}
