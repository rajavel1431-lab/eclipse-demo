package Unboxings;

public class unbox {
    public static void main(String[] args) {
        
        // Primitive values
        byte a = 10;
        short b = 20;
        int c = 30;
        
        // BOXING (primitive -> object)
        Byte ref1 = Byte.valueOf(a);
        Short ref2 = Short.valueOf(b);
        Integer ref3 = Integer.valueOf(c);
        
        System.out.println("Boxed Objects:");
        System.out.println("Byte Object: " + ref1);
        System.out.println("Short Object: " + ref2);
        System.out.println("Integer Object: " + ref3);
        
        System.out.println("--------------------------");
        
        // UNBOXING (object -> primitive)
        byte byteValue = ref1.byteValue();
        short shortValue = ref2.shortValue();
        int intValue = ref3.intValue();
        
        System.out.println("Unboxed Primitive Values:");
        System.out.println("Byte Value: " + byteValue);
        System.out.println("Short Value: " + shortValue);
        System.out.println("Int Value: " + intValue);
    }
}
