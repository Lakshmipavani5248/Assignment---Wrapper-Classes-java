public class AutoBoxingUnboxingDemo 
{
    public static void main(String[] args) 
    {
        byte b = 10;                  
        Byte byteObj = b;             
        byte b2 = byteObj;        
        System.out.println("byte -> Byte -> byte : " + b2);

        short s = 20;
        Short shortObj = s;          
        short s2 = shortObj;          
        System.out.println("short -> Short -> short : " + s2);

        int i = 30;
        Integer intObj = i;           
        int i2 = intObj;             
        System.out.println("int -> Integer -> int : " + i2);
    
        long l = 4000L;
        Long longObj = l;             
        long l2 = longObj;            
        System.out.println("long -> Long -> long : " + l2);
        
        float f = 12.5f;
        Float floatObj = f;           
        float f2 = floatObj;         
        System.out.println("float -> Float -> float : " + f2);

        double d = 99.99;
        Double doubleObj = d;        
        double d2 = doubleObj;        
        System.out.println("double -> Double -> double : " + d2);

        char c = 'A';
        Character charObj = c;       
        char c2 = charObj;           
        System.out.println("char -> Character -> char : " + c2);

      
        boolean bool = true;
        Boolean boolObj = bool;       
        boolean bool2 = boolObj;      
        System.out.println("boolean -> Boolean -> boolean : " + bool2);
    }
}
