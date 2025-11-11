package array;

public class ArraySizeDemo {
    public static void main(String[] args) {
        
        // int — VALID ✅
        int i = 5;
        int[] arr1 = new int[i];
        System.out.println("int size array created with size: " + arr1.length);

        // byte — VALID ✅ (auto converted to int)
        byte b = 6;
        int[] arr2 = new int[b];
        System.out.println("byte size array created with size: " + arr2.length);

        // short — VALID ✅ (auto converted to int)
        short s = 7;
        int[] arr3 = new int[s];
        System.out.println("short size array created with size: " + arr3.length);

        // char — VALID ✅ (auto converted to int)
        char c = 'A'; // ASCII = 65
        int[] arr4 = new int[c];
        System.out.println("char size array created with size: " + arr4.length);

        // long — ❌ INVALID (compile-time error)
        long l = 8;
        // int[] arr5 = new int[l]; // ❌ ERROR: incompatible types: possible lossy conversion from long to int
        System.out.println("long size array ❌ Not allowed!");

        // float — ❌ INVALID
        float f = 9.0f;
        // int[] arr6 = new int[f]; // ❌ ERROR
        System.out.println("float size array ❌ Not allowed!");

        // double — ❌ INVALID
        double d = 10.0;
        // int[] arr7 = new int[d]; // ❌ ERROR
        System.out.println("double size array ❌ Not allowed!");
    }
}